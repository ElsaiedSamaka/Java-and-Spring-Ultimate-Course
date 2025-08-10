package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.example.entities.Employee;
import org.example.entities.Product;
import org.example.entities.Student;
import org.example.entities.keys.ProductKey;
import org.example.entities.keys.StudentKey;
import org.example.persistence.CustomPersistenceUnitInfo;
import org.hibernate.jpa.HibernatePersistenceProvider;

import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        String puName = "pu-name";

        Map<String, String> props = new HashMap<>();
        props.put("hibernate.show_sql", "true");
        props.put("hibernate.hbm2ddl.auto", "create"); // create, none, update

        EntityManagerFactory emf = new HibernatePersistenceProvider()
                .createContainerEntityManagerFactory(new CustomPersistenceUnitInfo(puName), props);

        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();
            ProductKey productKey = new ProductKey("ABCD", 110);
            Product p1 = new Product();
            p1.setCode("ABC");
            p1.setNumber(10);
            p1.setColor("Red");

            em.persist(p1);

            // StudentKey id = new StudentKey();
            // id.setCode("ABCD");
            // id.setNumber(101);

            // Student s = new Student();
            // s.setId(id);
            // s.setName("John 2");

            // Student sResult = em.find(Student.class, id);
            // em.persist(s);

            Product pResult = em.find(Product.class, productKey.equals(productKey));

            System.out.println(pResult);

            em.getTransaction().commit(); // end of transaction
        } finally {
            em.close();
        }
    }

}