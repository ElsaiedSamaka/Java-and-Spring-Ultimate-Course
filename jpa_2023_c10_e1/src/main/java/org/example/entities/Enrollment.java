package org.example.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.time.LocalDate;

/**
 * Enrollment entity representing the relationship between Student and Course
 * WHY: Junction/bridge entity to handle many-to-many relationships with
 * additional data
 * WHEN: Use when you need to store extra information about the relationship
 * (like enrollmentDate)
 */
@Entity
public class Enrollment {

    @Id
    private Long id;

    // WHY: @ManyToOne creates foreign key relationship to Student
    // WHEN: Use when multiple enrollments can belong to one student
    // Default fetch type is EAGER for @ManyToOne - loads student immediately
    @ManyToOne
    private Student student;

    // WHY: @ManyToOne creates foreign key relationship to Course
    // WHEN: Use when multiple enrollments can belong to one course
    @ManyToOne
    private Course course;

    // WHY: Additional data that wouldn't fit in a simple many-to-many join table
    // WHEN: Store metadata about the relationship itself
    private LocalDate enrollmentDate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    @Override
    public String toString() {
        return "Enrollment{" +
                "id=" + id +
                ", student=" + student +
                ", course=" + course +
                ", enrollmentDate=" + enrollmentDate +
                '}';
    }
}
