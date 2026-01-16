package com.test.hplus.controllers;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.test.hplus.beans.User;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String goHome(){
        System.out.println("in home controller");
        return "index";
    }

    @GetMapping("/goToSearch")
    public String goToSearch(){
        System.out.println("Going to Search Page");
        return "search";
    }   
    @GetMapping("/goToLogin")
    public String goToLogin()
    {
        System.out.println("going to login");
        return "login";
    }
    
    @GetMapping("/registerUser")
    public String registerUser(){
        System.out.println("registering user");
        return "register";
    }

        @ModelAttribute("newuser") 
        public User getDefaultUser(){
            return new User();
        }
        @ModelAttribute("genderItems")
        public List<String> genderItems(){
            return Arrays.asList(new String[]{"Male","Female","Others"});
        }
}
