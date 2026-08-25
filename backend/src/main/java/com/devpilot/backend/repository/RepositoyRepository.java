package com.devpilot.backend.repository;

import com.devpilot.backend.entity.Repository;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;
import java.util.Optional;
import java.util.UUID;

@org.springframework.stereotype.Repository
public interface RepositoyRepository extends JpaRepository<Repository, UUID> {
    List<Repository> findByUserIdOrderByFullName(UUID userId);
    Optional<Repository> findByIdAndUserId(UUID id, UUID userId);
    Optional<Repository> findByUserIdAndGithubRepoId(UUID userId, Long githubRepoId);
}
