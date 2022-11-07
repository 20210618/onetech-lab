package com.itheima.springboot2.dao;

import com.itheima.springboot2.entity.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

/**
 * com.itheima.springboot2.dao.BookDaoTest
 *
 * @author xinyuxinyuan
 * @since 2022/11/6 16:41
 */
@SpringBootTest
public class BookDaoTest {
    @Autowired
    private BookDao bookDao;

    @Test
    public void testDao() {
        List<Book> books = bookDao.selectByPage(0, 5);
        for (Book book : books) {
            System.out.println(book);
        }
    }
}
