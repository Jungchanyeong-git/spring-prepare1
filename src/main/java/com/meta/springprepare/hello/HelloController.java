package com.meta.springprepare.hello;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController { //카멜케이스(처음을 제외한 뒤의 단어는 대문자로 시작 )
    @GetMapping("api/hello" )
    @ResponseBody
    public String hello() {
        return "Hello World!";
    }
}