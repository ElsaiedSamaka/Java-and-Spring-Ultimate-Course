package org.example.entities;

import jakarta.persistence.*;

@Entity // JPA entity annotation - maps to 'comment' table
public class Comment {

    @Id // Primary key field
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment ID
    private int id;

    // Simple field mapping to column
    private String content;

    // Many-to-One relationship: Many Comments belong to One Post
    @ManyToOne(cascade = CascadeType.PERSIST) // WARNING: This is problematic!
    @JoinColumn(name = "post") // Foreign key column name in comment table
    //
    // PROBLEM WITH CascadeType.REMOVE:
    // When you delete a Comment, it will also delete the associated Post!
    // This means deleting any comment will delete the post and ALL other comments
    //
    // BETTER APPROACH: Remove cascade entirely or use CascadeType.PERSIST/MERGE
    // only
    // The child (Comment) should NOT control the lifecycle of its parent (Post)
    //
    // WHEN TO USE CascadeType.REMOVE:
    // Only when the child entity "owns" the parent (rare in Many-to-One)
    // More common in One-to-One relationships where entities have tight coupling
    private Post post;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Post getPost() {
        return post;
    }

    public void setPost(Post post) {
        this.post = post;
    }
}
