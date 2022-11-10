package com.itheima.reggie.category.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.reggie.common.CustomException;
import com.itheima.reggie.dish.service.DishService;
import com.itheima.reggie.category.service.CategoryService;
import com.itheima.reggie.entity.Category;
import com.itheima.reggie.entity.Dish;
import com.itheima.reggie.entity.Setmeal;
import com.itheima.reggie.mapper.CategoryMapper;
import com.itheima.reggie.setmeal.service.SetMealService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * CategoryServiceImpl
 *
 * @author xinyuxinyuan
 * @apiNote 针对表【category(菜品及套餐分类)】的数据库操作Service实现
 * @since 2022-10-30 23:17:59
 */
@Slf4j
@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category>
        implements CategoryService {
    @Autowired
    private DishService dishService;
    @Autowired
    private SetMealService setMealService;

    /**
     * 根据id删除分类，删除之前需要进行判断
     *
     * @param id CategoryId
     */
    @Override
    public void remove(long id) {
        //查询当前分类是否关联了菜品，如果已经关联，抛出一个业务异常
        LambdaQueryWrapper<Dish> lqwDish = new LambdaQueryWrapper<>();
        //添加查询条件，根据分类id进行查询
        lqwDish.eq(Dish::getCategoryId, id);
        if (dishService.count(lqwDish) > 0) {
            //已经关联菜品，抛出一个业务异常
            throw new CustomException("当前分类下关联了菜品，不能删除");
        }
        //查询当前分类是否关联了套餐，如果已经关联，抛出一个业务异常
        LambdaQueryWrapper<Setmeal> lqwSetMeal = new LambdaQueryWrapper<>();
        //添加查询条件，根据分类id进行查询
        lqwSetMeal.eq(Setmeal::getCategoryId, id);
        if (setMealService.count(lqwSetMeal) > 0) {
            //已经关联套餐，抛出一个业务异常
            throw new CustomException("当前分类下关联了套餐，不能删除");
        }
        //正常删除分类
        super.removeById(id);
    }
}




