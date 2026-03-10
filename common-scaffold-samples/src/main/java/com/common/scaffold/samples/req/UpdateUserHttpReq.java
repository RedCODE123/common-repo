package com.common.scaffold.samples.req;

import java.io.Serializable;

/**
 * 更新用户请求对象
 */
public class UpdateUserHttpReq implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private String nickname;
    private String email;
    private String phone;
    private Integer status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}
