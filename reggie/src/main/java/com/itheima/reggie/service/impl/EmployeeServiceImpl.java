package it.heima.reggie.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import it.heima.reggie.entity.Employee;
import it.heima.reggie.mapper.EmployeeMapper;
import it.heima.reggie.service.EmployeeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * EmployeeController
 *
 * @author xinyuxinyuan
 * @apiNote 针对表【employee(员工信息)】的数据库操作Service实现
 * @since 2022/10/29
 */
@Slf4j
@Service
public class EmployeeServiceImpl extends ServiceImpl<EmployeeMapper, Employee>
        implements EmployeeService {

}




