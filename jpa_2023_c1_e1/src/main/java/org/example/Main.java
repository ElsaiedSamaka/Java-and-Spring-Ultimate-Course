package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.entities.Product;

public class Main {
    public static void main(String[] args) {
        System.out.println("Starting application...");

        try {
            // Choose one of these two approaches (Comment out the one you're not using):

            // APPROACH 1: Using persistence.xml
            System.out.println("Creating EntityManagerFactory using persistence.xml...");
            EntityManagerFactory emf = Persistence.createEntityManagerFactory("my-persistence-unit");

            // APPROACH 2: Using custom persistence unit info
            // Uncomment these imports if using this approach:
            // import org.example.persistence.CustomPersistenceUnitInfo;
            // import org.hibernate.jpa.HibernatePersistenceProvider;
            // import java.util.HashMap;
            //
            // System.out.println("Creating EntityManagerFactory using custom persistence
            // unit info...");
            // EntityManagerFactory emf = new HibernatePersistenceProvider()
            // .createContainerEntityManagerFactory(new CustomPersistenceUnitInfo(), new
            // HashMap<>());

            System.out.println("Creating EntityManager...");
            EntityManager em = emf.createEntityManager();

            try {
                System.out.println("Beginning transaction...");
                em.getTransaction().begin();

                // Create and persist a new Product
                Product p = new Product();
                p.setName("Chocolate");

                System.out.println("Persisting product...");
                em.merge(p);

                System.out.println("Committing transaction...");
                em.getTransaction().commit();

                System.out.println("Product created successfully with ID: " + p.getId());
            } catch (Exception e) {
                System.err.println("Error during transaction: " + e.getMessage());
                e.printStackTrace();
                if (em.getTransaction().isActive()) {
                    em.getTransaction().rollback();
                }
            } finally {
                System.out.println("Closing EntityManager...");
                em.close();
                System.out.println("Closing EntityManagerFactory...");
                emf.close();
            }
        } catch (Exception e) {
            System.err.println("Error creating EntityManagerFactory: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("Application finished.");
    }
}