package com.example.taskmanager.config;

import com.example.taskmanager.repository.ConnectionManager;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.util.FileCopyUtils;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Initializes the database schema on startup.
 */
@Component
public class DatabaseInitializer implements InitializingBean {

    private final ConnectionManager connectionManager;

    @Autowired
    public DatabaseInitializer(ConnectionManager connectionManager) {
        this.connectionManager = connectionManager;
    }

    /**
     * Executes the initialization logic after all properties are set.
     * Reads schema.sql and executes the SQL scripts to initialize the database.
     *
     * @throws Exception if an error occurs during initialization.
     */
    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("Initializing database schema...");
        try (Connection conn = connectionManager.getConnection();
                Statement stmt = conn.createStatement()) {

            ClassPathResource resource = new ClassPathResource("schema.sql");
            String sql = FileCopyUtils
                    .copyToString(new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8));

            // Execute the script
            stmt.execute(sql);

            System.out.println("Database schema initialized successfully.");

        } catch (SQLException | IOException e) {
            System.err.println("Failed to initialize database schema: " + e.getMessage());
            throw e; // Fail startup if DB init fails
        }
    }
}
