package com.javastart.helloworld.springbeans.Controler;

import com.javastart.helloworld.springbeans.service.HelloXmlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class XmlControler {

    private final HelloXmlService helloXmlService;

    @Autowired
    public XmlControler(HelloXmlService helloXmlService){
        this.helloXmlService = helloXmlService;
    }

    @GetMapping("/xml")
    public String helloXml(){
        return helloXmlService.hello();
    }
}
