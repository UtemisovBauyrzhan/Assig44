package kz.aitu.HotelBookingsystem.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
    @GetMapping("/index")
    public String Message(){
        return "Hello World";
    }
}
