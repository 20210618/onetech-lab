package com.itheima.reggie.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.reggie.common.Response;
import com.itheima.reggie.dto.DishDto;
import com.itheima.reggie.entity.Category;
import com.itheima.reggie.entity.Dish;
import com.itheima.reggie.service.CategoryService;
import com.itheima.reggie.service.DishFlavorService;
import com.itheima.reggie.service.DishService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * DishController
 *
 * @author xinyuxinyuan
 * @since 2022/10/31
 */
@Slf4j
@RestController
@RequestMapping("/dish")
public class DishController {
    @Autowired
    private DishService dishService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private DishFlavorService dishFlavorService;

    /**
     * 新增菜品
     *
     * @param dishDto 请求体
     * @return 操作结果
     */
    @PostMapping
    public Response<String> add(@RequestBody DishDto dishDto) {
        log.info("DishController add, param dishDto = {}", dishDto.toString());
        dishService.saveWithFlavor(dishDto);
        return Response.success("新增菜品成功");
    }

    /**
     * 删除---单个或批量删除接口
     *
     * @param ids 单个或多个id
     * @return 操作结果
     */
    @DeleteMapping
    public Response<String> delete(String ids) {
        log.info("DishController delete, param ids = {}", ids);
        List<Dish> list = new ArrayList<>();
        for (String val : ids.split(",")) {
            Dish dish = new Dish();
            dish.setId(Long.parseLong(val));
            dish.setIsDeleted(1);
            list.add(dish);
        }
        dishService.updateBatchById(list);
        return Response.success("删除菜品成功");
    }

    /**
     * 修改菜品
     *
     * @param dishDto 请求体
     * @return 操作结果
     */
    @PutMapping
    public Response<String> editDish(@RequestBody DishDto dishDto) {
        log.info("DishController editDish, param dishDto = {}", dishDto.toString());
        dishService.updateWithFlavor(dishDto);
        return Response.success("修改菜品成功");
    }

    /**
     * 起售停售---批量起售停售接口
     *
     * @param ids    单个或多个id
     * @param status 状态
     * @return 操作结果
     */
    @PostMapping("/status/{status}")
    public Response<String> editStatus(String ids, @PathVariable Integer status) {
        log.info("DishController editStatus, param status = {}, ids = {}", status, ids);
        List<Dish> list = new ArrayList<>();
        for (String val : ids.split(",")) {
            Dish dish = new Dish();
            dish.setId(Long.parseLong(val));
            dish.setStatus(status);
            list.add(dish);
        }
        dishService.updateBatchById(list);
        return Response.success("修改菜品起售停售状态成功");
    }

    /**
     * 菜品信息分页查询
     *
     * @param curPage  当前页号
     * @param pageSize 页码大小
     * @param name     条件查询
     * @return 分页数据
     */
    @GetMapping("/page")
    public Response<IPage<DishDto>> getDishPage(int curPage, int pageSize, String name) {
        IPage<Dish> page = new Page<>(curPage, pageSize);
        //条件构造器
        LambdaQueryWrapper<Dish> lqw = new LambdaQueryWrapper<>();
        lqw.ne(Dish::getIsDeleted, 1);
        //添加过滤条件
        lqw.like(StringUtils.isNotEmpty(name), Dish::getName, name);
        //添加排序条件
        lqw.orderByDesc(Dish::getUpdateTime);
        //执行分页查询
        dishService.page(page, lqw);

        //对象拷贝
        IPage<DishDto> dtoPage = new Page<>();
        BeanUtils.copyProperties(page, dtoPage, "records");
        List<Dish> records = page.getRecords();
        List<DishDto> recordsDto = records.stream().map((item) -> {
            DishDto dishDto = new DishDto();
            BeanUtils.copyProperties(item, dishDto);
            Category category = categoryService.getById(item.getCategoryId());
            if (category != null) {
                dishDto.setCategoryName(category.getName());
            }
            return dishDto;
        }).toList();
        dtoPage.setRecords(recordsDto);
        return Response.success(dtoPage);
    }

    /**
     * 根据id查询菜品信息, 主要用于编辑页面的数据回显
     *
     * @param id 需要查询的菜品id
     * @return 成功则返回菜品信息，否则返回失败消息
     */
    @GetMapping("/{id}")
    public Response<DishDto> queryDishById(@PathVariable Long id) {
        log.info("DishController queryDishById, param id = {}", id);
        DishDto result = dishService.getByIdWithFlavor(id);
        if (result != null) {
            return Response.success(result);
        }
        return Response.error("菜品不存在！！！");
    }
}
