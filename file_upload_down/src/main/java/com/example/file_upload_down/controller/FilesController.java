package com.example.file_upload_down.controller;

import com.example.file_upload_down.util.FileUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * @author jxy
 * @date 2021/6/16
 * @Description
 */
@RestController
@Slf4j
public class FilesController {

    private String path = "E:\\data";

    @PostMapping(value = "/uploadFile")
    public ResponseEntity uploadFile(@RequestParam MultipartFile multipartFile) {
        HashMap<String, Object> data = new HashMap<>(3);
        try {
            String filename = multipartFile.getOriginalFilename();
            //上传文件命名
            String randomName = System.currentTimeMillis() + "." + FileUtil.getExtensionName(filename);
            data.put("fileName", filename);
            data.put("randomName", randomName);
            String filePath = path + "/upload/";
            File file = FileUtil.uploadDefault(multipartFile, filePath);
            data.put("filePath", file.getPath());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity(data, HttpStatus.OK);
    }

    /**
     * filePath路径需要转义
     * fileName 下载到本地的文件名
     * \ -> %5C
     */
    @GetMapping("/downloadFile")
    public void download(@RequestParam String filePath, @RequestParam String fileName, HttpServletRequest request, HttpServletResponse response) throws Exception {
        response.setContentType("text/html;charset=utf-8");
        request.setCharacterEncoding("UTF-8");
        BufferedInputStream bis = null;
        BufferedOutputStream bos = null;
        String[] fileNamePaths = filePath.split("\\.");
        //下载至本地文件名加后缀
        fileName = fileName + "." + fileNamePaths[fileNamePaths.length - 1];
        log.info("下载文件路径：{}", filePath);
        File downLoadFile = new File(filePath);
        if (!downLoadFile.exists()) {
            throw new Exception("文件不存在！");
        }
        try {
            long fileLength = downLoadFile.length();
            response.setContentType("application/x-msdownload;");
            response.setHeader("Content-disposition", "attachment; filename=" + new String(fileName.getBytes("utf-8"), "ISO8859-1"));
            response.setHeader("Content-Length", String.valueOf(fileLength));
            bis = new BufferedInputStream(new FileInputStream(downLoadFile));
            bos = new BufferedOutputStream(response.getOutputStream());
            byte[] buff = new byte[4096];
            int len;
            while ((len = bis.read(buff, 0, buff.length)) != -1) {
                bos.write(buff, 0, len);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (bis != null)
                bis.close();
            if (bos != null)
                bos.close();
        }
    }

    /**
     * 多个文件打包下载
     */
    @GetMapping("/zipDownload")
    public void zipDownload(
//            @RequestParam List<File> fileList,
            HttpServletResponse response) throws Exception {
        List<File> fileList = new ArrayList<>();
        fileList.add(new File("C:\\Users\\24691\\Downloads\\漫画算法：小灰的算法之旅.pdf"));
        fileList.add(new File("C:\\Users\\24691\\Downloads\\江训禹入职通知书.pdf"));
        ServletOutputStream out = response.getOutputStream();
        try {
            ZipOutputStream zout=new ZipOutputStream(new BufferedOutputStream(out));
            int len=0;
            byte[] buf = new byte[4096];
            for (File file : fileList) {
                File parentFile = file.getParentFile();
                String filePath = parentFile.getPath();
                File file1 = new File(filePath);
                if (!file1.exists()){
                    file1.mkdirs();
                }
                zout.putNextEntry(new ZipEntry(file.getName()));
                BufferedInputStream bin = new BufferedInputStream(new FileInputStream(file));
                while ((len = bin.read(buf))!=-1){
                    zout.write(buf,0,len);
                }
                zout.closeEntry();
                bin.close();
            }
            zout.finish();
            zout.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}























