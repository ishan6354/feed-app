package com.stranger.feedapp.dtos;

import java.util.List;

public record FollowingResponse(
        String followerId,
        List<String> targetUserIds,
        int totalFollowing
) {
}
