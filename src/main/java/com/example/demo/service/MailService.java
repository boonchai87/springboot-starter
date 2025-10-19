package com.example.demo.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailService {

  private final JavaMailSender sender;

  @Value("${app.mail.from:noreply@example.com}")
  private String from;

  public MailService(JavaMailSender s){
    this.sender=s;
  }

  public void send(String to, String subject, String text){
    SimpleMailMessage m = new SimpleMailMessage();
    m.setFrom(from); m.setTo(to);
    m.setSubject(subject);
    m.setText(text);
    sender.send(m);
  }
}
