package com.portfolio.portfolio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index() {
        return "index";   // index.html
    }

    @GetMapping("/resume")
    public String resume() {
        return "resume";  // resume.html
    }

    @GetMapping("/projects")
    public String projects() {
        return "projects"; // projects.html
    }

    @GetMapping("/contact")
    public String contact() {
        return "contact"; // contact.html
    }
}
