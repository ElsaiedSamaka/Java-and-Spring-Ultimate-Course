package org.example.entities;

import jakarta.persistence.*;

/**
 * Passport entity representing a passport document in the database.
 * This class demonstrates a one-to-one relationship with the Person entity.
 */
@Entity // Marks this class as a JPA entity that maps to a database table
public class Passport {

    /**
     * Primary key field for the passport entity.
     * Uses auto-generated identity strategy for ID assignment.
     */
    @Id // Marks this field as the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment ID generation
    private int id;

    /**
     * The passport number - a unique identifier for the passport document.
     * This field will be mapped to a 'number' column in the database.
     */
    private String number;

    /**
     * One-to-one bidirectional relationship with Person entity.
     * The 'mappedBy' attribute indicates that the Person entity owns the
     * relationship
     * and contains the foreign key (passport_id) in its table.
     * This is the inverse side of the relationship.
     */
    @OneToOne(mappedBy = "passport") // Bidirectional one-to-one relationship
    private Person person;

    // Default constructor - required by JPA for entity instantiation
    public Passport() {
    }

    // Constructor with passport number for convenient object creation
    public Passport(String number) {
        this.number = number;
    }

    /**
     * Getter method for the ID field.
     * 
     * @return the unique identifier of this passport
     */
    public int getId() {
        return id;
    }

    /**
     * Setter method for the ID field.
     * Note: Usually not needed as ID is auto-generated
     * 
     * @param id the unique identifier to set
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Getter method for the passport number.
     * 
     * @return the passport number string
     */
    public String getNumber() {
        return number;
    }

    /**
     * Setter method for the passport number.
     * 
     * @param number the passport number to set
     */
    public void setNumber(String number) {
        this.number = number;
    }

    /**
     * Getter method for the associated Person entity.
     * 
     * @return the Person who owns this passport
     */
    public Person getPerson() {
        return person;
    }

    /**
     * Setter method for the associated Person entity.
     * This method establishes the bidirectional relationship.
     * 
     * @param person the Person to associate with this passport
     */
    public void setPerson(Person person) {
        this.person = person;
    }

    /**
     * Override toString method for better object representation.
     * Note: Excludes person field to avoid circular reference in string
     * representation.
     * 
     * @return string representation of the Passport object
     */
    @Override
    public String toString() {
        return "Passport{" +
                "id=" + id +
                ", number='" + number + '\'' +
                '}';
    }
}
