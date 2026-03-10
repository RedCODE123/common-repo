package com.common.scaffold.starter.auth.store;

import com.common.scaffold.core.auth.TokenStore;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryTokenStore implements TokenStore {

    private final Map<String, ExpiringValue> stringStore = new ConcurrentHashMap<>();
    private final Map<String, ExpiringValue> objectStore = new ConcurrentHashMap<>();

    @Override
    public String getString(String key) {
        ExpiringValue value = stringStore.get(key);
        if (isExpired(value)) {
            stringStore.remove(key);
            return null;
        }
        return value == null ? null : (String) value.getValue();
    }

    @Override
    public void setString(String key, String value, long timeoutSeconds) {
        stringStore.put(key, new ExpiringValue(value, resolveExpireAt(timeoutSeconds)));
    }

    @Override
    public void delete(String key) {
        stringStore.remove(key);
    }

    @Override
    public long getTimeout(String key) {
        return calculateTimeout(stringStore.get(key));
    }

    @Override
    public void updateTimeout(String key, long timeoutSeconds) {
        ExpiringValue value = stringStore.get(key);
        if (value == null || isExpired(value)) {
            stringStore.remove(key);
            return;
        }
        value.setExpireAt(resolveExpireAt(timeoutSeconds));
    }

    @Override
    public Object getObject(String key) {
        ExpiringValue value = objectStore.get(key);
        if (isExpired(value)) {
            objectStore.remove(key);
            return null;
        }
        return value == null ? null : value.getValue();
    }

    @Override
    public void setObject(String key, Object value, long timeoutSeconds) {
        objectStore.put(key, new ExpiringValue(value, resolveExpireAt(timeoutSeconds)));
    }

    @Override
    public void updateObject(String key, Object value) {
        ExpiringValue current = objectStore.get(key);
        if (current == null || isExpired(current)) {
            objectStore.remove(key);
            return;
        }
        current.setValue(value);
    }

    @Override
    public void deleteObject(String key) {
        objectStore.remove(key);
    }

    @Override
    public long getObjectTimeout(String key) {
        return calculateTimeout(objectStore.get(key));
    }

    @Override
    public void updateObjectTimeout(String key, long timeoutSeconds) {
        ExpiringValue value = objectStore.get(key);
        if (value == null || isExpired(value)) {
            objectStore.remove(key);
            return;
        }
        value.setExpireAt(resolveExpireAt(timeoutSeconds));
    }

    private boolean isExpired(ExpiringValue value) {
        return value != null && value.getExpireAt() > 0 && value.getExpireAt() <= System.currentTimeMillis();
    }

    private long calculateTimeout(ExpiringValue value) {
        if (value == null) {
            return -2;
        }
        if (isExpired(value)) {
            return -2;
        }
        if (value.getExpireAt() <= 0) {
            return -1;
        }
        long remain = (value.getExpireAt() - System.currentTimeMillis()) / 1000;
        return remain > 0 ? remain : -2;
    }

    private long resolveExpireAt(long timeoutSeconds) {
        if (timeoutSeconds < 0) {
            return -1;
        }
        if (timeoutSeconds == 0) {
            return System.currentTimeMillis();
        }
        return System.currentTimeMillis() + timeoutSeconds * 1000;
    }
}
