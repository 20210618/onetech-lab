package com.itheima.springboot2.controller.impl;

import com.itheima.springboot2.controller.Page;
import com.itheima.springboot2.entity.Book;
import com.itheima.springboot2.entity.Response;
import com.itheima.springboot2.service.BookService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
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

    @GetMapping("/{id}")
    public Response<Book> selectEcho(@PathVariable Integer id) {
        Book book = bookService.selectById(id);
        return Response.success(book);
    }

    @DeleteMapping("/{id}")
    public Response<Boolean> deleteBook(@PathVariable Integer id) {
        if (bookService.deleteBookByIsDelete(id)) {
            return Response.success(Boolean.TRUE);
        }
        return Response.error("delete " + id + " error");
    }

    @PutMapping
    public Response<Boolean> updateBook(Book book) {
        if (bookService.updateBook(book)) {
            return Response.success(Boolean.TRUE);
        }
        return Response.error("update " + book.getBookId() + " error");
    }

    @PostMapping
    public Response<Boolean> addBook(Book book) {
        if (bookService.addBook(book)) {
            return Response.success(Boolean.TRUE);
        }
        return Response.error("add error");
    }
}
