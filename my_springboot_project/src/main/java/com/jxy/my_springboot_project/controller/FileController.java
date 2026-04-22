package com.jxy.my_springboot_project.controller;

import com.jxy.my_springboot_project.execption.BadRequestException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.*;

/**
 * @author jxy
 * @date 2021/9/12
 * @Description
 */
@RequestMapping("/file")
@RestController
public class FileController {

    /**
     * 上传文件
     *
     * @param files
     * @return
     * @throws IOException
     */
    @PostMapping("/uploads")
    public boolean uploadFiles(MultipartFile[] files) throws IOException {
        if (files.length == 0) {
            throw new BadRequestException("上传文件为空，请重新上传！");
        }
        File file = null;
        String path = "C:\\Users\\24691\\Desktop\\";
//        files.transferTo(new File(path + files.getOriginalFilename()));
        for (int i = 0; i < files.length; i++) {
            System.err.println("第" + i + "个文件的大小为" + files[i].getSize());
            System.err.println("第" + i + "个文件是否为空" + files[i].isEmpty());
            System.err.println("第" + i + "个文件的媒体类型为" + files[i].getContentType());
            System.err.println("第" + i + "个文件的文件名为" + files[i].getName());
            System.err.println("第" + i + "个文件的源文件名为" + files[i].getOriginalFilename());
            file = new File(path + files[i].getOriginalFilename());
            files[i].transferTo(file);
        }
        return true;
    }

    @RequestMapping("/download2")
    public ResponseEntity<Object> download2(@RequestParam String resource) throws Exception {
        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
//        headers.set("Content-Disposition", "attachment; filename=\"" + URLEncoder.encode(resource, "utf-8") + "\"");
        //支持中文
        headers.set("Content-Disposition", "attachment;filename=" + new String(resource.getBytes("gb2312"), "ISO8859-1"));
//        headers.setContentType("application/msword");
        InputStream inputStream = null;
        try {
            inputStream = new BufferedInputStream(new FileInputStream(resource));

            byte[] buffer = new byte[1024];
            int len = 0;
//            BufferedOutputStream bos = new BufferedOutputStream(new ByteOutputStream());
            BufferedOutputStream bos = new BufferedOutputStream(null);
            while ((len = inputStream.read(buffer)) != -1) {
                bos.write(buffer, 0, len);
            }
            bos.close();
            inputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return new ResponseEntity<>(headers, HttpStatus.OK);
    }

    @RequestMapping("/download")
    public boolean download(HttpServletResponse response, @RequestParam String resource) {
        try {
            // 指定下载的文件名--设置响应头,支持中文
            response.setHeader("Content-Disposition", "attachment;filename=" + new String(resource.getBytes("gb2312"), "ISO8859-1"));
//            设置文件扩展名
//            response.setContentType("application/msword");
//            response.addHeader("Access-Control-Expose-Headers", "Content-Disposition");
//            response.addHeader("Access-Control-Allow-Headers", "Content-Disposition");

            byte[] buff = new byte[1024];
            BufferedInputStream bis = null;
            OutputStream os = null;
            try {
                os = response.getOutputStream();
                bis = new BufferedInputStream(new FileInputStream(resource));
                int i = bis.read(buff);
                while (i != -1) {
                    os.write(buff, 0, buff.length);
                    os.flush();
                    i = bis.read(buff);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }

//            InputStream in = new BufferedInputStream(new FileInputStream(resource));
//            // outputstram
//            OutputStream out = new BufferedOutputStream(response.getOutputStream());
//            byte[] bytes = new byte[1024];
//            int len = 0;
//            while ((len = in.read(bytes))>0){
//                out.write(bytes,0,len);
//            }
//            in.close();
//            out.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return true;
    }

    @RequestMapping(value = "download1")
    public boolean download(HttpServletResponse res) throws IOException {
        File file = new File("E:\\个人文件\\公租房补贴.doc");
        String fileName = "公租房补贴.doc";
        //支持中文名
        res.setHeader("Content-Disposition", "attachment;filename=" + new String(fileName.getBytes("gb2312"), "ISO8859-1"));
//        res.setHeader("Content-Disposition", "attachment;filename=" + fileName);
        byte[] buff = new byte[1024];
        BufferedInputStream bis = null;
        OutputStream os = null;
        try {
            os = res.getOutputStream();
            bis = new BufferedInputStream(new FileInputStream(file));
            int i = bis.read(buff);
            while (i != -1) {
                os.write(buff, 0, buff.length);
                os.flush();
                i = bis.read(buff);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (bis != null) {
                try {
                    bis.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        System.out.println("success");
        return false;
    }

    public static void main(String[] args) throws UnsupportedEncodingException {
        String gb2312 = new String("E:\\个人文件\\公租房补贴.doc".getBytes("gb2312"), "ISO8859-1");
        System.out.println(gb2312);
    }
}
