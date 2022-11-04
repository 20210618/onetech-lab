package com.itheima.reggie.controller;

import com.itheima.reggie.common.CustomException;
import com.itheima.reggie.common.Response;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.UUID;

/**
 * CommonController
 *
 * @author xinyuxinyuan
 * @since 2022/10/31
 */
@Slf4j
@RestController
@RequestMapping("/common")
public class CommonController {
    @Value("${baseUrl.path}")
    private String baseUrl;

    @PostMapping("/upload")
    public Response<String> upload(MultipartFile file) {
        String originalFilename = file.getOriginalFilename();
        if (originalFilename != null) {
            String suffix = originalFilename.substring(originalFilename.lastIndexOf('.'));
            File dir = new File(baseUrl);
            String fileName = UUID.randomUUID() + suffix;
            if (!dir.exists()) {
                if (!dir.mkdir()) {
                    throw new CustomException("");
                }
            }
            try {
                file.transferTo(new File(baseUrl + fileName));
            } catch (IOException e) {
                e.printStackTrace();
            }
            return Response.success("成功创建文件:" + fileName);
        }
        return Response.error("文件名为空！！！");
    }

    @GetMapping("/download")
    public void download(HttpServletResponse response, String name) {
        try {
            name = baseUrl + name.substring(name.lastIndexOf(':') + 1);
            File file = new File(name);
            if (!file.exists()) {
                return;
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            ServletOutputStream outputStream = response.getOutputStream();
            response.setContentType("image/jpeg");
            int len;
            byte[] write = new byte[1024];
            while ((len = fileInputStream.read(write)) != -1) {
                outputStream.write(write, 0, len);
                outputStream.flush();
            }
            outputStream.close();
            fileInputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
