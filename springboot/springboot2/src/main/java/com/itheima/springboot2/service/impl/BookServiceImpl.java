package com.itheima.springboot2.service.impl;

import com.itheima.springboot2.controller.Page;
import com.itheima.springboot2.dao.BookDao;
import com.itheima.springboot2.entity.Book;
import com.itheima.springboot2.entity.Response;
import com.itheima.springboot2.service.BookService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * BookServiceImpl
 *
 * @author xinyuxinyuan
 * @since 2022/10/30
 */
@Slf4j
@Service
public class BookServiceImpl implements BookService {
    @Autowired
    private BookDao bookDao;

    @Override
    public boolean addBook(Book book) {
        return bookDao.insertSelective(book) > 0;
    }

    @Override
    public boolean deleteBookByIsDelete(Integer id) {
        return bookDao.updateIsDeleted(id) > 0;
    }

    @Override
    public boolean updateBook(Book book) {
        return bookDao.updateByPrimaryKeySelective(book) > 0;
    }

    @Override
    public Response<Page<Book>> getRecordsPage(Integer curPage, Integer pageSize) {
        int totalNumber = bookDao.count();
        Page<Book> page = new Page<>(curPage, pageSize, totalNumber);
        List<Book> books = bookDao.selectByPage(page.getOffsetNumber(), page.getLimitNumber());
        page.setRecords(books);
        return Response.success(page);
    }

    @Override
    public Book selectById(Integer id) {
        return bookDao.selectByPrimaryKey(id);
    }
}
