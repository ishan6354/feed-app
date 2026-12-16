package com.stranger.feedapp.controllers;

import com.stranger.feedapp.dtos.TimelinePageResponse;
import com.stranger.feedapp.services.FeedService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/feed")
@RequiredArgsConstructor
public class FeedController {
    private final FeedService feedService;

    @GetMapping("/home")
    public TimelinePageResponse getHomeFeed(@RequestParam String userId, @RequestParam(required = false) String cursor,
                                            @RequestParam(defaultValue = "5") int limit) {
        return feedService.getHomeFeed(userId, cursor, limit);
    }

    @GetMapping("/user/{userId}")
    public TimelinePageResponse getUserFeed(
            @PathVariable String userId, @RequestParam(required = false) String cursor,
            @RequestParam(defaultValue = "5") int limit
    ) {
        return feedService.getUserFeed(userId, cursor, limit);
    }
}
