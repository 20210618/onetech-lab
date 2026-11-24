package com.itheima.reggie.setmeal.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.reggie.category.service.CategoryService;
import com.itheima.reggie.common.Response;
import com.itheima.reggie.entity.Category;
import com.itheima.reggie.entity.Setmeal;
import com.itheima.reggie.setmeal.dto.SetMealDto;
import com.itheima.reggie.setmeal.service.SetMealService;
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
 * SetmealController
 *
 * @author xinyuxinyuan
 * @since 2022/11/5
 */
@Slf4j
@RestController
@RequestMapping({"/setmeal"})
public class SetmealController {
    @Autowired
    private SetMealService setMealService;

    @Autowired
    private CategoryService categoryService;

    /**
     * 新增套餐
     *
     * @param setMealDto 数据传输对象
     * @return 操作结果
     */
    @PostMapping
    public Response<String> addSetmeal(@RequestBody SetMealDto setMealDto) {
        log.info("SetmealController addSetmeal, param setMealDto = {}", setMealDto);
        this.setMealService.saveWithDish(setMealDto);
        return Response.success("新增套餐成功");
    }

    /**
     * 单个或批量删除套餐
     *
     * @param ids 需要删除的套餐(组)的id(s)
     * @return 操作结果
     */
    @DeleteMapping
    public Response<String> deleteSetmeal(String ids) {
        log.info("SetmealController deleteSetmeal, param ids = {}", ids);
        this.setMealService.deleteWithCheck(ids);
        return Response.success("删除套餐成功");
    }

    /**
     * 根据id查询套餐信息, 主要用于编辑页面的数据回显
     *
     * @param id 需要查询的套餐id
     * @return 成功则返回套餐信息，否则返回失败消息
     */
    @GetMapping("/{id}")
    public Response<SetMealDto> selectForEcho(@PathVariable Long id) {
        log.info("SetmealController selectForEcho, param id = {}", id);
        SetMealDto result = this.setMealService.getByIdWithDish(id);
        if (result != null) {
            return Response.success(result);
        }
        return Response.error("套餐不存在");
    }

    /**
     * 修改套餐
     *
     * @param setMealDto 数据传输对象
     * @return 操作结果
     */
    @PutMapping
    public Response<String> editSetmeal(@RequestBody SetMealDto setMealDto) {
        log.info("SetMealController editSetmeal, param = {}", setMealDto);
        this.setMealService.updateWithDish(setMealDto);
        return Response.success("修改套餐成功");
    }

    /**
     * 单个或批量设置套餐启售停售
     *
     * @param status 启售:1 停售:0
     * @param ids    需要设置的套餐(组)的id(s)
     * @return 操作结果
     */
    @PostMapping("/status/{status}")
    public Response<String> updateSetmealStatus(@PathVariable Integer status, String ids) {
        log.info("SetMealController updateSetmealStatus, param status = {}, ids = {}", status, ids);
        List<Setmeal> setMeals = new ArrayList<>();
        for (String idValue : ids.split(",")) {
            Setmeal setmeal = new Setmeal();
            setMeals.add(setmeal);
            setmeal.setStatus(status);
            setmeal.setId(Long.parseLong(idValue));
        }
        this.setMealService.updateBatchById(setMeals);
        return Response.success("修改套餐起售停售状态成功");
    }

    /**
     * 套餐信息分页查询
     *
     * @param curPage  当前页号
     * @param pageSize 页码大小
     * @param name     条件查询
     * @return 分页数据
     */
    @GetMapping({"/page"})
    public Response<IPage<SetMealDto>> getSetmealPage(Long curPage, Long pageSize, String name) {
        log.info("SetMealController getSetmealPage 分页...");
        IPage<Setmeal> page = new Page<>(curPage, pageSize);
        LambdaQueryWrapper<Setmeal> lqw = new LambdaQueryWrapper<>();
        lqw.ne(Setmeal::getIsDeleted, 1);
        lqw.like(StringUtils.isNotEmpty(name), Setmeal::getName, name);
        lqw.orderByDesc(Setmeal::getUpdateTime);
        this.setMealService.page(page, lqw);

        IPage<SetMealDto> dtoPage = new Page<>(curPage, pageSize);
        BeanUtils.copyProperties(page, dtoPage, "records");
        List<Setmeal> records = page.getRecords();
        List<SetMealDto> setMealDtos = records.stream().map((record) -> {
            SetMealDto setMealDto = new SetMealDto();
            BeanUtils.copyProperties(record, setMealDto);
            Category category = this.categoryService.getById(record.getCategoryId());
            if (category != null) {
                setMealDto.setCategoryName(category.getName());
            }
            return setMealDto;
        }).toList();
        dtoPage.setRecords(setMealDtos);
        return Response.success(dtoPage);
    }
}