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
 * without using persistence.xml file.
 * 
 * WHY: Provides more flexibility and control over JPA configuration compared to
 * XML
 * WHEN: Use when you need dynamic configuration or want to avoid XML
 * configuration files
 */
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
        // WHY: Specifies Hibernate as the JPA implementation
        // WHEN: Always required to tell JPA which provider to use
        return "org.hibernate.jpa.HibernatePersistenceProvider";
    }

    @Override
    public PersistenceUnitTransactionType getTransactionType() {
        // WHY: RESOURCE_LOCAL means application manages transactions (vs JTA for
        // container-managed)
        // WHEN: Use in standalone applications or when not using application server
        // transaction management
        return PersistenceUnitTransactionType.RESOURCE_LOCAL;
    }

    @Override
    public DataSource getJtaDataSource() {
        // WHY: HikariCP provides connection pooling for better performance and resource
        // management
        // WHEN: Always use connection pooling in production applications
        HikariDataSource dataSource = new HikariDataSource();

        // WHY: These credentials should come from environment variables in production
        // WHEN: Never hardcode credentials in production code - use for
        // development/testing only
        dataSource.setJdbcUrl("jdbc:mysql://localhost:3306/mydb");
        dataSource.setUsername("root");
        dataSource.setPassword("my-secret-pw");

        return dataSource;
    }

    @Override
    public List<String> getManagedClassNames() {
        // WHY: Explicitly lists entity classes for JPA to manage
        // WHEN: Required when not using classpath scanning or when you want explicit
        // control
        return List.of("org.example.entities.Course", "org.example.entities.Student",
                "org.example.entities.Enrollment");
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
        // WHY: Hibernate-specific configuration properties control behavior and
        // performance
        // WHEN: These are applied when the SessionFactory is created
        Properties props = new Properties();

        // WHY: "create" drops and recreates tables on each run - useful for
        // development/testing
        // WHEN: Use "create" for development, "update" for minor schema changes,
        // "validate" for production
        // ALTERNATIVES: "none" does nothing - use in production with proper database
        // migrations
        props.setProperty("hibernate.hbm2ddl.auto", "create");

        // WHY: Specifies the SQL dialect for MySQL database - enables database-specific
        // optimizations
        // WHEN: Always specify the correct dialect for your database for optimal SQL
        // generation
        props.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");

        // WHY: Development settings to see what SQL is being generated
        // WHEN: Enable during development for debugging, disable in production for
        // performance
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
