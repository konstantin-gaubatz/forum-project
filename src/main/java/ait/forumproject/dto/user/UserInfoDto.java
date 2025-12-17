package ait.forumproject.dto.user;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Set;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UserInfoDto {

    private String login;
    private String firstName;
    private String lastName;
    private Set<String> roles;
}
