package com.gpse.basis.web;
import com.gpse.basis.domain.Users.Users;
import com.gpse.basis.domain.Users.UsersNotFoundException;
import com.gpse.basis.domain.Users.UsersService;
import jakarta.mail.MessagingException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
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
    private EmailSenderService senderService;

    @Autowired
    public ForgotPasswordController(UsersService service) {
        this.service = service;
    }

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
    public void processForgotPassword(@RequestBody String email, HttpServletRequest request) {
        String token = usingRandomUUID();
        // Entfernen der Anführungszeichen
        email = email.substring(1, email.length() - 1);
        try {
            service.updateResetPasswordToken(token, email);
            //Den gesamten Link der Anfrage kopieren für die Email die versendet wird.
            String resetPasswordLink = String.valueOf(request.getRequestURL()).replace(request.getServletPath(),
                    "") + "/reset_password?token=" + token;
            sendMail(email, resetPasswordLink);
        } catch (UsersNotFoundException | MessagingException ex) {
            System.out.println("Fehler User nicht gefunden");
        }
    }

    @GetMapping("/reset_password")
    public Boolean showResetPasswordForm(@Param(value = "token") String token) {
        Users user = service.getByResetPasswordToken(token);
        return user != null && user.getResetPasswordToken() != null;
    }

    /**
     * Methode um das Passwort zu aktualisieren.
     * @param credentials beinhaltet Token und neues Passwort
     * @throws UsersNotFoundException
     */
    @PostMapping("/reset_password")
    public void processResetPassword(@RequestBody ForgotPwCmd credentials) throws UsersNotFoundException {
        String token = credentials.getToken();
        String password = credentials.getPassword();
        Users user = service.getByResetPasswordToken(token);
        if (user == null) {
            return;
        }
        service.updatePassword(user, password);
    }

    /**
     * usingRandomUUID erstellt einen zufaelligen String.
     * @return ein zufaelliger String mit Laenge 32
     */
    static String usingRandomUUID() {

        UUID randomUUID = UUID.randomUUID();

        return randomUUID.toString().replaceAll("-", "");

    }

    /**
     * Die Funktion versendet eine Email an einen SMTP Serve. Die Email beihaltet den Link zum Zurücksetzen des
     * Passwortes
     * @param email die Email-Adresse die zurückgesetzt wird.
     * @param link der Zurücksetztungslink
     */
    public void sendMail(String email, String link) throws MessagingException {
        senderService.sendEmail("sesam@support.de", email, "Sesam Passwort zurücksetzen",
                "<div>"
                        + "<p>Über den folgenden Link gelangen Sie zum Passwort ändern Formular:<br><br><br>"
                        + "<a href='" + link + "'>" + link + "</a><br><br><br>"
                        + "Diese E-Mail wurde automatisch generiert.<br>"
                        + "Sollten Sie das Zurücksetzen Ihrer Zugangsdaten nicht"
                        + "angefordert haben, betrachten Sie diese E-Mail<br>"
                        + "bitte als gegenstandslos.<br><br><br>"
                        + "Mit freundlichen Grüßen,<br><br>"
                        + "Ihr Sesam Team</p></div>");
    }
}




