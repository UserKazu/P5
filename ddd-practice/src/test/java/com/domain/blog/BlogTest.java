package com.domain.blog;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class BlogTest {

    @Test
    void shouldPerformCrudOperationsOnArticle() {
        // Create
        Article article = new Article("«My First Post»", "«This is the body of the post»");
        article.save();

        // Read
        Optional<Article> fetchedArticleOpt = Article.findById(article.getId());
        assertTrue(fetchedArticleOpt.isPresent(), "«Article should be found in DB»");

        Article fetchedArticle = fetchedArticleOpt.get();
        assertEquals("«My First Post»", fetchedArticle.getTitle(), "«Title should match»");

        // Update
        fetchedArticle.setTitle("«Updated Post Title»");
        fetchedArticle.save();

        Article updatedArticle = Article.findById(article.getId()).get();
        assertEquals("«Updated Post Title»", updatedArticle.getTitle(), "«Title should be updated»");

        // Delete
        updatedArticle.delete();
        assertFalse(Article.findById(article.getId()).isPresent(), "«Article should be deleted»");
    }

    @Test
    void shouldPerformCrudOperationsOnComment() {
        Article article = new Article("«Article for comments»", "«Body...»");
        article.save();

        // Create
        Comment comment = new Comment(article.getId(), "«Great article!»");
        comment.save();

        // Read
        Optional<Comment> fetchedOpt = Comment.findById(comment.getId());
        assertTrue(fetchedOpt.isPresent(), "«Comment should be found in DB»");
        assertEquals("«Great article!»", fetchedOpt.get().getContent(), "«Content should match»");

        // Update
        Comment fetched = fetchedOpt.get();
        fetched.setContent("«Really great article!»");
        fetched.save();

        assertEquals("«Really great article!»", Comment.findById(comment.getId()).get().getContent(),
                "«Content should be updated»");

        // Delete
        fetched.delete();
        assertFalse(Comment.findById(comment.getId()).isPresent(), "«Comment should be deleted»");
    }

    @Test
    void shouldRetrieveCommentsForArticle() {
        Article article = new Article("«Another Post»", "«Some body»");
        article.save();

        article.addComment("«First comment»");
        article.addComment("«Second comment»");

        List<Comment> comments = article.getComments();

        assertEquals(2, comments.size(), "«Article should have 2 comments»");
        assertTrue(comments.stream().anyMatch(c -> c.getContent().equals("«First comment»")),
                "«First comment should be present»");
        assertTrue(comments.stream().anyMatch(c -> c.getContent().equals("«Second comment»")),
                "«Second comment should be present»");
    }

    @Test
    void shouldThrowExceptionOnInvalidData() {
        IllegalArgumentException articleEx = assertThrows(IllegalArgumentException.class, () -> {
            new Article("", "«Body»");
        }, "«Should throw exception for empty title»");
        assertEquals("«Title cannot be empty»", articleEx.getMessage());

        Article article = new Article("«Valid»", "«Valid»");

        IllegalArgumentException commentEx = assertThrows(IllegalArgumentException.class, () -> {
            new Comment(article.getId(), "   ");
        }, "«Should throw exception for empty comment»");
        assertEquals("«Content cannot be empty»", commentEx.getMessage());
    }
}
