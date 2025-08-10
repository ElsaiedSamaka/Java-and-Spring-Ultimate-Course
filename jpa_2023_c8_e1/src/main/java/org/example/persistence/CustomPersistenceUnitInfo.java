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

public class CustomPersistenceUnitInfo implements PersistenceUnitInfo {

    private final String puName;

    public CustomPersistenceUnitInfo(String puName) {
        this.puName = puName;
    }

    @Override
    public String getPersistenceUnitName() {
        return puName;
    }

    @Override
    public String getPersistenceProviderClassName() {
        return "org.hibernate.jpa.HibernatePersistenceProvider";
    }

    @Override
    public PersistenceUnitTransactionType getTransactionType() {
        return PersistenceUnitTransactionType.RESOURCE_LOCAL;
    }

    @Override
    public DataSource getJtaDataSource() {
        HikariDataSource dataSource = new HikariDataSource();

        dataSource.setJdbcUrl("jdbc:mysql://localhost:3306/mydb");
        dataSource.setUsername("root");
        dataSource.setPassword("my-secret-pw");

        return dataSource;
    }

    @Override
    public List<String> getManagedClassNames() {
        return List.of("org.example.entities.Book",
                "org.example.entities.ElectronicDevice",
                "org.example.entities.Product");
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
