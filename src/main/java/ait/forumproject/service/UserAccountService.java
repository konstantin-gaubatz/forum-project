package ait.forumproject.service;

import ait.forumproject.dto.user.*;

public interface UserAccountService {

    UserInfoDto registerUser(UserRegisterDto userRegisterDto);

    UserInfoDto getUser(String login);

    UserInfoDto deleteUser(String login);

    UserInfoDto updateUserName(String login, UserNameUpdateDto userNameUpdateDto);

    UserRolesDto addUserRole(String login, String role);

    UserRolesDto deleteUserRole(String login, String role);

    void changeUserPassword(UserPassChangeDto userPassChangeDto, String oldPassword);
}
