package com.itheima.reggie.setmeal.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.reggie.common.CustomException;
import com.itheima.reggie.setmeal.dto.SetMealDto;
import com.itheima.reggie.entity.Setmeal;
import com.itheima.reggie.entity.SetmealDish;
import com.itheima.reggie.mapper.SetMealMapper;
import com.itheima.reggie.setmeal.service.SetMealService;
import com.itheima.reggie.setmeal.service.SetmealDishService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * SetMealServiceImpl
 *
 * @author xinyuxinyuan
 * @apiNote 针对表【setMeal(套餐)】的数据库操作Service实现
 * @since 2022/10/29
 */
@Slf4j
@Service
public class SetMealServiceImpl extends ServiceImpl<SetMealMapper, Setmeal>
        implements SetMealService {
    @Autowired
    private SetmealDishService setmealDishService;

    /**
     * 新增套餐，同时保存对应的菜品数据
     *
     * @param setMealDto 数据传输对象
     */
    @Override
    @Transactional
    public void saveWithDish(SetMealDto setMealDto) {
        this.save(setMealDto);
        List<SetmealDish> setmealDishes = setMealDto.getSetmealDishes();
        setmealDishes = setmealDishes.stream().peek((dish) -> dish.setSetmealId(setMealDto.getId())).collect(Collectors.toList());
        setmealDishService.saveBatch(setmealDishes);
    }

    /**
     * 删除前确认是否停售, 并且删除为软删除(设置isDeleted=1)
     *
     * @param ids 需要删除的套餐(组)的id(s)
     */
    @Override
    @Transactional
    public void deleteWithCheck(String ids) {
        List<Setmeal> setmealList = new ArrayList<>();
        List<Long> idList = new ArrayList<>();
        for (String val : ids.split(",")) {
            Setmeal setmeal = new Setmeal();
            setmealList.add(setmeal);
            long id = Long.parseLong(val);
            idList.add(id);
            setmeal.setId(id);
            setmeal.setIsDeleted(1);
        }
        LambdaQueryWrapper<Setmeal> lqw = new LambdaQueryWrapper<>();
        lqw.in(Setmeal::getId, idList);
        lqw.eq(Setmeal::getStatus, 1);
        if (this.count(lqw) > 0) {
            throw new CustomException("套餐正在售卖中，不能删除");
        }
        this.updateBatchById(setmealList);
    }

    @Override
    @Transactional
    public void updateWithDish(SetMealDto setMealDto) {
        this.updateById(setMealDto);
        Long setMealId = setMealDto.getId();
        //清理当前菜品对应口味数据---dish_flavor表的delete操作
        LambdaQueryWrapper<SetmealDish> lqw = new LambdaQueryWrapper<>();
        lqw.eq(SetmealDish::getSetmealId, setMealId);
        setmealDishService.remove(lqw);
        //添加当前提交过来的口味数据---dish_flavor表的insert操作
        List<SetmealDish> setmealDishes = setMealDto.getSetmealDishes();
        setmealDishes = setmealDishes.stream().peek((item) -> item.setSetmealId(setMealId)).collect(Collectors.toList());
        setmealDishService.saveBatch(setmealDishes);
    }

    @Override
    public SetMealDto getByIdWithDish(Long id) {
        //查询setmeal
        Setmeal setmeal = this.getById(id);
        //复制属性
        SetMealDto setMealDto = new SetMealDto();
        BeanUtils.copyProperties(setmeal, setMealDto);
        //根据setmeal id查询对应的setmealDish
        LambdaQueryWrapper<SetmealDish> lqw = new LambdaQueryWrapper<>();
        lqw.eq(SetmealDish::getSetmealId, id);
        List<SetmealDish> setmealDishList = this.setmealDishService.list(lqw);
        setMealDto.setSetmealDishes(setmealDishList);
        return setMealDto;
    }
}




