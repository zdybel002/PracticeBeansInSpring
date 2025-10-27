package com.javastart.helloworld.springbeans.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import java.time.OffsetDateTime;

@Configuration
public class JavaConfig {

    @Bean("FullJavaConfigService")
    @Primary
    public com.javastart.helloworld.springbeans.service.JavaConfig javaConfigService() {
       OffsetDateTime offsetDateTime = OffsetDateTime.now();
       com.javastart.helloworld.springbeans.service.JavaConfig javaConfigService = new com.javastart.helloworld.springbeans.service.JavaConfig(offsetDateTime.toString());
       javaConfigService.setDayOfMonth(offsetDateTime.getDayOfMonth());
       return javaConfigService;
    }

    @Bean("PureJavaConfigService")
    public com.javastart.helloworld.springbeans.service.JavaConfig javaConfigService1() {
        OffsetDateTime offsetDateTime = OffsetDateTime.now();
        com.javastart.helloworld.springbeans.service.JavaConfig javaConfigService = new com.javastart.helloworld.springbeans.service.JavaConfig(offsetDateTime.toString());
        return javaConfigService;
    }

}
