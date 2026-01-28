package com.weblogin.weblogin.controller;

import com.weblogin.weblogin.model.UserInfo;
import com.weblogin.weblogin.repo.UserInfoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    private final UserInfoRepository repo;

    public LoginController(UserInfoRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/")
    public String mostrarFormulario(Model model) {
        model.addAttribute("userInfo", new UserInfo());
        return "login";
    }

    @PostMapping("/register")
    public String guardar(@ModelAttribute UserInfo userInfo, Model model) {
        repo.save(userInfo);
        model.addAttribute("nombre", userInfo.getNombre());
        return "welcome";
    }
}