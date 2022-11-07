package com.itheima.springboot2.controller.impl;

import com.itheima.springboot2.controller.Page;
import com.itheima.springboot2.entity.Book;
import com.itheima.springboot2.entity.Response;
import com.itheima.springboot2.service.BookService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * com.itheima.springboot2.controller.impl.BookControllerImpl
 *
 * @author xinyuxinyuan
 * @since 2022/11/5 22:19
 */
@Slf4j
@RestController
@RequestMapping("/books")
public class BookControllerImpl {
    @Autowired
    private BookService bookService;

    @GetMapping("/{currentPage}/{pageSize}")
    public Response<Page<Book>> getBookPage(@PathVariable Integer currentPage, @PathVariable Integer pageSize) {
        return bookService.getRecordsPage(currentPage, pageSize);
    }
}
