package dev.gabmeula.cooworking_system.home;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class HomeCotroller {

    @RequestMapping("")
    public String home() {
        return "Welcome to the Cooworking System API!";
    }

    
}
