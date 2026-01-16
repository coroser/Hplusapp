package com.test.hplus.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.test.hplus.Repository.RegisterRepository;
import com.test.hplus.beans.User;

@Controller
public class RegisterContoller {
    @Autowired
    private RegisterRepository registerRepository;
    
    @PostMapping("/register")
    public String register(@ModelAttribute("newuser") User user,Model model){
        System.out.println("in register controller");
        registerRepository.save(user);
        model.addAttribute("saved", "User Saved Successfully!:)");
        return "login";
    }
}
