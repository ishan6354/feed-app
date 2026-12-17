package com.stranger.feedapp.repository;

import com.stranger.feedapp.models.PostCreationRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PostCreationRequestRepository extends JpaRepository<PostCreationRequest, Long> {
    Optional<PostCreationRequest> findByUserIdAndIdempotencyKey(String authorId, String idempotencyKey);

    String id(Long id);
}
