package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.example.entities.Employee;
import org.example.persistence.CustomPersistenceUnitInfo;
import org.hibernate.jpa.HibernatePersistenceProvider;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        String puName = "pu-name";
        Map<?, ?> props = new HashMap<>();

        EntityManagerFactory emf = new HibernatePersistenceProvider()
                .createContainerEntityManagerFactory(new CustomPersistenceUnitInfo(puName), props);

        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            // Employee e1 = em.find(Employee.class, 1);
            // e1.setName("Mary");

            Employee e1 = new Employee();
            // e1.setId(1);
            // e1.setName("Alice");
            // e1.setAddress("Something");
            // em.merge(e1);

            // em.persist(); -> Adding an entity in the context
            // -> Finds by PK. Get from DB and add it to the context if it doesn't already
            // exist
            Employee e2 = em.find(Employee.class, 1);
            // System.out.println(e2);
            // -> Marking entity for removal
            // em.remove(e2);
            // em.merge(); -> Merges an entity from outside the context to the context.
            // Example:
            // Employee e3 = new Employee();
            // e3.setId(1);
            // e3.setName("Bob");
            // e3.setAddress("Something");
            // em.merge(e3);
            // -> The entity is now in the context with the updated state

            // em.refresh(); -> Mirror the context from the database
            // Example:
            // Employee e4 = em.find(Employee.class, 1);
            // e4.setName("David");
            // em.refresh(e4);
            // -> The entity is now in the context with the state from the database
            // Example of detach:
            // Employee e5 = em.find(Employee.class, 1);
            // e5.setName("Eve");
            // em.detach(e5);
            // -> e5 is no longer in the context, and changes to it won't be persisted
            // em.getReference() -> Lazily fetches an entity reference based on its class
            // and primary key.
            // Example:
            // Employee e6 = em.getReference(Employee.class, 1);
            // System.out.println(e6.getName()); // Accessing a property will trigger the
            // fetch

            em.getTransaction().commit(); // end of transaction
        } finally {
            em.close();
        }
    }

}