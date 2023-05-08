package com.gpse.basis.web;

import com.gpse.basis.domain.Credentials.CredentialService;
import com.gpse.basis.domain.Users.UserServiceImpl;
import com.gpse.basis.domain.Users.UsersNotFoundException;
import com.gpse.basis.domain.Users.UsersService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.io.UnsupportedEncodingException;
import java.util.Scanner;
import java.util.UUID;








@RestController
@CrossOrigin
@RequestMapping("/api")
public class ForgotPasswordController {

    @Autowired
    private UsersService service;

    @Autowired
    public ForgotPasswordController(UsersService service)
    {
        this.service = service;
    }

    @GetMapping("/forgot_password")
    public String showForgotPasswordForm() {
    return null;
    }

    @PostMapping("/forgot_password")
    /*public void processForgotPassword(@RequestBody String email) {
        System.out.println(email);
    }*/
    public void processForgotPassword(@RequestBody String email, HttpServletRequest request, Model model) {
        //String email = request.getParameter("email");
        String token = usingRandomUUID();
        System.out.println(email);
        System.out.println(token);

        try {
            service.updateResetPasswordToken(token, email);
            //Den gesamten Link der Anfrage kopieren für die Email die versendet wird.
            String resetPasswordLink = String.valueOf(request.getRequestURL()) + "/reset_password?token=" + token;
            System.out.println("§asf");
            //sendEmail(email, resetPasswordLink);
            model.addAttribute("message", "We have sent a reset password link to your email. Please check.");

        } catch (UsersNotFoundException ex) {
            System.out.println("Fehler User nicht gefunden");
            model.addAttribute("error", ex.getMessage());
        }
    }

    @GetMapping("/reset_password")
    public String showResetPasswordForm() {
        return null;

    }

    @PostMapping("/reset_password")
    public String processResetPassword() {
        return null;

    }

    /***
     * usingRandomUUID erstellt einen zufaelligen String
     * @return ein zufaelliger String mit Laenge 32
     */
    static String usingRandomUUID() {

        UUID randomUUID = UUID.randomUUID();

        return randomUUID.toString().replaceAll("-", "");

    }
}