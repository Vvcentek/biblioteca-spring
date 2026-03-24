package com.example.hola.demo.CONTROLLER;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1")
public class holamundo {

    public String holamundo(){
        return "Hola Mundo....!!!!";
    }
}
