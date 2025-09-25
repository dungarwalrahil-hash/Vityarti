package edu.ccrm.config;

import java.nio.file.Path;
import java.time.Clock;
import java.time.ZoneId;

public final class AppConfig {
    private static final AppConfig INSTANCE = new AppConfig();

    private Path dataFolder;
    private Clock clock;

    private AppConfig() { }

    public static AppConfig getInstance() {
        return INSTANCE;
    }

    public void load() {
        this.dataFolder = Path.of("data");
        this.clock = Clock.system(ZoneId.systemDefault());
    }

    public Path getDataFolder() {
        return dataFolder;
    }

    public Clock getClock() {
        return clock;
    }
}

package edu.ccrm.config;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.Properties;

/**
 * AppConfig is a Singleton that loads application configuration.
 * Demonstrates: Singleton pattern, NIO.2 Paths/Files, and basic validation.
 */
public final class AppConfig {

    private static volatile AppConfig instance;

    private final Properties properties;

    // Commonly used config values
    private final Path dataDirectory;
    private final Path exportsDirectory;
    private final Path backupsDirectory;

    private AppConfig() {
        this.properties = new Properties();

        // Load properties from project root config.properties if exists, else defaults
        Path configPath = Paths.get("config.properties");
        if (Files.exists(configPath)) {
            try (InputStream in = Files.newInputStream(configPath)) {
                properties.load(in);
            } catch (IOException e) {
                // Fallback on defaults but report
                System.err.println("Warning: Failed to read config.properties: " + e.getMessage());
            }
        }

        this.dataDirectory = ensureDirectory(getOrDefault("app.data.dir", "data"));
        this.exportsDirectory = ensureDirectory(getOrDefault("app.exports.dir", "exports"));
        this.backupsDirectory = ensureDirectory(getOrDefault("app.backups.dir", "backups"));
    }

    public static AppConfig getInstance() {
        if (instance == null) {
            synchronized (AppConfig.class) {
                if (instance == null) {
                    instance = new AppConfig();
                }
            }
        }
        return instance;
    }

    private static Path ensureDirectory(String dir) {
        Objects.requireNonNull(dir, "Directory path must not be null");
        Path path = Paths.get(dir);
        try {
            if (Files.notExists(path)) {
                Files.createDirectories(path);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Failed to create directory: " + dir, e);
        }
        return path.toAbsolutePath().normalize();
    }

    private String getOrDefault(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    public Path getDataDirectory() {
        return dataDirectory;
    }

    public Path getExportsDirectory() {
        return exportsDirectory;
    }

    public Path getBackupsDirectory() {
        return backupsDirectory;
    }

    public Properties getProperties() {
        // Defensive copy to preserve encapsulation
        Properties copy = new Properties();
        copy.putAll(this.properties);
        return copy;
    }

    public DateTimeFormatter getBackupTimestampFormatter() {
        String pattern = properties.getProperty("backup.timestamp.pattern", "yyyyMMdd-HHmmss");
        return DateTimeFormatter.ofPattern(pattern);
    }
}


