package edu.ccrm.config;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class AppConfig {
    private static final AppConfig INSTANCE = new AppConfig();

    private Path dataDirectory;

    private AppConfig() {
    }

    public static AppConfig getInstance() {
        return INSTANCE;
    }

    public void initialize() {
        try {
            Path base = Path.of("data");
            if (!Files.exists(base)) {
                Files.createDirectories(base);
            }
            this.dataDirectory = base;
        } catch (Exception e) {
            throw new IllegalStateException("Failed to initialize AppConfig", e);
        }
    }

    public Path getDataDirectory() {
        return dataDirectory;
    }

    public String timestamp() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
    }
}


