package com.itheima.reggie.setmeal.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.reggie.entity.SetmealDish;
import com.itheima.reggie.setmeal.service.SetmealDishService;
import com.itheima.reggie.mapper.SetmealDishMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * SetmealDishServiceImpl
 *
 * @author xinyuxinyuan
 * @apiNote 针对表【setmeal_dish(套餐菜品关系)】的数据库操作Service实现
 * @since 2022-11-05 02:33:10
 */
@Slf4j
@Service
public class SetmealDishServiceImpl extends ServiceImpl<SetmealDishMapper, SetmealDish>
        implements SetmealDishService {

}




