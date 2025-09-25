package edu.ccrm.io;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

public class ImportExportService {
    public List<String[]> importCsv(Path file) throws IOException {
        return Files.lines(file, StandardCharsets.UTF_8)
                .filter(l -> !l.isBlank() && !l.startsWith("#"))
                .map(l -> l.split(","))
                .collect(Collectors.toList());
    }

    public void exportLines(Path file, List<String> lines) throws IOException {
        Files.createDirectories(file.getParent());
        Files.write(file, lines, StandardCharsets.UTF_8);
    }
}


