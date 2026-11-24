package com.itheima.reggie.dish.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.reggie.common.CustomException;
import com.itheima.reggie.dish.dao.DishDto;
import com.itheima.reggie.entity.Dish;
import com.itheima.reggie.entity.DishFlavor;
import com.itheima.reggie.mapper.DishMapper;
import com.itheima.reggie.dish.service.DishFlavorService;
import com.itheima.reggie.dish.service.DishService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * DishServiceImpl
 *
 * @author xinyuxinyuan
 * @apiNote 针对表【dish(菜品管理)】的数据库操作Service实现
 * @since 2022-10-31 11:54:04
 */
@Slf4j
@Service
public class DishServiceImpl extends ServiceImpl<DishMapper, Dish>
        implements DishService {
    @Autowired
    private DishFlavorService dishFlavorService;

    /**
     * 新增菜品，同时保存对应的口味数据
     *
     * @param dishDto 数据传输对象
     */
    @Override
    @Transactional
    public void saveWithFlavor(DishDto dishDto) {
        this.save(dishDto);
        Long dishId = dishDto.getId();
        List<DishFlavor> dishFlavor = dishDto.getFlavors();
        dishFlavor = dishFlavor.stream().peek((item) -> item.setDishId(dishId)).collect(Collectors.toList());
        dishFlavorService.saveBatch(dishFlavor);
    }

    /**
     * 删除前确认是否停售, 并且删除为软删除(设置isDeleted=1)
     *
     * @param ids 需要删除的套餐(组)的id(s)
     */
    @Override
    @Transactional
    public void deleteWithCheck(String ids) {
        List<Dish> dishList = new ArrayList<>();
        List<Long> idList = new ArrayList<>();
        for (String val : ids.split(",")) {
            Dish dish = new Dish();
            dishList.add(dish);
            long id = Long.parseLong(val);
            idList.add(id);
            dish.setId(id);
            dish.setIsDeleted(1);
        }
        LambdaQueryWrapper<Dish> lqw = new LambdaQueryWrapper<>();
        lqw.in(Dish::getId, idList);
        lqw.eq(Dish::getStatus, 1);
        if (this.count(lqw) > 0) {
            throw new CustomException("菜品正在售卖中，不能删除");
        }
        this.updateBatchById(dishList);
    }

    /**
     * 更新菜品，同时保存对应的口味数据
     *
     * @param dishDto 数据传输对象
     */
    @Override
    @Transactional
    public void updateWithFlavor(DishDto dishDto) {
        //更新dish表基本信息
        this.updateById(dishDto);
        Long dishId = dishDto.getId();
        //清理当前菜品对应口味数据---dish_flavor表的delete操作
        LambdaQueryWrapper<DishFlavor> lqw = new LambdaQueryWrapper<>();
        lqw.eq(DishFlavor::getDishId, dishId);
        dishFlavorService.remove(lqw);
        //添加当前提交过来的口味数据---dish_flavor表的insert操作
        List<DishFlavor> dishFlavor = dishDto.getFlavors();
        dishFlavor = dishFlavor.stream().peek((item) -> item.setDishId(dishId)).collect(Collectors.toList());
        dishFlavorService.saveBatch(dishFlavor);
    }

    /**
     * 根据id查询菜品信息和对应的口味信息
     *
     * @param id dishId
     * @return dishDto
     */
    @Override
    public DishDto getByIdWithFlavor(Long id) {
        //查询菜品基本信息，从dish表查询
        Dish dish = this.getById(id);
        DishDto dishDto = new DishDto();
        BeanUtils.copyProperties(dish, dishDto);
        //查询当前菜品对应的口味信息，从dish_flavor表查询
        LambdaQueryWrapper<DishFlavor> lqw = new LambdaQueryWrapper<>();
        lqw.eq(DishFlavor::getDishId, dish.getId());
        List<DishFlavor> list = dishFlavorService.list(lqw);
        dishDto.setFlavors(list);
        return dishDto;
    }
}




