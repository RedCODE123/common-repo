package com.common.scaffold.core.context;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;

public class LoginUserContext implements Serializable {
    private static final long serialVersionUID = 1L;

    private String userId;
    private String username;
    private List<String> roles = Collections.emptyList();
    private List<String> permissions = Collections.emptyList();

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }

    public List<String> getPermissions() {
        return permissions;
    }

    public void setPermissions(List<String> permissions) {
        this.permissions = permissions;
    }
}
