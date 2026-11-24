package com.itheima.reggie.order.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.reggie.common.Response;
import com.itheima.reggie.entity.Orders;
import com.itheima.reggie.order.service.OrdersService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * OrderController
 *
 * @author xinyuxinyuan
 * @since 2022/11/5
 */
@Slf4j
@RestController
@RequestMapping({"/order"})
public class OrderController {
    @Autowired
    private OrdersService ordersService;

    @GetMapping("/page")
    public Response<IPage<Orders>> getOrderDetailPage(Long curPage, Long pageSize, Long number) {
        IPage<Orders> page = new Page<>(curPage, pageSize);
        LambdaQueryWrapper<Orders> lqw = new LambdaQueryWrapper<>();
        lqw.eq(number != null, Orders::getNumber, number);
        ordersService.page(page, lqw);
        return Response.success(page);
    }
}
