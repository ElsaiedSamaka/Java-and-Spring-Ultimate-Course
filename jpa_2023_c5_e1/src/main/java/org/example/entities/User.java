package org.example.entities;

import jakarta.persistence.*;

// Marks this class as a JPA entity that will be mapped to database tables
@Entity
// Configures a secondary table to split entity data across multiple tables
// This creates two tables: 'user' (primary) and 'user_details' (secondary)
@SecondaryTable(name = "user_details", // Name of the secondary table
        // Defines how the secondary table joins with the primary table
        // The 'id' column in user_details will reference the primary key of the main
        // user table
        pkJoinColumns = @PrimaryKeyJoinColumn(name = "id"))
public class User {

    // Primary key field with auto-generated values
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Uses database auto-increment
    private int id;

    // This field will be stored in the primary 'user' table (default behavior)
    private String name;

    // This field will be stored in the secondary 'user_details' table
    // The table attribute specifies which table should contain this column
    @Column(table = "user_details")
    private String description;

    // Standard getter for the primary key
    public int getId() {
        return id;
    }

    // Standard setter for the primary key
    public void setId(int id) {
        this.id = id;
    }

    // Getter for the user's name
    public String getName() {
        return name;
    }

    // Setter for the user's name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for the user's description
    public String getDescription() {
        return description;
    }

    // Setter for the user's description
    public void setDescription(String description) {
        this.description = description;
    }
}
