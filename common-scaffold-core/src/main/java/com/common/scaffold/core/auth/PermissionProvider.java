package com.common.scaffold.core.auth;

import java.util.List;

public interface PermissionProvider {
    List<String> loadRoles(String userId);

    List<String> loadPermissions(String userId);
}
