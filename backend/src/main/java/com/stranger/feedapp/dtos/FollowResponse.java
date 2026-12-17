package com.stranger.feedapp.dtos;

public record FollowResponse(
        String followerId,
        String targetUserId,
        boolean following,
        int totalFollowing
) {
}
