package com.itheima.springboot2.entity;

import lombok.Data;

/**
 * book
 *
 * @author xinyuxinyuan
 * @since 2022/10/13
 */
@Data
public class Book {
    private Integer bookId;
    private String bookType;
    private String bookName;
    private String bookDescription;
}
