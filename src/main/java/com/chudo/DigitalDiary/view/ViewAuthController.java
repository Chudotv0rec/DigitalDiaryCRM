package com.chudo.DigitalDiary.view;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/view/auth")
public class ViewAuthController {

    @GetMapping("/register")
    public String registrationPage() {
        return "registrationPage";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "loginPage";
    }
}
