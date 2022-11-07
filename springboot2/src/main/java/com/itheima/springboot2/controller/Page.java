package com.itheima.springboot2.controller;

import lombok.Data;

import java.util.List;

/**
 * com.itheima.springboot2.controller.Page
 *
 * @author xinyuxinyuan
 * @since 2022/11/5 22:26
 */
@Data
public class Page<T> {
    private List<T> records;
    private Integer curPage;
    private Integer pageSize;
    private Integer totalPage;
    private Integer totalNumber;
    private Integer limitNumber;
    private Integer offsetNumber;

    public Page() {
    }

    public Page(int curPage, int pageSize, int totalNumber) {
        this.totalPage = (int) Math.ceil((double) totalNumber / pageSize);
        curPage = Math.max(curPage, 1);
        curPage = Math.min(curPage, this.totalPage);
        this.curPage = curPage;
        this.pageSize = pageSize;
        this.totalNumber = totalNumber;
        this.limitNumber = pageSize;
        this.offsetNumber = (curPage - 1) * pageSize;
    }
}
