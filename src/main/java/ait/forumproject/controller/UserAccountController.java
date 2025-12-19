package ait.forumproject.controller;

import ait.forumproject.dto.user.*;
import ait.forumproject.service.UserAccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequiredArgsConstructor
@RequestMapping("/account")
public class UserAccountController {

    private final UserAccountService userAccountService;

    @PostMapping("/login")
    public UserInfoDto login(Principal principal) {
        return userAccountService.getUser(principal.getName());
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserInfoDto registerUser(@RequestBody UserRegisterDto userRegisterDto) {
        return userAccountService.registerUser(userRegisterDto);
    }

    @GetMapping("/user/{login}")
    public UserInfoDto getUser(@PathVariable String login) {
        return userAccountService.getUser(login);
    }

    @DeleteMapping("/user/{login}")
    public UserInfoDto deleteUser(@PathVariable String login) {
        return userAccountService.deleteUser(login);
    }

    @PatchMapping("/user/{login}")
    public UserInfoDto updateUserName(@PathVariable String login, @RequestBody UserNameUpdateDto userNameUpdateDto) {
        return userAccountService.updateUserName(login, userNameUpdateDto);
    }

    @PatchMapping("/user/{login}/role/{role}")
    public UserRolesDto addUserRole(@PathVariable String login, @PathVariable String role) {
        return userAccountService.addUserRole(login, role);
    }

    @DeleteMapping("/user/{login}/role/{role}")
    public UserRolesDto deleteUserRole(@PathVariable String login, @PathVariable String role) {
        return userAccountService.deleteUserRole(login, role);
    }

    @PatchMapping("/password")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void changeUserPassword(Principal principal, @RequestBody UserPassChangeDto userPassChangeDto) {
        userAccountService.changeUserPassword(principal.getName(), userPassChangeDto.getPassword());
    }
}