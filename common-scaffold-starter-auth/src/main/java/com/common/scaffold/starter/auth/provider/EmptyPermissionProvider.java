package com.common.scaffold.starter.auth.provider;

import com.common.scaffold.core.auth.PermissionProvider;

import java.util.Collections;
import java.util.List;

public class EmptyPermissionProvider implements PermissionProvider {
    @Override
    public List<String> loadRoles(String userId) {
        return Collections.emptyList();
    }

    @Override
    public List<String> loadPermissions(String userId) {
        return Collections.emptyList();
    }
}
