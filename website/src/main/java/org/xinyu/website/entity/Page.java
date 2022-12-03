/*
 * Copyright (c) 2022 心语心愿
 */

package org.xinyu.website.entity;

import lombok.Data;

import java.util.List;

/**
 * org.xinyu.website.entity.Page
 *
 * @author xinyuxinyuan
 * @since 2022/11/12 23:37
 */
@Data
public class Page<T> {
    private List<T> records;
    private Integer totalNumber;
    private Integer totalPage;
    private Integer pageSize;
    private Integer curPage;
    private Integer offset;
    private Integer limit;

    public Page(Integer curPage, Integer pageSize, Integer totalNumber) {
        this.totalNumber = totalNumber;
        this.totalPage = totalNumber / pageSize;
        curPage = Math.max(curPage, 1);
        curPage = Math.min(curPage, this.totalPage);
        this.curPage = curPage;
        this.pageSize = this.limit = pageSize;
        this.offset = (curPage - 1) * pageSize;
    }
}
