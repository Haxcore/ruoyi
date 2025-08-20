package com.supcon.ots.common.controller;

import cn.dev33.satoken.annotation.SaCheckRole;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import com.supcon.common.core.domain.R;
import com.supcon.common.core.utils.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;

@Slf4j
@RestController
public class UploadController {

    /**
     * 上传文件到服务器
     * @param file 文件
     * @param dir 文件夹 （基础文件夹为/usr/local/soft/）
     * @param overwrite 如果文件已存在是否覆盖
     * @return 文件名
     */
    @SaCheckRole("superadmin")
    @PostMapping(value = "/uploadToServer", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public R<String> upload(@RequestPart("file") MultipartFile file, @RequestParam(defaultValue = "false") Boolean overwrite, @RequestParam(defaultValue = "") String dir) {
        String baseDir = "/usr/local/soft/file/";
        String originalFilename = file.getOriginalFilename();
        if (StringUtils.isNotBlank(dir)) {
            if (dir.startsWith("/")) {
                dir = dir.substring(1);
            }
            if (!dir.endsWith("/")) {
                dir = dir + "/";
            }
        }
        String destFileName = baseDir + dir + originalFilename;
        InputStream inputStream = null;
        try {
            inputStream = file.getInputStream();
            if (!overwrite && FileUtil.exist(destFileName)) {
                destFileName = destFileName.substring(0, destFileName.lastIndexOf(".")) + "-" + IdUtil.simpleUUID() + "." + FileUtil.extName(destFileName);
            }
            FileUtil.writeFromStream(inputStream, destFileName);
            return R.ok("操作成功", "上传成功，文件名：" + destFileName);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
