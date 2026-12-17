package com.stranger.feedapp.services;

import com.stranger.feedapp.models.OutboxEvent;
import com.stranger.feedapp.models.Post;
import com.stranger.feedapp.repository.OutboxEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class FeedEventOutboxService {
    private final OutboxEventRepository outboxEventRepository;

    @Transactional
    public void enqueuePostCreated(Post post) {
        outboxEventRepository.save(new OutboxEvent(post));
    }
}
