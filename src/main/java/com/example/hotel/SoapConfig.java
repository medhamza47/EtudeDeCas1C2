package com.example.hotel;
import org.springframework.context.annotation.*;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.context.ApplicationContext;
import org.springframework.ws.config.annotation.EnableWs;
@Configuration @EnableWs public class SoapConfig {
 @Bean ServletRegistrationBean<MessageDispatcherServlet> soapServlet(ApplicationContext context){
  MessageDispatcherServlet servlet=new MessageDispatcherServlet();
  servlet.setApplicationContext(context);
  return new ServletRegistrationBean<>(servlet,"/services/*");
 }
}

