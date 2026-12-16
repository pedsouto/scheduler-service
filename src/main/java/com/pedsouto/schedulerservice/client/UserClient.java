package com.pedsouto.schedulerservice.client;

import com.pedsouto.schedulerservice.dto.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "user", url = "${user.service.url}")
public interface UserClient {

    @GetMapping
    UserDto findAuthenticatedUser(@RequestHeader("Authorization") String authorizationHeader);
}
