package com.itheima.reggie.service;

import com.itheima.reggie.entity.Category;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * CategoryService
 *
 * @author xinyuxinyuan
 * @apiNote 针对表【category(菜品及套餐分类)】的数据库操作Service
 * @since 2022-10-30 23:17:59
 */
public interface CategoryService extends IService<Category> {
    void remove(long id);
}
