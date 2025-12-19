package ait.forumproject.config.security;

import ait.forumproject.model.UserRole;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authorization.AuthorizationDecision;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.expression.WebExpressionAuthorizationManager;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfiguration {

    private final CustomWebSecurity customWebSecurity;

    @Bean
    SecurityFilterChain getSecurityFilterChain(HttpSecurity http) throws Exception {
        http.cors(Customizer.withDefaults());
        http.csrf(AbstractHttpConfigurer::disable);
        http.httpBasic(Customizer.withDefaults());

        http.authorizeHttpRequests(authorize -> authorize
                .requestMatchers("/account/register").permitAll()

                .requestMatchers(HttpMethod.GET, "/forum/post/{id}", "/forum/posts/**").permitAll()

                .requestMatchers("/account/user/{login}/role/{role}").hasRole(UserRole.ADMINISTRATOR.name())

                .requestMatchers(HttpMethod.PATCH, "/account/user/{login}", "/forum/post/{id}/comment/{login}")
                .access(new WebExpressionAuthorizationManager("#login==authentication.name"))

                .requestMatchers(HttpMethod.DELETE, "/account/user/{login}")
                .access(new WebExpressionAuthorizationManager("#login==authentication.name or hasRole('ADMINISTRATOR')"))

                .requestMatchers(HttpMethod.POST, "/forum/post/{author}")
                .access(new WebExpressionAuthorizationManager("#author==authentication.name"))

                .requestMatchers(HttpMethod.PATCH, "/forum/post/{id}")
                .access((authentication, context) ->
                                new AuthorizationDecision(customWebSecurity.isPostOwner(authentication.get().getName(), context.getVariables().get("id"))))

                .requestMatchers(HttpMethod.DELETE, "/forum/post/{id}")
                .access((authentication, context) -> {
                    boolean isAuthor = customWebSecurity.isPostOwner(authentication.get().getName(), context.getVariables().get("id"));
                    boolean isModerator = context.getRequest().isUserInRole(UserRole.MODERATOR.name());
                    return new AuthorizationDecision(isAuthor || isModerator);
                })

                .anyRequest()
                .authenticated()
        );
        return http.build();
    }
}
