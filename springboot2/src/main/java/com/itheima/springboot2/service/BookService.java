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
    Response<Page<Book>> getRecordsPage(Integer curPage, Integer pageSize);
}
