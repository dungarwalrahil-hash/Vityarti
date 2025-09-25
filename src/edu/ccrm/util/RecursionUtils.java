package edu.ccrm.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class RecursionUtils {
    private RecursionUtils() {}

    public static long totalSize(Path path) throws IOException {
        if (Files.isSymbolicLink(path)) return 0; // avoid cycles
        if (Files.isRegularFile(path)) return Files.size(path);
        if (Files.isDirectory(path)) {
            long sum = 0;
            try (var stream = Files.list(path)) {
                for (Path p : (Iterable<Path>) stream::iterator) {
                    sum += totalSize(p);
                }
            }
            return sum;
        }
        return 0;
    }
}

package edu.ccrm.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class RecursionUtils {
    private RecursionUtils() {}

    // Demonstrates recursion with depth-first traversal to compute total size
    public static long computeTotalSizeRecursive(Path path) throws IOException {
        if (Files.isRegularFile(path)) {
            return Files.size(path);
        }
        long total = 0L;
        if (Files.isDirectory(path)) {
            for (Path child : Files.newDirectoryStream(path)) {
                total += computeTotalSizeRecursive(child);
            }
        }
        return total;
    }
}


