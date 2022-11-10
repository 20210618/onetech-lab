package com.itheima.reggie.dish.dao;

import com.itheima.reggie.entity.Dish;
import com.itheima.reggie.entity.DishFlavor;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.util.List;

/**
 * DishDto
 *
 * @author xinyuxinyuan
 * @since 2022/11/1
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class DishDto extends Dish {
    @Serial
    private static final long serialVersionUID = 8315616325154841677L;

    private List<DishFlavor> flavors;

    private String categoryName;
}
