package com.itheima.reggie.mapper;

import com.itheima.reggie.entity.Category;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * CategoryMapper
 *
 * @author xinyuxinyuan
 * @apiNote 针对表【category(菜品及套餐分类)】的数据库操作Mapper
 * @since 2022-10-30 23:17:59
 */
@Mapper
public interface CategoryMapper extends BaseMapper<Category> {

}




