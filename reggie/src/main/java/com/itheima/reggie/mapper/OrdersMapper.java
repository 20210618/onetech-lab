package com.itheima.reggie.mapper;

import com.itheima.reggie.entity.Orders;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * OrdersMapper
 *
 * @author xinyuxinyuan
 * @apiNote 针对表【orders(订单表)】的数据库操作Mapper
 * @since 2022-11-05 17:15:38
 */
@Mapper
public interface OrdersMapper extends BaseMapper<Orders> {

}




