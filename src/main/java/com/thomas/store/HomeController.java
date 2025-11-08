package com.thomas.store;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {

    @Value("${spring.application.name}")
    private String appName;

    @RequestMapping("/")
    public String index() {
        return getLandingPage();
    }

    private String getLandingPage() {
        return "index.html";
    }

    @RequestMapping("/login")
    public String login() {
        return getLoginPage();
    }

    private String getLoginPage() {
        return "login.html";
    }
}
