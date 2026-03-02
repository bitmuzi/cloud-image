package org.example.cloudimagebackend.model.dto.user;

import lombok.Data;

import java.io.Serializable;

/**
 * 用户登录请求
 */
@Data
public class UserLoginRequest implements Serializable {
    private static final long serialVersionUID = -5156023136318845949L;
    private String userAccount;
    private String userPassword;
}
