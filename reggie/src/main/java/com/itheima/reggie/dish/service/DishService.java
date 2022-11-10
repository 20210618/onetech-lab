package com.itheima.reggie.dish.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.reggie.dish.dao.DishDto;
import com.itheima.reggie.entity.Dish;

/**
 * DishService
 *
 * @author xinyuxinyuan
 * @apiNote 针对表【dish(菜品管理)】的数据库操作Service
 * @since 2022-10-31 11:54:04
 */
public interface DishService extends IService<Dish> {
    void saveWithFlavor(DishDto dishDto);

    void deleteWithCheck(String ids);

    void updateWithFlavor(DishDto dishDto);

    DishDto getByIdWithFlavor(Long id);
}
