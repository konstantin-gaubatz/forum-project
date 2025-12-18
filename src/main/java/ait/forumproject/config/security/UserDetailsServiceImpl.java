package ait.forumproject.config.security;

import ait.forumproject.dao.UserAccountRepository;
import ait.forumproject.model.UserAccount;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserAccountRepository userAccountRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserAccount userAccount = userAccountRepository.findById(username).orElseThrow(() -> new UsernameNotFoundException("User not found"));
        Collection<String> roles = userAccount.getRoles().stream().map(userRole -> "ROLE_" + userRole.name()).toList();
        return new User(userAccount.getLogin(), userAccount.getPassword(), AuthorityUtils.createAuthorityList(roles));
    }
}
