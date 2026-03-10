package com.common.scaffold.starter.io.service;

import com.common.scaffold.starter.io.config.IoProperties;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class LocalFileStorageService implements FileStorageService {

    private final Path basePath;

    public LocalFileStorageService(IoProperties ioProperties) {
        this.basePath = Paths.get(ioProperties.getBaseDir()).toAbsolutePath().normalize();
    }

    @Override
    public String save(String relativePath, byte[] content) throws IOException {
        Path target = resolveSafePath(relativePath);
        Path parent = target.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        Files.write(target, content);
        return basePath.relativize(target).toString().replace("\\", "/");
    }

    @Override
    public byte[] read(String relativePath) throws IOException {
        Path target = resolveSafePath(relativePath);
        return Files.readAllBytes(target);
    }

    @Override
    public boolean delete(String relativePath) throws IOException {
        Path target = resolveSafePath(relativePath);
        return Files.deleteIfExists(target);
    }

    private Path resolveSafePath(String relativePath) {
        if (relativePath == null || relativePath.trim().isEmpty()) {
            throw new IllegalArgumentException("relativePath is blank");
        }
        Path target = basePath.resolve(relativePath).normalize();
        if (!target.startsWith(basePath)) {
            throw new IllegalArgumentException("relativePath is out of baseDir");
        }
        return target;
    }
}
