package service;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Properties;

public class SendOTPService {
    public static void sendOTP(String email, String genOTP){
        String from = "malviyashivani822@gmail.com";
        String password = "gusasqlzgvjozmya";
        String host = "smtp.gmail.com";
        Properties properties = new Properties();
        properties.put("mail.smtp.host",host);
        properties.put("mail.smtp.port","465");
        properties.put("mail.smtp.ssl.enable","true");
        properties.put("mail.smtp.auth","true");
        Session session= Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from,"gusasqlzgvjozmya");
            }
        });


        session.setDebug(true);

        try{
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress(from));
            message.addRecipient(MimeMessage.RecipientType.TO, new InternetAddress(email));
            message.setSubject("your OTP code");
            message.setText("your One time Password for File Enc is "+genOTP);
            System.out.println("Sending....");
            Transport.send(message);
            System.out.println("Sent message successfully....");
        }catch (MessagingException mex){
            mex.printStackTrace();
        }
    }

}
