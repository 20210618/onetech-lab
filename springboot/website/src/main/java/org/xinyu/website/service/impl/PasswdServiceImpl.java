/*
 * Copyright (c) 2022 心语心愿
 */

package org.xinyu.website.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.xinyu.website.dao.PasswordDao;
import org.xinyu.website.entity.Page;
import org.xinyu.website.entity.Password;
import org.xinyu.website.service.PasswdService;

import java.util.List;

/**
 * org.xinyu.website.service.impl.PasswdServiceImpl
 *
 * @author xinyuxinyuan
 * @since 2022/11/12 13:03
 */
@Slf4j
@Service
public class PasswdServiceImpl implements PasswdService {
    @Autowired
    private PasswordDao passwordDao;

    @Override
    public Password getOnePassword(Integer id) {
        return passwordDao.selectById(id);
    }

    @Override
    public Page<Password> getAllPassword(Integer curPage, Integer pageSize) {
        int total = passwordDao.getTotalNumber();
        Page<Password> passwordPage = new Page<>(curPage, pageSize, total);
        List<Password> passwords = passwordDao.selectAll(passwordPage);
        passwordPage.setRecords(passwords);
        return passwordPage;
    }

    @Override
    public boolean updatePassword(Password password) {
        return passwordDao.updateSelective(password) == 1;
    }

    @Override
    public boolean addPassword(Password password) {
        return passwordDao.insertSelective(password) == 1;
    }

    @Override
    public boolean deletePassword(Integer id) {
        return passwordDao.delete(id) == 1;
    }
}
