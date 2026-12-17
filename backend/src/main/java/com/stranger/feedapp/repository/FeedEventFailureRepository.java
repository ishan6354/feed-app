package com.stranger.feedapp.repository;

import com.stranger.feedapp.models.FeedEventFailure;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeedEventFailureRepository extends JpaRepository<FeedEventFailure, String> {
}
