/*
 * Copyright (c) 2022 心语心愿
 */

package org.xinyu.website.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.xinyu.website.entity.Page;
import org.xinyu.website.entity.Password;
import org.xinyu.website.entity.Response;
import org.xinyu.website.service.PasswdService;

/**
 * org.xinyu.website.controller.PasswdController
 *
 * @author xinyuxinyuan
 * @since 2022/11/12 13:03
 */
@Slf4j
@RestController
@RequestMapping("/pwd")
public class PasswdController {
    @Autowired
    private PasswdService passwdService;

    @GetMapping("/{curPage}/{pageSize}")
    public Response<Page<Password>> getAll(@PathVariable Integer curPage, @PathVariable Integer pageSize) {
        Page<Password> allPassword = passwdService.getAllPassword(curPage, pageSize);
        return Response.success(allPassword);
    }

    @GetMapping
    public Response<Password> getOne(Integer id) {
        Password result = passwdService.getOnePassword(id);
        if (result != null) {
            return Response.success(result);
        }
        return Response.error("query password id = " + id + " failed");
    }

    @PostMapping
    public Response<String> addOne(Password password) {
        if (passwdService.addPassword(password)) {
            return Response.success("add password success =>\n" + password.toString());
        }
        return Response.error("add password error");
    }

    @PutMapping
    public Response<String> updateOne(Password password) {
        if (passwdService.updatePassword(password)) {
            return Response.success("update password success =>\n" + password.toString());
        }
        return Response.error("update password error");
    }

    @DeleteMapping
    public Response<String> deleteOne(Integer id) {
        Password password = passwdService.getOnePassword(id);
        if (passwdService.deletePassword(id)) {
            return Response.success("delete password success =>\n" + password.toString());
        }
        return Response.error("delete password error");
    }
}
