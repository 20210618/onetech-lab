/*
 * Copyright (c) 2022 心语心愿
 */

package org.xinyu.website.dao;

import org.apache.ibatis.annotations.Mapper;
import org.xinyu.website.entity.Page;
import org.xinyu.website.entity.Password;

import java.util.List;

/**
 * org.xinyu.website.dao.PasswordDao
 *
 * @author xinyuxinyuan
 * @since 2022/11/12 13:05
 */
@Mapper
public interface PasswordDao {
    int getTotalNumber();

    Password selectById(Integer id);

    List<Password> selectAll(Page page);

    int updateSelective(Password password);

    int insertSelective(Password password);

    int delete(Integer id);
}
