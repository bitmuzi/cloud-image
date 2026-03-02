package org.example.cloudimagebackend.model.dto.user;

import lombok.Getter;

import java.io.Serializable;

/**
 * 用户注册请求
 */
@Getter
public class UserRegisterRequest implements Serializable {
    private static final long serialVersionUID = -7270680240843979804L;
    private String userAccount;
    private String userPassword;
    private String checkPassword;


}
