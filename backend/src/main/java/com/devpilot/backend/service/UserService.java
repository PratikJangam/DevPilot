package com.devpilot.backend.service;

import com.devpilot.backend.entity.User;

import java.util.Map;
import java.util.UUID;

public interface UserService {
     User requiredById(UUID id);
    String decryptAccessToken(User user);

    User upsertFromGithub(Map<String, Object> attributes, String accessToken, String scopes);
}
