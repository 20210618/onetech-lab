package com.itheima.reggie.dish.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.reggie.entity.DishFlavor;
import com.itheima.reggie.dish.service.DishFlavorService;
import com.itheima.reggie.mapper.DishFlavorMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * DishFlavorServiceImpl
 *
 * @author xinyuxinyuan
 * @apiNote 针对表【dish_flavor(菜品口味关系表)】的数据库操作Service实现
 * @since 2022-10-31 23:46:39
 */
@Slf4j
@Service
public class DishFlavorServiceImpl extends ServiceImpl<DishFlavorMapper, DishFlavor>
        implements DishFlavorService {

}




