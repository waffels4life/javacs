package com.javacs.projects.file;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;

public final class FileInspector {

    private FileInspector() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static FileInfo inspect(Path path) throws IOException {
        Objects.requireNonNull(path, "Path cannot be null");

        Path normalizedPath = path.toAbsolutePath().normalize();

        if (!Files.isRegularFile(normalizedPath)) {
            throw new IllegalArgumentException("Path is not a regular file");
        }

        if (!Files.isReadable(normalizedPath)) {
            throw new IOException("File is not readable");
        }

        return new FileInfo(
                normalizedPath,
                normalizedPath.getFileName().toString(),
                getExtension(normalizedPath),
                Optional.ofNullable(Files.probeContentType(normalizedPath)),
                Files.size(normalizedPath)
        );
    }

    public static Optional<String> getExtension(Path path) {
        Objects.requireNonNull(path, "Path cannot be null");

        Path fileName = path.getFileName();

        if (fileName == null) {
            return Optional.empty();
        }

        String name = fileName.toString();
        int dotIndex = name.lastIndexOf('.');

        if (dotIndex <= 0 || dotIndex == name.length() - 1) {
            return Optional.empty();
        }

        return Optional.of(
                name.substring(dotIndex + 1).toLowerCase(Locale.ROOT)
        );
    }

    public record FileInfo(
            Path path,
            String name,
            Optional<String> extension,
            Optional<String> mimeType,
            long size
    ) {
        public FileInfo {
            Objects.requireNonNull(path);
            Objects.requireNonNull(name);
            Objects.requireNonNull(extension);
            Objects.requireNonNull(mimeType);
        }
    }
}
