/*
 * Copyright (c) 2022 心语心愿
 */

package org.xinyu.website.service;

import org.xinyu.website.entity.Page;
import org.xinyu.website.entity.Password;

/**
 * org.xinyu.website.service.PasswdService
 *
 * @author xinyuxinyuan
 * @since 2022/11/12 13:02
 */
public interface PasswdService {

    Password getOnePassword(Integer id);

    Page<Password> getAllPassword(Integer curPage, Integer pageSize);

    boolean updatePassword(Password password);

    boolean addPassword(Password password);

    boolean deletePassword(Integer id);
}
