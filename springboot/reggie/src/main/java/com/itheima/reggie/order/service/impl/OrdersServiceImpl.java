package com.itheima.reggie.order.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.reggie.entity.Orders;
import com.itheima.reggie.order.service.OrdersService;
import com.itheima.reggie.mapper.OrdersMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * OrdersServiceImpl
 *
 * @author xinyuxinyuan
 * @apiNote 针对表【orders(订单表)】的数据库操作Service实现
 * @since 2022-11-05 17:15:38
 */
@Slf4j
@Service
public class OrdersServiceImpl extends ServiceImpl<OrdersMapper, Orders>
        implements OrdersService {

}




