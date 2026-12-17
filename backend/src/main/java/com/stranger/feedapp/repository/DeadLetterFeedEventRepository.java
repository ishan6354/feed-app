package com.stranger.feedapp.repository;

import com.stranger.feedapp.models.DeadLetterFeedEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeadLetterFeedEventRepository extends JpaRepository<DeadLetterFeedEvent, String> {
}
