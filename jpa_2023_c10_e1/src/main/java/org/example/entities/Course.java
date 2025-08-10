package org.example.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.List;

/**
 * Course entity representing a course in the database
 * WHY: Separate entity to normalize course data and avoid duplication
 * WHEN: Use when courses can exist independently and be reused across
 * enrollments
 */
@Entity
public class Course {

    @Id
    private Long id;
    private String title;

    // WHY: @OneToMany establishes relationship with enrollments for this course
    // WHEN: Use to navigate from course to all its enrollments
    // mappedBy: Points to the "course" field in Enrollment entity (inverse side)
    @OneToMany(mappedBy = "course")
    private List<Enrollment> enrollments;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void setEnrollments(List<Enrollment> enrollments) {
        this.enrollments = enrollments;
    }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", title='" + title + '\'' +
                '}';
    }
}
