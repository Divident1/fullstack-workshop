package config;

import java.nio.file.Path;
import java.nio.file.Paths;

public class ConfigTest {
    public static void main(String[] args) {
        try {
            // AppConfig Test
            System.out.println("--- AppConfig Test ---");
            AppConfig appConfig = new AppConfig("MyApp", "1.0", 100, 30000);
            Path appPath = Paths.get("config/app.ser");

            ConfigManager.saveConfig(appConfig, appPath);
            System.out.println("Saved AppConfig");

            // Sleep to show time difference
            Thread.sleep(1000);

            AppConfig loadedApp = ConfigManager.loadConfig(appPath);
            System.out.println("Loaded AppConfig: " + loadedApp);
            // Verify transient field
            if (loadedApp.getLastLoaded() != null) {
                System.out.println("Transient lastLoaded is set: " + loadedApp.getLastLoaded());
            }

            // DatabaseConfig Test
            System.out.println("\n--- DatabaseConfig Test ---");
            DatabaseConfig dbConfig = new DatabaseConfig("localhost", 5432, "admin", "secret123");
            Path dbPath = Paths.get("config/db.ser");

            ConfigManager.saveConfig(dbConfig, dbPath);
            System.out.println("Saved DatabaseConfig (Encrypted)");

            DatabaseConfig loadedDb = ConfigManager.loadConfig(dbPath);
            System.out.println("Loaded DatabaseConfig (Decrypted): " + loadedDb);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
