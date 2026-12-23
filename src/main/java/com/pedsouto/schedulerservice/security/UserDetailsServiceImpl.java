package com.pedsouto.schedulerservice.security;

import com.pedsouto.schedulerservice.client.UserClient;
import com.pedsouto.schedulerservice.dto.UserDto;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl {

    private final UserClient userClient;

    public UserDetails loadUserByUsername(String email, String authorizationHeader) {
        UserDto userDto = userClient.findAuthenticatedUser(authorizationHeader);

        if (!email.equals(userDto.email())) {
            throw new UsernameNotFoundException("Usuário não encontrado");
        }

        return User.withUsername(userDto.email()).password("").build();
    }
}
