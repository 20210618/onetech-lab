/*
 * Copyright (c) 2022 心语心愿
 */

package org.xinyu.website.entity;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * org.xinyu.website.entity.Password
 *
 * @author xinyuxinyuan
 * @since 2022/11/12 12:42
 */
@Data
public class Password implements Serializable {
    @Serial
    private static final long serialVersionUID = -1270322723340221309L;

    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 应用名称
     */
    private String name;

    /**
     * 账号
     */
    private String account;

    /**
     * 密码
     */
    private String password;

    /**
     * 电子邮件
     */
    private String email;

    /**
     * 附加说明
     */
    private String description;
}
