package ait.forumproject.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.HashSet;
import java.util.Set;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@EqualsAndHashCode(of = "login")
@Document(collection = "users")
public class UserAccount {

    @Id
    private String login;
    @Setter
    private String password;
    @Setter
    private String firstName;
    @Setter
    private String lastName;
    @Singular
    private Set<UserRole> roles = new HashSet<>();

    public boolean addRole(String role) {
        return roles.add(UserRole.valueOf(role.toUpperCase()));
    }

    public boolean deleteRole(String role) {
        return roles.remove(UserRole.valueOf(role.toUpperCase()));
    }
}
