package com.common.scaffold.core.auth;

public interface TokenStore {
    String getString(String key);

    void setString(String key, String value, long timeoutSeconds);

    void delete(String key);

    long getTimeout(String key);

    void updateTimeout(String key, long timeoutSeconds);

    Object getObject(String key);

    void setObject(String key, Object value, long timeoutSeconds);

    void updateObject(String key, Object value);

    void deleteObject(String key);

    long getObjectTimeout(String key);

    void updateObjectTimeout(String key, long timeoutSeconds);
}
