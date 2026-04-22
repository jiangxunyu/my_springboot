package com.example.file_upload_down.util;

import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;

/**
 * @author jxy
 * @date 2021/6/16
 * @Description
 */
public class FileUtil {

    /**
     * 将文件名解析成文件的上传路径
     */
    public static File uploadDefault(MultipartFile file, String filePath) {
        String name = getFileNameNoEx(file.getOriginalFilename());
        String suffix = getExtensionName(file.getOriginalFilename());
        try {
            String fileName = name + "." + suffix;
            String path = filePath + fileName;
            //getCanonicalFile 可解析正确各种路径
            File dest = new File(path).getCanonicalFile();
            //检测目录是否存在
            if (!dest.getParentFile().exists()){
                dest.getParentFile().mkdirs();
            }
            //文件写入
            file.transferTo(dest);
            return dest;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 下载网络文件
     * @param fileUrl
     * @param path
     */
    public static void downUrlFile(String fileUrl,String path) throws Exception {
        BufferedInputStream bis = null;
        BufferedOutputStream bos = null;
        try {
            URL url = new URL(fileUrl);
            HttpURLConnection conn = (HttpURLConnection)url.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(60*1000);
            InputStream inputStream = conn.getInputStream();
            bis = new BufferedInputStream(inputStream);
            bos = new BufferedOutputStream(Files.newOutputStream(new File(path).toPath()));
            byte[] buff = new byte[4096];
            int len;
            while ((len = bis.read(buff,0,buff.length)) != -1){
                bos.write(buff,0,len);
            }

//            //可以直接将输入流转成字节流
//            byte[] data = readInputStream(inputStream);
//            //创建一个文件对象用来保存图片，默认保存当前工程根目录，起名叫Copy.jpg
//            File imageFile = new File(path);
//            //创建输出流
//            FileOutputStream outStream = new FileOutputStream(imageFile);
//            //写入数据
//            outStream.write(data);
//            //关闭输出流，释放资源
//            outStream.close();
        } finally {
            if (bis != null)
                bis.close();
            if (bos != null)
                bos.close();
        }
    }

    public static byte[] readInputStream(InputStream inStream) throws Exception {
        ByteArrayOutputStream outStream = new ByteArrayOutputStream();
        //创建一个Buffer字符串
        byte[] buffer = new byte[6024];
        //每次读取的字符串长度，如果为-1，代表全部读取完毕
        int len;
        //使用一个输入流从buffer里把数据读取出来
        while ((len = inStream.read(buffer)) != -1) {
            //用输出流往buffer里写入数据，中间参数代表从哪个位置开始读，len代表读取的长度
            outStream.write(buffer, 0, len);
        }
        //关闭输入流
        inStream.close();
        //把outStream里的数据写入内存
        return outStream.toByteArray();
    }

    /**
     * Java文件操作 获取不带扩展名的文件名
     */
    public static String getFileNameNoEx(String filename) {
        if (filename != null && filename.length() > 0){
            int index = filename.lastIndexOf(".");
            if (index > -1 && index < filename.length()){
                return filename.substring(0,index).replace("&","").replace("|","");
            }
        }
        return filename;
    }

    /**
     * 获取文件扩展名，不带 .
     */
    public static String getExtensionName(String filename) {
        if (filename != null && filename.length()>0){
            int index = filename.lastIndexOf(".");
            if (index > -1 && index < filename.length() - 1){
                return filename.substring(index + 1);
            }
        }
        return filename;
    }

    public static void main(String[] args) throws Exception {
        downUrlFile("https://p6-juejin.byteimg.com/tos-cn-i-k3u1fbpfcp/7607afe90616423f8c9f915b877c0f16~tplv-k3u1fbpfcp-zoom-crop-mark:1890:1890:1890:1064.awebp?","E:\\test.jpg");
    }
}
