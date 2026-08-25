package com.devpilot.backend.service.Impl;

import com.devpilot.backend.entity.User;
import com.devpilot.backend.repository.UserRepository;
import com.devpilot.backend.service.UserService;
import lombok.RequiredArgsConstructor;

import java.util.Map;
import java.util.UUID;


import org.springframework.security.crypto.encrypt.TextEncryptor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final TextEncryptor textEncryptor;

    @Override
    public User upsertFromGithub(Map<String, Object> attributes, String accessToken, String scopes) {
        Long githubId = toLong(attributes.get("id"));
        String login = String.valueOf(attributes.get("login"));
        String name = attributes.get("name") != null
                ? String.valueOf(attributes.get("name"))
                : login;
        String avatarUrl = attributes.get("avatar_url") != null
                ? String.valueOf(attributes.get("avatar_url"))
                : null;
        String encryptedToken = textEncryptor.encrypt(accessToken);
        User user = userRepository.findByGithubId(githubId).orElseGet(User::new);
        user.setGithubId(githubId);
        user.setGithubUserName(login);
        user.setDisplayName(name);
        user.setAvatarUrl(avatarUrl);
        user.setAccessToken(encryptedToken);
        user.setTokenScope(scopes);
        return userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public User requiredById(UUID id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    public String decryptAccessToken(User user){
        return textEncryptor.decrypt(user.getAccessToken());
    }

    private static Long toLong(Object value){
        if (value instanceof Number number){
            return number.longValue();
        }
        return Long.parseLong(String.valueOf(value));
    }


}
