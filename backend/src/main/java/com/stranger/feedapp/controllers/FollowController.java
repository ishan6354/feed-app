package com.stranger.feedapp.controllers;

import com.stranger.feedapp.dtos.FollowResponse;
import com.stranger.feedapp.dtos.FollowingResponse;
import com.stranger.feedapp.services.FeedService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/follows")
@RequiredArgsConstructor
public class FollowController {
    private final FeedService feedService;

    @GetMapping
    public FollowingResponse getFollowing(@RequestParam String followerId) {
        return feedService.getFollowing(followerId);
    }

    @PostMapping("/{userId}")
    public FollowResponse follow(@RequestParam String followerId, @PathVariable String userId) {
        return feedService.follow(followerId, userId);
    }

    @DeleteMapping("/{userId}")
    public FollowResponse unfollow(@RequestParam String followerId, @PathVariable String userId) {
        return feedService.unfollow(followerId, userId);
    }
}
