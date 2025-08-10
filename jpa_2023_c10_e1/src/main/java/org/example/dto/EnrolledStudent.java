package org.example.dto;

import org.example.entities.Enrollment;
import org.example.entities.Student;

/**
 * DTO (Data Transfer Object) for projecting Student and Enrollment data
 * together
 * WHY: Records provide immutable data containers perfect for query results
 * WHEN: Use for JPQL projections when you need specific combinations of data
 * BENEFITS: Type-safe, immutable, less memory overhead than full entities
 */
public record EnrolledStudent(
                Student student,
                Enrollment enrollment) {
}
