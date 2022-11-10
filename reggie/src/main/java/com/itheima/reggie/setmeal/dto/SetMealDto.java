package com.itheima.reggie.setmeal.dto;

import com.itheima.reggie.entity.Setmeal;
import com.itheima.reggie.entity.SetmealDish;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.util.List;

/**
 * SetMealDto
 *
 * @author xinyuxinyuan
 * @since 2022/11/5
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class SetMealDto extends Setmeal {
    @Serial
    private static final long serialVersionUID = 2752729632513057986L;

    private List<SetmealDish> setmealDishes;

    private String CategoryName;
}
