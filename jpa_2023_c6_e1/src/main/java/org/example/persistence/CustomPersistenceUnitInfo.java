package org.example.persistence;

import com.zaxxer.hikari.HikariDataSource;
import jakarta.persistence.SharedCacheMode;
import jakarta.persistence.ValidationMode;
import jakarta.persistence.spi.ClassTransformer;
import jakarta.persistence.spi.PersistenceUnitInfo;
import jakarta.persistence.spi.PersistenceUnitTransactionType;

import javax.sql.DataSource;
import java.net.URL;
import java.util.List;
import java.util.Properties;

/**
 * Custom implementation of PersistenceUnitInfo to programmatically configure
 * JPA
 * This replaces the traditional persistence.xml configuration file
 * Used when you need dynamic configuration or when working without XML files
 */
public class CustomPersistenceUnitInfo implements PersistenceUnitInfo {

    private final String puName;

    public CustomPersistenceUnitInfo(String puName) {
        this.puName = puName;
    }

    @Override
    public String getPersistenceUnitName() {
        // Returns the unique identifier for this persistence unit
        // Used by EntityManagerFactory to distinguish between multiple units
        return puName;
    }

    @Override
    public String getPersistenceProviderClassName() {
        // Specifies which JPA provider to use (Hibernate in this case)
        // This tells JPA which implementation to load at runtime
        return "org.hibernate.jpa.HibernatePersistenceProvider";
    }

    @Override
    public PersistenceUnitTransactionType getTransactionType() {
        // RESOURCE_LOCAL: Application manages transactions manually
        // (em.getTransaction().begin/commit)
        // JTA: Container manages transactions automatically (used in application
        // servers)
        // We use RESOURCE_LOCAL because we're in a standalone application
        return PersistenceUnitTransactionType.RESOURCE_LOCAL;
    }

    @Override
    public DataSource getJtaDataSource() {
        // Creates and configures the database connection pool
        // HikariCP is used for connection pooling (faster than default pools)
        // This method is called once during EntityManagerFactory creation
        HikariDataSource dataSource = new HikariDataSource();

        // Database connection parameters - should be externalized in production
        dataSource.setJdbcUrl("jdbc:mysql://localhost:3306/mydb");
        dataSource.setUsername("root");
        dataSource.setPassword("my-secret-pw");

        return dataSource;
    }

    @Override
    public List<String> getManagedClassNames() {
        // Lists all entity classes that JPA should manage
        // These classes will be scanned for annotations and mapped to database tables
        // Called during EntityManagerFactory initialization to build metamodel
        return List.of("org.example.entities.Comment",
                "org.example.entities.Post");
    }

    @Override
    public DataSource getNonJtaDataSource() {
        return null;
    }

    @Override
    public List<String> getMappingFileNames() {
        return null;
    }

    @Override
    public List<URL> getJarFileUrls() {
        return null;
    }

    @Override
    public URL getPersistenceUnitRootUrl() {
        return null;
    }

    @Override
    public boolean excludeUnlistedClasses() {
        return false;
    }

    @Override
    public SharedCacheMode getSharedCacheMode() {
        return null;
    }

    @Override
    public ValidationMode getValidationMode() {
        return null;
    }

    @Override
    public Properties getProperties() {
        // Hibernate-specific configuration properties
        // These are applied when the SessionFactory is created
        Properties props = new Properties();

        // DDL strategy: "create" drops and recreates tables on each run (development
        // only!)
        // "update" only adds new columns/tables, "validate" only checks schema
        // "none" does nothing - use in production with proper database migrations
        props.setProperty("hibernate.hbm2ddl.auto", "create");

        // Specifies the SQL dialect for MySQL database
        // Hibernate uses this to generate database-specific SQL
        props.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");

        // Development settings: shows generated SQL in console
        // Remove in production for performance and security
        props.setProperty("hibernate.show_sql", "true");
        props.setProperty("hibernate.format_sql", "true");

        return props;
    }

    @Override
    public String getPersistenceXMLSchemaVersion() {
        return null;
    }

    @Override
    public ClassLoader getClassLoader() {
        return null;
    }

    @Override
    public void addTransformer(ClassTransformer classTransformer) {

    }

    @Override
    public ClassLoader getNewTempClassLoader() {
        return null;
    }
}
