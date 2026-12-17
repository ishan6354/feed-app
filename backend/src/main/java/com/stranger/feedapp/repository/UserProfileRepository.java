package com.stranger.feedapp.repository;

import com.stranger.feedapp.models.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserProfileRepository extends JpaRepository<UserProfile, String> {
}