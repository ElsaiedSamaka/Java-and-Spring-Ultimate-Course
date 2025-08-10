package org.example;

import jakarta.persistence.*;
import org.example.dto.CountedEnrollmentForStudent;
import org.example.dto.EnrolledStudent;
import org.example.entities.Course;
import org.example.entities.Student;
import org.example.persistence.CustomPersistenceUnitInfo;
import org.hibernate.jpa.HibernatePersistenceProvider;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class Main {

    /**
     * Sample database schema and test data
     * WHY: Comments show the database structure this JPA code works with
     * WHEN: Useful for understanding the relationships and test data setup
     */

    public static void main(String[] args) {
        String puName = "pu-name";

        // WHY: Runtime properties override compile-time configuration
        // WHEN: Use for environment-specific settings or dynamic configuration
        Map<String, String> props = new HashMap<>();
        props.put("hibernate.show_sql", "true");
        props.put("hibernate.hbm2ddl.auto", "create"); // WHY: "none" preserves existing data, "create" would recreate
                                                       // tables

        EntityManagerFactory emf = new HibernatePersistenceProvider()
                .createContainerEntityManagerFactory(new CustomPersistenceUnitInfo(puName), props);

        EntityManager em = emf.createEntityManager();

        try {
            // WHY: Begin transaction for any database operations
            // WHEN: Required for any write operations, optional for reads but good practice
            em.getTransaction().begin();

            // === JPQL JOIN EXAMPLES ===

            // INNER JOIN: Returns only students who have enrollments
            // WHY: Use when you only want records that have matching relationships
            // WHEN: Default behavior, equivalent to just "JOIN"
            // String jpql = """
            // SELECT s, e FROM Student s INNER JOIN s.enrollments e
            // """;

            // IMPLICIT JOIN: Same as INNER JOIN but shorter syntax
            // WHY: More concise syntax for simple joins
            // WHEN: Use for readability when relationship is obvious
            // String jpql = """
            // SELECT s, e FROM Student s JOIN s.enrollments e
            // """;

            // THETA JOIN: Old-style join using WHERE clause
            // WHY: Alternative syntax, sometimes clearer for complex conditions
            // WHEN: Use when you need multiple join conditions or complex logic
            // String jpql = """
            // SELECT s, e FROM Student s, Enrollment e WHERE s.id = e.student.id
            // """;

            // ENTITY COMPARISON: Comparing entity objects directly
            // WHY: JPA can compare entities using their primary keys automatically
            // WHEN: Cleaner than comparing IDs manually
            // String jpql = """
            // SELECT s, e FROM Student s, Enrollment e WHERE s = e.student
            // """;

            // LEFT JOIN: Returns all students, even those without enrollments
            // WHY: Use when you want to include records that might not have relationships
            // WHEN: Useful for finding students who haven't enrolled in any courses
            // String jpql = """
            // SELECT s, e FROM Student s LEFT JOIN s.enrollments e
            // """;

            // RIGHT JOIN: Returns all enrollments, even if student is missing (rare case)
            // WHY: Less common, but useful when you want all from the "many" side
            // WHEN: Rarely used due to foreign key constraints usually preventing orphaned
            // records
            // String jpql = """
            // SELECT s, e FROM Student s RIGHT JOIN s.enrollments e
            // """;

            // CONSTRUCTOR PROJECTION: Creates DTO objects directly in query
            // WHY: Type-safe way to get specific data combinations
            // WHEN: Use when you need custom data structures from queries
            // String jpql = """
            // SELECT NEW org.example.dto.EnrolledStudent(s, e) FROM Student s RIGHT JOIN
            // s.enrollments e
            // """;

            // === SUBQUERY EXAMPLES ===

            // CORRELATED SUBQUERY: Find students with more than one enrollment
            // WHY: Subquery is executed for each row in outer query
            // WHEN: Use when inner query depends on outer query values
            // String jpql = """
            // SELECT s FROM Student s WHERE
            // (SELECT COUNT(e) FROM Enrollment e WHERE e.student.id = s.id) > 1
            // """;

            // PROJECTION WITH SUBQUERY: Get student with count of enrollments
            // WHY: Combines entity data with computed values in single query
            // WHEN: More efficient than separate queries for entity and count
            String jpql = """
                    SELECT NEW org.example.dto.CountedEnrollmentForStudent(s, (SELECT count(e) FROM Enrollment e WHERE e.student = s) )
                    FROM Student s
                    """;

            // WHY: TypedQuery provides compile-time type safety
            // WHEN: Always prefer TypedQuery over raw Query for type safety
            TypedQuery<CountedEnrollmentForStudent> q = em.createQuery(jpql, CountedEnrollmentForStudent.class);
            q.getResultList().forEach(o -> System.out.println(o.s() + " " + o.count()));

            // ALTERNATIVE APPROACHES:

            // Object array results - less type-safe but more flexible
            // WHY: When you don't want to create DTOs for simple projections
            // WHEN: Quick and dirty queries, prototyping
            // TypedQuery<Object[]> q = em.createQuery(jpql, Object[].class);
            // q.getResultList().forEach(o -> System.out.println(o[0] + " " + o[1]));

            /**
             * RESULT STRUCTURE EXPLANATION:
             * JOIN queries typically return Cartesian products:
             * [s1, e1] - Student 1 with Enrollment 1
             * [s1, e2] - Student 1 with Enrollment 2
             * etc.
             * 
             * WHY: This happens because each student-enrollment combination creates a row
             * WHEN: Be aware of this when processing results - you might get duplicate
             * students
             */

            // WHY: Commit transaction to persist any changes
            // WHEN: Always commit or rollback transactions to release locks
            em.getTransaction().commit();
        } finally {
            // WHY: Always close EntityManager to free resources
            // WHEN: Use try-finally or try-with-resources to ensure cleanup
            em.close();
        }
    }
}