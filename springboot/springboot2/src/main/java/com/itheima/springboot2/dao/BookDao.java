package com.itheima.springboot2.dao;

import com.itheima.springboot2.entity.Book;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * BookDao
 *
 * @author xinyuxinyuan
 * @since 2022/10/13
 */
@Mapper
public interface BookDao {
    int insertSelective(Book book);

    int updateIsDeleted(Integer id);

    int updateByPrimaryKeySelective(Book book);

    Book selectByPrimaryKey(Integer id);

    int count();

    List<Book> selectByPage(Integer offsetNumber, Integer limitNumber);
}
