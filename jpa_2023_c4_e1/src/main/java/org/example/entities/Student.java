package org.example.entities;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import org.example.entities.keys.StudentKey;

@Entity
public class Student {
    /**
     * The @EmbeddedId annotation is used when you want to embed a composite primary
     * key class
     * in an entity. This is typically used when your primary key consists of
     * multiple fields
     * and you have a separate class that encapsulates these fields. The class
     * marked with
     * 
     * @Embeddable will hold the composite key information, and this class will be
     *             used here
     *             with the @EmbeddedId annotation.
     */
    @EmbeddedId
    private StudentKey id;

    private String name;

    public StudentKey getId() {
        return id;
    }

    public void setId(StudentKey id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
