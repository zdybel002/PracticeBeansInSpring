package com.javastart.helloworld.springbeans.Controler;

import com.javastart.helloworld.springbeans.service.JavaConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JavaConfigController {

    private final JavaConfig javaConfig;

    @Autowired
    public JavaConfigController (JavaConfig javaConfig){
        this.javaConfig = javaConfig;
    }

    @GetMapping("/java")
    public String hello(){
       return javaConfig.hello();
    }
}
