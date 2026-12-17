package com.stranger.feedapp.repository;

import com.stranger.feedapp.models.ProcessedFeedEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProcessedFeedEventRepository extends JpaRepository<ProcessedFeedEvent, String> {
}
