package com.itheima.reggie.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.reggie.common.Response;
import com.itheima.reggie.entity.Employee;
import com.itheima.reggie.service.EmployeeService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;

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

    /**
     * 新增员工
     *
     * @param request  请求体
     * @param employee 新增员工信息
     * @return 操作结果
     */
    @PostMapping
    public Response<String> save(HttpServletRequest request, @RequestBody Employee employee) {
        log.info("新增员工 save 操作，新增员工信息为 {}", employee.toString());
        //设置初始密码123456，需要进行md5加密处理
        employee.setCreateTime(LocalDateTime.now());
        employee.setUpdateTime(LocalDateTime.now());
        //获得当前登录用户的id
        long operatorId = (long) request.getSession().getAttribute("employee");
        employee.setCreateUser(operatorId);
        employee.setUpdateUser(operatorId);
        if (StringUtils.isEmpty(employee.getPassword())) {
            employee.setPassword(DigestUtils.md5DigestAsHex("123456".getBytes()));
        }
        employeeService.save(employee);
        return Response.success("新增员工成功！");
    }

    /**
     * 员工信息分页查询
     *
     * @param curPage  当前页号
     * @param pageSize 页码大小
     * @param name     条件查询
     * @return 分页数据
     */
    @GetMapping("/page")
    public Response<IPage<Employee>> selectWithPage(int curPage, int pageSize, String name) {
        log.info("当前页号page = {}, 页码大小pageSize = {}, 条件查询name = {}", curPage, pageSize, name);
        //构造分页构造器
        IPage<Employee> page = new Page<>(curPage, pageSize);
        //构造条件构造器
        LambdaQueryWrapper<Employee> lqw = new LambdaQueryWrapper<>();
        //添加过滤条件
        lqw.like(StringUtils.isNotEmpty(name), Employee::getUsername, name);
        //添加排序条件
        lqw.orderByDesc(Employee::getUpdateTime);
        //执行查询
        employeeService.page(page, lqw);
        return Response.success(page);
    }

    /**
     * 根据id修改员工信息
     *
     * @param request  请求体
     * @param employee 修改员工信息
     * @return 操作结果
     */
    @PutMapping
    public Response<String> updateInfoById(HttpServletRequest request, @RequestBody Employee employee) {
        log.info("修改员工 updateInfoById 操作，修改员工信息为 {}", employee.toString());
        //获得当前登录用户的id
        long operatorId = (long) request.getSession().getAttribute("employee");
        employee.setUpdateTime(LocalDateTime.now());
        employee.setUpdateUser(operatorId);
        employeeService.updateById(employee);
        return Response.success("员工信息修改成功");
    }

    /**
     * 根据id查询员工信息
     *
     * @param id 需要查询的员工id
     * @return 成功则返回员工信息，否则返回失败消息
     */
    @GetMapping("/{id}")
    public Response<Employee> selectById(@PathVariable long id) {
        log.info("根据id查询员工信息……");
        Employee result = employeeService.getById(id);
        if (result != null) {
            return Response.success(result);
        }
        return Response.error("员工不存在");
    }
}
