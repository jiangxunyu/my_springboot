package com.jxy.my_springboot_project.service;

import javax.mail.MessagingException;

/**
 * @author jxy
 * @date 2021/8/31
 * @Description
 */
public interface MailService {

    void sendSimpleMail(String to, String subject, String content);

    void sendHtmlMail(String to, String subject, String contnet) throws MessagingException;

    void sendAttachmentsMail(String to, String subject, String contnet, String filePath) throws MessagingException;

    void sendInlinkResourceMail(String to, String subject, String contnet, String rscPath, String rscId);
}
