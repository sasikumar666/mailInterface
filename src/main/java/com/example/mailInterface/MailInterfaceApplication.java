package com.example.mailInterface;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import java.util.List;
@SpringBootApplication
public class MailInterfaceApplication implements CommandLineRunner {
    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private JavaMailSender mailSender;

    public static void main(String[] args) {
        SpringApplication.run(MailInterfaceApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {



        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("sasihonor2221@gmail.com");
        message.setSubject("Test Email");
        message.setText("Hello! This is a test email After connected with database...And your mail is  fetched from database.");
        //message.setTo();
        String sql = "SELECT email FROM recipients";
        List<String> emailList = jdbcTemplate.queryForList(sql, String.class);
        String[] recipients = emailList.toArray(new String[0]);
        System.out.println("fetched email from database : ");

    /*   System.out.println(recipients);
        for (String email : recipients) {
            System.out.println(email);
        }
        */

    for(String mail : recipients){

        message.setTo(mail);
        mailSender.send(message);


    }

       // mailSender.send(message);



        System.out.println("Email sent successfully!");
    }
}