package com.company.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class AppHomeController {

    @RequestMapping(value = "/")
    public String navigateToAppForm() {
        return "redirect:/employee/list";
    }
}
