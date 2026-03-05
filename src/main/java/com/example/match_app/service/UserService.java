package com.example.match_app.service;

import com.example.match_app.model.User;
import com.example.match_app.util.SimilarityUtil;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UserService {

    private final EmbeddingService embeddingService;

    private final List<User> users = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong();

    public UserService(EmbeddingService embeddingService) {
        this.embeddingService = embeddingService;
    }

    public User createUser(String name, String interests) {

        User user = new User();
        user.setId(idGenerator.incrementAndGet());
        user.setName(name);
        user.setInterests(interests);

        List<Double> embedding = embeddingService.getEmbedding(interests);
        user.setEmbedding(embedding);

        users.add(user);

        return user;
    }

    public List<User> getAllUsers() {
        return users;
    }

    public double calculateMatch(Long id1, Long id2) {

        User user1 = users.stream()
                .filter(u -> u.getId().equals(id1))
                .findFirst()
                .orElseThrow();

        User user2 = users.stream()
                .filter(u -> u.getId().equals(id2))
                .findFirst()
                .orElseThrow();

        double similarity = SimilarityUtil.cosineSimilarity(
                user1.getEmbedding(),
                user2.getEmbedding()
        );

        return similarity*100;
    }
}
