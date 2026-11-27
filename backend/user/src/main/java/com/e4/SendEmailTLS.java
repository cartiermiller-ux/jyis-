package com.e4;


import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

public class SendEmailTLS {

    public static void main(String[] args) {

        final String username = "goldmansachs1981@gmail.com";
        final String password = "juvhnpseypphhrxy";

        Properties prop = new Properties();
        prop.put("mail.smtp.host", "smtp.gmail.com");
        prop.put("mail.smtp.port", "465");
        prop.put("mail.smtp.auth", "true");
        prop.put("mail.smtp.socketFactory.port", "465");
        prop.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");

        Session session = Session.getInstance(prop,
                new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(username, password);
                    }
                });

        try {

            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress("goldmansachs1981@gmail.com"));
            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse("472504510@qq.com")
            );
            message.setSubject("Test测试");
            message.setText("邮件内容111,"
                    + "\n\n 测试邮件内容");

            Transport.send(message);

            System.out.println("发送成功");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
