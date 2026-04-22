package com.jxy.my_springboot_project.test;

/**
 * @author jxy
 * @date 2021/8/31
 * @Description
 */
import cn.hutool.core.collection.CollUtil;
import cn.hutool.extra.mail.MailAccount;
import cn.hutool.extra.mail.MailUtil;
import com.jxy.my_springboot_project.service.MailService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import javax.annotation.Resource;
import javax.mail.MessagingException;

@RunWith(SpringRunner.class)
@SpringBootTest
public class MailServiceTest {

    @Autowired
    private MailService mailService;

    @Resource
    private TemplateEngine templateEngine;

    @Test
    public void sentMailTest(){
        MailAccount account = new MailAccount();
        account.setHost("smtp.163.com");
        account.setAuth(true);
        account.setFrom("jiangxy2469@163.com");
        account.setUser("jiangxy2469@163.com");
        account.setSslEnable(true);
        account.setPass("GLITKBBEVZDLNMCI");
        account.setPort(465);
        account.setStarttlsEnable(true);
        String msg = "尊敬的用户您好，您的验证码为："+1+"，有效期30分钟，请尽快使用。";
        try {
            MailUtil.send(account, CollUtil.newArrayList("jiangxy2469@163.com"), "测试邮件",msg,false);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @Test
    public void sendSimpleMail() {
        mailService.sendSimpleMail("2469193981@qq.com","测试邮件","这是一款测试邮件");
    }

    @Test
    public void sendHtmlMail() throws MessagingException {

        String content = "<html>\n" +
                "<body>\n" +
                "<h3>hello world</h3>\n" +
                "<h1>html</h1>\n" +
                "<body>\n" +
                "</html>\n";

        mailService.sendHtmlMail("2469193981@qq.com","这是一封HTML邮件",content);
    }

    @Test
    public void sendAttachmentsMail() throws MessagingException {
        String filePath = "C:\\Users\\24691\\Downloads\\contract_jingkong (5).docx";
        String content = "<html>\n" +
                "<body>\n" +
                "<h3>hello world</h3>\n" +
                "<h1>html</h1>\n" +
                "<h1>附件传输</h1>\n" +
                "<body>\n" +
                "</html>\n";
        mailService.sendAttachmentsMail("2469193981@qq.com","这是一封HTML邮件",content, filePath);
    }

    @Test
    public void sendInlinkResourceMail() throws MessagingException {
        //TODO 改为本地图片目录
        String imgPath = "C:\\Users\\24691\\Downloads\\航天 地球 航拍照片 4k风景壁纸_彼岸图网.jpg";
        String rscId = "admxj001";
        String content = "<html>" +
                "<body>" +
                "<h3>hello world</h3>" +
                "<h1>html</h1>" +
                "<h1>图片邮件</h1>" +
                "<img src='cid:"+rscId+"'></img>" +
                "<body>" +
                "</html>";

        mailService.sendInlinkResourceMail("2469193981@qq.com","这是一封图片邮件",content, imgPath, rscId);
    }

    @Test
    public void testTemplateMailTest() throws MessagingException {
        Context context = new Context();
        context.setVariable("id","2469193981");

        String emailContent = templateEngine.process("emailTeplate", context);
        mailService.sendHtmlMail("2469193981@qq.com","这是一封HTML模板邮件",emailContent);

    }
}


