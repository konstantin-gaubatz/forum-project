package ait.forumproject.service;

import ait.forumproject.dao.UserAccountRepository;
import ait.forumproject.dto.user.*;
import ait.forumproject.exceptions.AlreadyExistsException;
import ait.forumproject.exceptions.InvalidDataException;
import ait.forumproject.exceptions.NotFoundException;
import ait.forumproject.model.UserAccount;
import ait.forumproject.model.UserRole;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserAccountServiceImpl implements UserAccountService, CommandLineRunner {

    private final UserAccountRepository userAccountRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserInfoDto registerUser(UserRegisterDto userRegisterDto) {
        if (userAccountRepository.existsById(userRegisterDto.getLogin())) {
            throw new AlreadyExistsException();
        }
        UserAccount userAccount = modelMapper.map(userRegisterDto, UserAccount.class);
        userAccount.addRole("user");
        String encodedPassword = passwordEncoder.encode(userRegisterDto.getPassword());
        userAccount.setPassword(encodedPassword);
        userAccountRepository.save(userAccount);
        return modelMapper.map(userAccount, UserInfoDto.class);
    }

    @Override
    public UserInfoDto getUser(String login) {
        UserAccount userAccount = userAccountRepository.findById(login).orElseThrow(NotFoundException::new);
        return modelMapper.map(userAccount, UserInfoDto.class);
    }

    @Override
    public UserInfoDto deleteUser(String login) {
        UserAccount userAccount = userAccountRepository.findById(login).orElseThrow(NotFoundException::new);
        userAccountRepository.delete(userAccount);
        return modelMapper.map(userAccount, UserInfoDto.class);
    }

    @Override
    public UserInfoDto updateUserName(String login, UserNameUpdateDto userNameUpdateDto) {
        UserAccount userAccount = userAccountRepository.findById(login).orElseThrow(NotFoundException::new);
        boolean flag = false;
        if (userNameUpdateDto.getFirstName() != null && !userNameUpdateDto.getFirstName().equals(userAccount.getFirstName())) {
            userAccount.setFirstName(userNameUpdateDto.getFirstName());
            flag = true;
        }
        if (userNameUpdateDto.getLastName() != null && !userNameUpdateDto.getLastName().equals(userAccount.getLastName())) {
            userAccount.setLastName(userNameUpdateDto.getLastName());
            flag = true;
        }
        if (flag) {
            userAccountRepository.save(userAccount);
        }
        return modelMapper.map(userAccount, UserInfoDto.class);
    }

    @Override
    public UserRolesDto addUserRole(String login, String role) {
        UserAccount userAccount = userAccountRepository.findById(login).orElseThrow(NotFoundException::new);
        try {
            UserRole userRole = UserRole.valueOf(role.toUpperCase());
            if (!userAccount.getRoles().contains(userRole)) {
                userAccount.addRole(role);
                userAccountRepository.save(userAccount);
            }
        } catch (Exception error) {
            throw new InvalidDataException();
        }
        return modelMapper.map(userAccount, UserRolesDto.class);
    }

    @Override
    public UserRolesDto deleteUserRole(String login, String role) {
        UserAccount userAccount = userAccountRepository.findById(login).orElseThrow(NotFoundException::new);
        try {
            userAccount.deleteRole(role);
            userAccountRepository.save(userAccount);
        } catch (Exception error) {
            throw new InvalidDataException();
        }
        return modelMapper.map(userAccount, UserRolesDto.class);
    }

    @Override
    public void changeUserPassword(String login, String newPassword) {
        UserAccount userAccount = userAccountRepository.findById(login).orElseThrow(NotFoundException::new);
        String encodedPassword = passwordEncoder.encode(newPassword);
        userAccount.setPassword(encodedPassword);
        userAccountRepository.save(userAccount);
    }

    @Override
    public void run(String... args) throws Exception {
        if (!userAccountRepository.existsById("admin")) {
            UserAccount admin = UserAccount.builder()
                    .login("admin")
                    .password(passwordEncoder.encode("admin"))
                    .firstName("Admin")
                    .lastName("Admin")
                    .role(UserRole.USER)
                    .role(UserRole.MODERATOR)
                    .role(UserRole.ADMINISTRATOR)
                    .build();
            userAccountRepository.save(admin);
        }
    }
}
