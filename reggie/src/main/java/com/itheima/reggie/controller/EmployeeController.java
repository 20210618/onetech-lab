package com.itheima.reggie.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.itheima.reggie.common.Response;
import com.itheima.reggie.entity.Employee;
import com.itheima.reggie.service.EmployeeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;

/**
 * EmployeeController
 *
 * @author xinyuxinyuan
 * @since 2022/10/29
 */
@Slf4j
@RestController
@RequestMapping("/employee")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    /**
     * 员工登录
     *
     * @param request  request
     * @param employee employee
     * @return Response<Employee>
     */
    @PostMapping("/login")
    public Response<Employee> login(HttpServletRequest request, @RequestBody Employee employee) {
        //1、将页面提交的密码password进行md5加密处理
        String password = DigestUtils.md5DigestAsHex(employee.getPassword().getBytes());

        //2、根据页面提交的用户名username查询数据库
        LambdaQueryWrapper<Employee> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Employee::getUsername, employee.getUsername());
        Employee result = employeeService.getOne(queryWrapper);

        //3、如果没有查询到则返回登录失败结果
        if (result == null) {
            return Response.error("登录失败");
        }

        //4、密码比对，如果不一致则返回登录失败结果
        if (!result.getPassword().equals(password)) {
            return Response.error("登录失败");
        }

        //5、查看员工状态，如果为已禁用状态，则返回员工已禁用结果
        if (result.getStatus() == 0) {
            return Response.error("账号已禁用");
        }

        //6、登录成功，将员工id存入Session并返回登录成功结果
        request.getSession().setAttribute("employee", result.getId());
        return Response.success(result);
    }

    /**
     * 员工退出
     *
     * @param request request
     * @return Response
     */
    @PostMapping("/logout")
    public Response<String> logout(HttpServletRequest request) {
        request.getSession().removeAttribute("employee");
        return Response.success("退出成功");
    }
}
