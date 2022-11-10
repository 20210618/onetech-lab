package com.itheima.reggie.category.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.reggie.category.service.CategoryService;
import com.itheima.reggie.common.Response;
import com.itheima.reggie.entity.Category;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.math.BigInteger;
import java.util.List;

/**
 * CategoryController
 *
 * @author xinyuxinyuan
 * @since 2022/10/30
 */
@Slf4j
@Controller
@ResponseBody
@RequestMapping("/category")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    /**
     * 新增分类
     *
     * @param category 新增分类信息
     * @return 操作结果
     */
    @PostMapping
    public Response<String> addCategory(@RequestBody Category category) {
        log.info("category信息为:{}", category);
        categoryService.save(category);
        return Response.success("新增分类成功");
    }

    /**
     * 根据id删除分类
     *
     * @param id 分类id
     * @return 操作结果
     */
    @DeleteMapping
    public Response<String> deleteCategory(long id) {
        log.info("删除分类 id 为 {}", id);
        categoryService.remove(id);
        return Response.success("分类信息删除成功");
    }

    /**
     * 根据id修改分类信息
     *
     * @param category 分类信息
     * @return 操作结果
     */
    @PutMapping
    public Response<String> editCategory(@RequestBody Category category) {
        log.info("修改分类信息: {}", category);
        categoryService.updateById(category);
        return Response.success("修改分类信息成功");
    }

    /**
     * 分页查询
     *
     * @param curPage  当前页号
     * @param pageSize 页码大小
     * @return 分页数据
     */
    @GetMapping("/page")
    public Response<IPage<Category>> getCategoryPage(int curPage, int pageSize) {
        log.info("分类信息分页……");
        IPage<Category> page = new Page<>(curPage, pageSize);
        LambdaQueryWrapper<Category> lqw = new LambdaQueryWrapper<>();
        lqw.orderByDesc(Category::getSort);
        categoryService.page(page, lqw);
        return Response.success(page);
    }

    /**
     * 根据条件查询分类数据
     *
     * @param category 分类信息
     * @return 列表数据
     */
    @GetMapping("/list")
    public Response<List<Category>> getCategoryList(Category category) {
        LambdaQueryWrapper<Category> lqw = new LambdaQueryWrapper<>();
        Integer type = category.getType();
        lqw.eq(type != null, Category::getType, type);
        lqw.orderByDesc(Category::getSort).orderByDesc(Category::getUpdateTime);
        return Response.success(categoryService.list(lqw));
    }

    @GetMapping("/{id}")
    public Response<Category> queryCategoryById(@PathVariable BigInteger id) {
        log.info("根据id查询分类信息……");
        Category result = categoryService.getById(id);
        if (result != null) {
            return Response.success(result);
        }
        return Response.error("error");
    }
}
