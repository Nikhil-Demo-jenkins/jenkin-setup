package com.jenkins.jenkins;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("get")
public class jenkinscontroller {

    @GetMapping("/data")
    public  String get()
    {
        return "Jenkins setup is done this is jenkins now we canntn stop this";
    }

}
