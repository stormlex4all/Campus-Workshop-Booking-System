package org.example.campusworkshopbookingsystem;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

@Controller
public class HomeController {

//    @GetMapping("/")
//    public String home() {
//        return "index";
//    }

    /** Spring Security forwards here (any HTTP method) when a signed-in user lacks the required role. */
    @RequestMapping("/access-denied")
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public String accessDenied() {
        return "errors/403";
    }
}
