package com.itheima.reggie.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itheima.reggie.entity.Employee;
import org.apache.ibatis.annotations.Mapper;

/**
 * EmployeeMapper
 *
 * @author xinyuxinyuan
 * @apiNote 针对表【employee(员工信息)】的数据库操作Mapper
 * @since 2022/10/29
 */
@Mapper
public interface EmployeeMapper extends BaseMapper<Employee> {

}




