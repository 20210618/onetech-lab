package com.itheima.springboot2.controller;

import com.itheima.springboot2.entity.Book;
import com.itheima.springboot2.entity.Response;

/**
 * com.itheima.springboot2.controller.BookController
 *
 * @author xinyuxinyuan
 * @since 2022/11/5 22:13
 */
public interface BookController {
    Response<Page<Book>> getBookPage(Integer currentPage, Integer pageSize);
}
