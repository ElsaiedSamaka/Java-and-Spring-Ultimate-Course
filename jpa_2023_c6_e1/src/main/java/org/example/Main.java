package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.example.entities.Comment;
import org.example.entities.Post;
import org.example.persistence.CustomPersistenceUnitInfo;
import org.hibernate.jpa.HibernatePersistenceProvider;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        String puName = "pu-name";

        // Additional properties can override those in CustomPersistenceUnitInfo
        // These take precedence over properties defined in getProperties() method
        Map<String, String> props = new HashMap<>();
        props.put("hibernate.show_sql", "true");
        props.put("hibernate.hbm2ddl.auto", "create"); // create, none, update

        // Create EntityManagerFactory - this is expensive operation, do once per
        // application
        // The factory creates the database connection pool and builds the metamodel
        EntityManagerFactory emf = new HibernatePersistenceProvider()
                .createContainerEntityManagerFactory(new CustomPersistenceUnitInfo(puName), props);

        // Create EntityManager - this represents a single "session" with the database
        // Each thread should have its own EntityManager (not thread-safe)
        EntityManager em = emf.createEntityManager();

        try {
            // Start transaction - required for any write operations (INSERT, UPDATE,
            // DELETE)
            // Without this, persist() calls will not be flushed to database
            em.getTransaction().begin();

            // Create parent entity first
            Post p = new Post();
            p.setTitle("Post 1");
            p.setContent("Post 1 desc");

            // Create child entities
            Comment c1 = new Comment();
            c1.setContent("Content comment 1");

            Comment c2 = new Comment();
            c2.setContent("Content comment 2");

            // Establish bidirectional relationship
            // IMPORTANT: Both sides of the relationship must be set for consistency
            p.setComments(List.of(c1, c2)); // Set the collection side
            c1.setPost(p); // Set the owning side (foreign key)
            c2.setPost(p); // Set the owning side (foreign key)

            // Persist only the parent - cascade will handle children
            // Due to CascadeType.PERSIST on Post.comments, c1 and c2 will be automatically
            // persisted
            em.persist(p);

            // Commit transaction - this triggers the actual SQL INSERT statements
            // Hibernate batches all operations and sends them to database at commit time
            em.getTransaction().commit(); // end of transaction
        } finally {
            // Always close EntityManager to release database connections
            // In production, use try-with-resources or proper resource management
            em.close();
        }
    }

}