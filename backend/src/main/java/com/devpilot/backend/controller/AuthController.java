package com.devpilot.backend.controller;

import com.devpilot.backend.dto.UserResponse;
import com.devpilot.backend.entity.User;
import com.devpilot.backend.security.AppUserPrinciple;
import com.devpilot.backend.security.CurrentUser;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Map;

@Controller
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final CurrentUser currentUser;

    @GetMapping("/login-url")
    public Map<String, String> loginUrl(){
        return Map.of("url", "/oauth2/authorization/github");
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponse> me(){
        AppUserPrinciple principle = currentUser.require();
        User user = principle.getUser();
        return ResponseEntity.ok(new UserResponse(
                user.getId(),
                user.getGithubId(),
                user.getGithubUserName(),
                user.getDisplayName(),
                user.getAvatarUrl()
        ));
    }

}
