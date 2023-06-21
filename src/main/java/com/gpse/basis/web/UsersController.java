package com.gpse.basis.web;

import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.domain.Credentials.CredentialService;
import com.gpse.basis.domain.Users.UserAlreadyExistsException;
import com.gpse.basis.domain.Users.Users;
import com.gpse.basis.domain.Users.UsersNotFoundException;
import com.gpse.basis.domain.Users.UsersService;
import com.gpse.basis.web.cmd.UsersCmd;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.security.Principal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Controller für die User Klasse.
 */
@RestController
@CrossOrigin
@RequestMapping("/api")
public class UsersController {

    private final UsersService usersService;

    private final CredentialService credentialService;


    @Autowired
    public UsersController(final UsersService usersService, final CredentialService credentialService) {
        this.usersService = usersService;
        this.credentialService = credentialService;
    }


    /**
     * Erstellt einen neuen User.
     * @param usersCmd
     * @return ResponseEntity mit dem erstellten Nutzer
     */
    @PostMapping("/users")
    public ResponseEntity<Users> createUser(@RequestBody final UsersCmd usersCmd) {
        final String mail = usersCmd.getEmail();
        boolean isAdmin = false;
        boolean isIssuer = false;
        boolean isEditor = false;

        if (Objects.equals(usersCmd.getIsAdmin(), "true")) {
            isAdmin = true;
        }
        if (Objects.equals(usersCmd.getIsIssuer(), "true")) {
            isIssuer = true;
        }
        if (Objects.equals(usersCmd.getIsEditor(), "true")) {
            isEditor = true;
        }

        final Users user = new Users(usersCmd.getUsername(),
                usersCmd.getFirstname(),
                usersCmd.getLastname(),
                usersCmd.getBirthday(),
                usersCmd.getPassword(),
                usersCmd.getEmail(),
                usersCmd.getPhoneNumber(),
                isAdmin,
                isIssuer,
                isEditor);

        if (isAdmin) {
            user.addRole("ADMIN");
        }
        if (isIssuer) {
            user.addRole("ISSUER");
        }
        if (isEditor) {
            user.addRole("EDITOR");
        }

        if (usersService.isDuplicate(mail)) {
            throw new UserAlreadyExistsException(mail);
        } else {

            final Users newUser = usersService.createUser(user);
            final URI uri = URI.create(
                    ServletUriComponentsBuilder
                            .fromCurrentContextPath()
                            .path("/users/" + newUser.getUsername())
                            .toUriString());
            return ResponseEntity.created(uri).body(newUser);
        }
    }

    /**
     * Gibt den Usernamen des eingeloggten Users zurück
     * @param principal
     * @return Username
     */
    @GetMapping("/getUsername")
    public String getUsername(Principal principal) {
        Users user = (Users) ((UsernamePasswordAuthenticationToken) principal).getPrincipal();
        return user.getUsername();
    }

    /**
     * Gibt den User mit dem angegebenen Usernamen zurück.
     * @param username
     * @return ResponseEntity mit dem gesuchten User
     */
    @GetMapping("/users/{username}")
    public ResponseEntity<Users> showUser(@PathVariable("username") final String username) {
        return ResponseEntity.ok((Users) usersService.loadUserByUsername(username));
    }

    @PutMapping("/users/unlock/{username}")
    @Secured("ADMIN")
    public ResponseEntity<String> unlockAccount(@PathVariable ("username") final String username) {
        try {
            usersService.loadUserByUsername(username);
        }
        catch(UsernameNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
        usersService.unlockAccount(username);
        return ResponseEntity.ok(username+" unlocked successfully");

    }

    /**
     * Gibt eine Liste aller User in der Datenbank zurück.
     * @return Liste aller User
     */
    @GetMapping("/userList")
    public List<Users> getUserList() {
        List<Users> users = usersService.getUserList();
        return users;
    }

    @PostMapping("/updateProfile")
    public void updateProfile(@RequestBody UsersCmd userCmd) throws UsersNotFoundException {
        System.out.println(userCmd.getUsername());
        Optional<Users> user = usersService.getUserByUsername(userCmd.getUsername());
        if (user.isEmpty()) {
            return;
        }
        user.get().setFirstname(userCmd.getFirstname());
        user.get().setLastname(userCmd.getLastname());
        user.get().setEmail(userCmd.getEmail());
        user.get().setResetPasswordToken(String.valueOf(userCmd.getPhoneNumber()));
        user.get().setIssuerBuilding(userCmd.getIssuerBuilding());
        user.get().setIssuerFloor(userCmd.getIssuerFloor());
        user.get().setIssuerRoomNumber(userCmd.getIssuerRoomNumber());
        usersService.updateUser(user.get());
    }


    /**
     * Eine Liste aller Credential Ids, die der eingeloggte User(Issuer) ausstellen darf.
     * @param principal
     * @return Liste von Credential Ids
     */
    @GetMapping("/users/getCredentialIds")
    @Secured({"ISSUER","ADMIN"})
    public List<Long> getCredentialIds(Principal principal) {
        Users user = (Users) ((UsernamePasswordAuthenticationToken) principal).getPrincipal();
        List<Long> credentialIds = new ArrayList<>();
        for (Credential credential : user.getIssuerCredentials()) {
            if (!credentialIds.contains(credential.getId())) {
                credentialIds.add(credential.getId());
            }
        }
        return credentialIds;
    }

    /**
     * Eine Liste aller Credential, die der eingeloggte User(Issuer) ausstellen darf.
     * @param principal
     * @return Liste von Credentials
     */
    @GetMapping("/users/getCredentials")
    @Secured("ISSUER")
    public List<Credential> getCredentials(Principal principal) {
        Users user = (Users) ((UsernamePasswordAuthenticationToken) principal).getPrincipal();
        return new ArrayList<>(user.getIssuerCredentials());
    }
}
