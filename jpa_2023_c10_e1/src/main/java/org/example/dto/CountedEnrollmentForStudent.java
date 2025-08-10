package org.example.dto;

import org.example.entities.Student;

/**
 * DTO for projecting Student with count of enrollments
 * WHY: Combines entity data with aggregate functions in a single query
 * WHEN: Use when you need calculated/computed values alongside entity data
 * PERFORMANCE: More efficient than loading all enrollments and counting in Java
 */
public record CountedEnrollmentForStudent(
                Student s,
                Long count) {
}
