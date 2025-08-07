package ru.runner1213.catpanel.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping({"/", "/list", "/logs", "/read", "/visit", "/policy"})
    public String forwardToIndex() {
        return "forward:/index.html";
    }
}

