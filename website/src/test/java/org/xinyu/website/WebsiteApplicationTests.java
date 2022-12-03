/*
 * Copyright (c) 2022 心语心愿
 */

package org.xinyu.website;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.xinyu.website.dao.PasswordDao;

@SpringBootTest
class WebsiteApplicationTests {
    @Autowired
    private PasswordDao passwordDao;

    @Test
    void contextLoads() {
    }

}
