package edu.ccrm.io;

import edu.ccrm.config.AppConfig;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BackupService {
    public Path backupExportFolder() throws IOException {
        Path data = AppConfig.getInstance().getDataFolder();
        Path backups = data.resolve("backups");
        Files.createDirectories(backups);
        String ts = LocalDateTime.now(AppConfig.getInstance().getClock()).format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
        Path dest = backups.resolve("export-" + ts);
        Files.createDirectories(dest);
        if (Files.exists(data)) {
            try (var stream = Files.list(data)) {
                for (Path p : (Iterable<Path>) stream::iterator) {
                    if (Files.isDirectory(p) && p.getFileName().toString().equals("backups")) continue;
                    Path target = dest.resolve(p.getFileName());
                    if (Files.isDirectory(p)) {
                        copyRecursive(p, target);
                    } else {
                        Files.copy(p, target, StandardCopyOption.REPLACE_EXISTING);
                    }
                }
            }
        }
        return dest;
    }

    private void copyRecursive(Path src, Path dest) throws IOException {
        Files.walk(src).forEach(s -> {
            try {
                Path d = dest.resolve(src.relativize(s).toString());
                if (Files.isDirectory(s)) {
                    Files.createDirectories(d);
                } else {
                    Files.copy(s, d, StandardCopyOption.REPLACE_EXISTING);
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
    }
}

package edu.ccrm.io;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicLong;

public class BackupService {

    public Path backupDirectory(Path sourceDir, Path backupsRoot, DateTimeFormatter formatter) throws IOException {
        String ts = formatter.format(LocalDateTime.now());
        Path dest = backupsRoot.resolve("backup-" + ts);
        Files.createDirectories(dest);
        // Copy recursively
        Files.walk(sourceDir).forEach(src -> {
            try {
                Path rel = sourceDir.relativize(src);
                Path target = dest.resolve(rel);
                if (Files.isDirectory(src)) {
                    Files.createDirectories(target);
                } else {
                    Files.copy(src, target, StandardCopyOption.REPLACE_EXISTING);
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        return dest;
    }

    public long computeTotalSizeRecursive(Path dir) throws IOException {
        AtomicLong size = new AtomicLong(0);
        Files.walk(dir).filter(Files::isRegularFile).forEach(p -> {
            try { size.addAndGet(Files.size(p)); } catch (IOException ignored) {}
        });
        return size.get();
    }
}


