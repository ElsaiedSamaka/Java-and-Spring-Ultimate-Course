package org.example.entities;

import jakarta.persistence.*;

import java.util.List;

@Entity // Marks this class as a JPA entity - will be mapped to a database table
public class Post {

    @Id // Marks this field as the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment, database generates values
    private int id;

    // Simple fields map directly to table columns with same names
    private String title;
    private String content;

    // One-to-Many relationship: One Post can have many Comments
    @OneToMany(mappedBy = "post", // "post" refers to the field name in Comment entity (foreign key side)
            cascade = { CascadeType.PERSIST, CascadeType.MERGE } // Operations to cascade to children
    )
    // PERSIST: When saving Post, also save new Comments
    // MERGE: When updating Post, also update modified Comments
    // REMOVE is NOT included: Deleting Post won't automatically delete Comments
    // This prevents accidental data loss - you must explicitly delete Comments
    // first
    private List<Comment> comments; // Collection, List, Set

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public List<Comment> getComments() {
        return comments;
    }

    public void setComments(List<Comment> comments) {
        this.comments = comments;
    }
}
