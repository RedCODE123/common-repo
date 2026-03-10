package com.common.scaffold.starter.auth.store;

import com.common.scaffold.core.auth.TokenStore;

public class HybridTokenStore implements TokenStore {

    private final TokenStore primaryStore;
    private final TokenStore fallbackStore;

    public HybridTokenStore(TokenStore primaryStore, TokenStore fallbackStore) {
        this.primaryStore = primaryStore;
        this.fallbackStore = fallbackStore;
    }

    @Override
    public String getString(String key) {
        String value = primaryStore.getString(key);
        if (value != null) {
            return value;
        }
        return fallbackStore.getString(key);
    }

    @Override
    public void setString(String key, String value, long timeoutSeconds) {
        primaryStore.setString(key, value, timeoutSeconds);
        fallbackStore.setString(key, value, timeoutSeconds);
    }

    @Override
    public void delete(String key) {
        primaryStore.delete(key);
        fallbackStore.delete(key);
    }

    @Override
    public long getTimeout(String key) {
        long timeout = primaryStore.getTimeout(key);
        if (timeout != -2) {
            return timeout;
        }
        return fallbackStore.getTimeout(key);
    }

    @Override
    public void updateTimeout(String key, long timeoutSeconds) {
        primaryStore.updateTimeout(key, timeoutSeconds);
        fallbackStore.updateTimeout(key, timeoutSeconds);
    }

    @Override
    public Object getObject(String key) {
        Object value = primaryStore.getObject(key);
        if (value != null) {
            return value;
        }
        return fallbackStore.getObject(key);
    }

    @Override
    public void setObject(String key, Object value, long timeoutSeconds) {
        primaryStore.setObject(key, value, timeoutSeconds);
        fallbackStore.setObject(key, value, timeoutSeconds);
    }

    @Override
    public void updateObject(String key, Object value) {
        primaryStore.updateObject(key, value);
        fallbackStore.updateObject(key, value);
    }

    @Override
    public void deleteObject(String key) {
        primaryStore.deleteObject(key);
        fallbackStore.deleteObject(key);
    }

    @Override
    public long getObjectTimeout(String key) {
        long timeout = primaryStore.getObjectTimeout(key);
        if (timeout != -2) {
            return timeout;
        }
        return fallbackStore.getObjectTimeout(key);
    }

    @Override
    public void updateObjectTimeout(String key, long timeoutSeconds) {
        primaryStore.updateObjectTimeout(key, timeoutSeconds);
        fallbackStore.updateObjectTimeout(key, timeoutSeconds);
    }
}
