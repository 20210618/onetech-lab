package com.itheima.reggie.setmeal.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.reggie.setmeal.dto.SetMealDto;
import com.itheima.reggie.entity.Setmeal;

/**
 * SetMealService
 *
 * @author xinyuxinyuan
 * @apiNote 针对表【setMeal(套餐)】的数据库操作Service
 * @since 2022-10-31 11:53:46
 */
public interface SetMealService extends IService<Setmeal> {
    void saveWithDish(SetMealDto setMealDto);

    void deleteWithCheck(String ids);

    void updateWithDish(SetMealDto setMealDto);

    SetMealDto getByIdWithDish(Long id);
}
