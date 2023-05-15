package com.gpse.basis.web;
import com.gpse.basis.domain.Users.UsersNotFoundException;
import com.gpse.basis.domain.Users.UsersService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;


/**
 * Diese Klasse kümmert sich um alle Backend Funktionen die für das Passwort zuruecksetzen benoetigt werden.
 */
@RestController
@CrossOrigin
@RequestMapping("/api")
public class ForgotPasswordController {

    @Autowired
    private UsersService service;

    @Autowired
    public ForgotPasswordController(UsersService service) {
        this.service = service;
    }

    @Autowired
    private EmailSenderService senderService;

    @GetMapping("/forgot_password")
    public String showForgotPasswordForm() {
    return null;
    }

    /**
     * Diese Methode kuemmert sich um das erstellen eines Sicherheitstokens und dem zugehoerigen Link der an den Nutzer
     * versendet wird.
     * @param email ist die Email Adresse des Nutzers.
     * @param request sind die HTTP request daten.
     */
    @PostMapping("/forgot_password")
    /*public void processForgotPassword(@RequestBody String email) {
        System.out.println(email);
    }*/
    public void processForgotPassword(@RequestBody String email, HttpServletRequest request) {
        String token = usingRandomUUID();
        // Entfernen der Anführungszeichen
        email = email.substring(1, email.length() - 1);
        System.out.println(email);
        System.out.println(token);

        try {
            service.updateResetPasswordToken(token, email);
            //Den gesamten Link der Anfrage kopieren für die Email die versendet wird.
            String resetPasswordLink = String.valueOf(request.getRequestURL()) + "/reset_password?token=" + token;
            System.out.println("§asf");
            sendMail();
            //sendEmail(email, resetPasswordLink);
        } catch (UsersNotFoundException ex) {
            System.out.println("Fehler User nicht gefunden");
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

    /**
     * usingRandomUUID erstellt einen zufaelligen String.
     * @return ein zufaelliger String mit Laenge 32
     */
    static String usingRandomUUID() {

        UUID randomUUID = UUID.randomUUID();

        return randomUUID.toString().replaceAll("-", "");

    }

    public void sendMail() {
        senderService.sendEmail();
    }
}
