package com.common.scaffold.starter.io.service;

import java.io.IOException;

public interface FileStorageService {

    String save(String relativePath, byte[] content) throws IOException;

    byte[] read(String relativePath) throws IOException;

    boolean delete(String relativePath) throws IOException;
}
