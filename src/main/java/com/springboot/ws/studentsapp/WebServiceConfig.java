package com.springboot.ws.studentsapp;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;

@EnableWs
@Configuration
public class WebServiceConfig {

    @Bean
    @SuppressWarnings(value = {"rawtypes", "unchecked"})
    public ServletRegistrationBean messageDispatcherServlet(ApplicationContext context) {

        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(context);
        servlet.setTransformWsdlLocations(true);

        return new ServletRegistrationBean(servlet, "/services/*");
    }

    @Bean
    public DefaultWsdl11Definition students(SimpleXsdSchema studentsSchema) {
        DefaultWsdl11Definition wsdl = new DefaultWsdl11Definition();
        wsdl.setPortTypeName("StudentsPort");
        wsdl.setLocationUri("/services");
        wsdl.setTargetNamespace("https://spring.io/guides/studentws");
        wsdl.setSchema(studentsSchema);
        return wsdl;
    }

    @Bean
    public SimpleXsdSchema studentsSchema() {
        return new SimpleXsdSchema(
                new ClassPathResource("META-INF/schemas/students.xsd")
        );
    }
}