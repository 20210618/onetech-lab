package com.itheima.reggie.mapper;

import com.itheima.reggie.entity.Dish;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * DishMapper
 *
 * @author xinyuxinyuan
 * @apiNote 针对表【dish(菜品管理)】的数据库操作Mapper
 * @since 2022-10-31 11:54:04
 */
@Mapper
public interface DishMapper extends BaseMapper<Dish> {

}




