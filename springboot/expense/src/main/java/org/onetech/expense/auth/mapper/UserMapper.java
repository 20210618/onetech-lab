package org.onetech.expense.auth.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.onetech.expense.auth.entity.AppUser;

@Mapper
public interface UserMapper {

    AppUser selectByUsername(@Param("username") String username);

    AppUser selectById(@Param("id") long id);

    int insert(AppUser user);

    int bumpTokenVersion(@Param("id") long id);
}
