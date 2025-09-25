package edu.ccrm.io;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;

public class BackupService {
    public Path backupFolder(Path source, Path backupsRoot, String timestamp) throws IOException {
        Path target = backupsRoot.resolve("backup-" + timestamp);
        Files.createDirectories(target);
        Files.walkFileTree(source, new SimpleFileVisitor<>() {
            @Override
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                Path rel = source.relativize(file);
                Path dest = target.resolve(rel);
                Files.createDirectories(dest.getParent());
                Files.copy(file, dest);
                return FileVisitResult.CONTINUE;
            }
        });
        return target;
    }

    // recursion utility: compute total size
    public long totalSize(Path path) throws IOException {
        if (Files.isRegularFile(path)) {
            return Files.size(path);
        }
        long size = 0;
        try (var stream = Files.list(path)) {
            for (Path p : (Iterable<Path>) stream::iterator) {
                size += totalSize(p);
            }
        }
        return size;
    }
}


