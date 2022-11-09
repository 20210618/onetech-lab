package com.itheima.springboot2.service;

import com.itheima.springboot2.controller.Page;
import com.itheima.springboot2.entity.Book;
import com.itheima.springboot2.entity.Response;

/**
 * BookService
 *
 * @author xinyuxinyuan
 * @since 2022/10/30
 */
public interface BookService {
    boolean addBook(Book book);

    boolean deleteBookByIsDelete(Integer id);

    boolean updateBook(Book book);

    Response<Page<Book>> getRecordsPage(Integer curPage, Integer pageSize);

    Book selectById(Integer id);
}
