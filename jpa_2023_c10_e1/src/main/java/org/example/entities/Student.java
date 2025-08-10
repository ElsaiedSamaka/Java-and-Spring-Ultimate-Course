package org.example.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.List;

/**
 * Student entity representing a student in the database
 * WHY: JPA entity to map Java objects to database tables
 * WHEN: Use @Entity for any class that should be persisted to database
 */
@Entity
public class Student {

    // WHY: @Id marks this as the primary key
    // WHEN: Every entity must have exactly one primary key field
    @Id
    private Long id;
    private String name;

    // WHY: @OneToMany establishes bidirectional relationship with Enrollment
    // WHEN: Use when one entity can have multiple related entities
    // mappedBy: Indicates this is the inverse side of the relationship
    // The "student" refers to the field name in the Enrollment entity
    @OneToMany(mappedBy = "student")
    private List<Enrollment> enrollments;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void setEnrollments(List<Enrollment> enrollments) {
        this.enrollments = enrollments;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
