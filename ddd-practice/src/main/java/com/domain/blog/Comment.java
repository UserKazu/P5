package com.domain.blog;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class Comment {

    // Simulated persistence
    private static final Map<UUID, Comment> DB = new ConcurrentHashMap<>();

    private UUID id;
    private UUID articleId;
    private String content;
    private Instant createdAt;

    public Comment(UUID articleId, String content) {
        if (articleId == null) {
            throw new IllegalArgumentException("«Article ID cannot be null»");
        }
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("«Content cannot be empty»");
        }
        this.id = UUID.randomUUID();
        this.articleId = articleId;
        this.content = content.trim();
        this.createdAt = Instant.now();
    }

    // Active Record Pattern methods

    public void save() {
        DB.put(this.id, this);
        System.out.println("«Comment saved with ID: " + this.id + "»");
    }

    public void delete() {
        if (DB.remove(this.id) != null) {
            System.out.println("«Comment deleted with ID: " + this.id + "»");
        } else {
            System.out.println("«Comment not found for deletion: " + this.id + "»");
        }
    }

    public static Optional<Comment> findById(UUID id) {
        return Optional.ofNullable(DB.get(id));
    }

    public static List<Comment> findAll() {
        return new ArrayList<>(DB.values());
    }

    public static List<Comment> findByArticleId(UUID articleId) {
        List<Comment> result = new ArrayList<>();
        for (Comment comment : DB.values()) {
            if (comment.getArticleId().equals(articleId)) {
                result.add(comment);
            }
        }
        return result;
    }

    // Getters and Setters

    public UUID getId() {
        return id;
    }

    public UUID getArticleId() {
        return articleId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("«Content cannot be empty»");
        }
        this.content = content.trim();
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
