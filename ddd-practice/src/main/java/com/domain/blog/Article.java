package com.domain.blog;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class Article {

    // Simulated persistence
    private static final Map<UUID, Article> DB = new ConcurrentHashMap<>();

    private UUID id;
    private String title;
    private String body;
    private Instant createdAt;

    public Article(String title, String body) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("«Title cannot be empty»");
        }
        if (body == null || body.trim().isEmpty()) {
            throw new IllegalArgumentException("«Body cannot be empty»");
        }
        this.id = UUID.randomUUID();
        this.title = title.trim();
        this.body = body.trim();
        this.createdAt = Instant.now();
    }

    // Active Record Pattern methods

    public void save() {
        DB.put(this.id, this);
        System.out.println("«Article saved with ID: " + this.id + "»");
    }

    public void delete() {
        if (DB.remove(this.id) != null) {
            System.out.println("«Article deleted with ID: " + this.id + "»");
        } else {
            System.out.println("«Article not found for deletion: " + this.id + "»");
        }
    }

    public static Optional<Article> findById(UUID id) {
        return Optional.ofNullable(DB.get(id));
    }

    public static List<Article> findAll() {
        return new ArrayList<>(DB.values());
    }

    // Relationship

    public List<Comment> getComments() {
        return Comment.findByArticleId(this.id);
    }

    public void addComment(String content) {
        Comment comment = new Comment(this.id, content);
        comment.save();
    }

    // Getters and Setters

    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("«Title cannot be empty»");
        }
        this.title = title.trim();
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        if (body == null || body.trim().isEmpty()) {
            throw new IllegalArgumentException("«Body cannot be empty»");
        }
        this.body = body.trim();
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
