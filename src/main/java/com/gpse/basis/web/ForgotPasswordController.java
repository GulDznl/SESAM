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
    public void processForgotPassword(@RequestBody String email, Model model) {
        //String email = request.getParameter("email");
        String token = usingRandomUUID();
        System.out.println(email);
        System.out.println(token);

        try {
            service.updateResetPasswordToken(token, email);
            String resetPasswordLink = Utility.getSiteURL(request) + "/reset_password?token=" + token;
            sendEmail(email, resetPasswordLink);
            model.addAttribute("message", "We have sent a reset password link to your email. Please check.");

        } catch (UsersNotFoundException ex) {
            model.addAttribute("error", ex.getMessage());
        } catch (UnsupportedEncodingException e) {
            model.addAttribute("error", "Error while sending email");
        } catch (UsersNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public void sendEmail(){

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