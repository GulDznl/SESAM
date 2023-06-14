package com.gpse.basis.web;

import com.gpse.basis.domain.Users.Users;
import com.gpse.basis.domain.Users.UsersService;
import com.gpse.basis.web.cmd.UsersCmd;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller-Klasse fuer User.
 */
@RestController
@CrossOrigin
@RequestMapping("/api")
public class UsersController {

    private final UsersService usersService;

    @Autowired
    public UsersController(final UsersService usersService) {
        this.usersService = usersService;
    }

    /**
     * Methode zum Erstellen des neuen Users.
     * @param usersCmd : UserDetails vom Frontend.
     * @return : neuer User.
     */
    @PostMapping("/users")
    public ResponseEntity<Users> createUser(@RequestBody final UsersCmd usersCmd) {

        final Users user = new Users(usersCmd.getUsername(),
                usersCmd.getFirstname(),
                usersCmd.getLastname(),
                usersCmd.getBirthday(),
                usersCmd.getPassword(),
                usersCmd.getEmail(),
                usersCmd.getPhoneNumber(),
                usersCmd.isAdmin(),
                usersCmd.isIssuer(),
                usersCmd.isEditor());

        if (usersCmd.isAdmin()) {
            user.addRole("ADMIN");
        }
        if (usersCmd.isIssuer()) {
            user.addRole("ISSUER");
        }
        if (usersCmd.isEditor()) {
            user.addRole("EDITOR");
        }

        final Users newUser = usersService.createUser(user);
        final URI uri = URI.create(
                ServletUriComponentsBuilder
                        .fromCurrentContextPath()
                        .path("/users/" + newUser.getUsername())
                        .toUriString());
        return ResponseEntity.created(uri).body(newUser);
    }

    /**
     * Method zum Aufrufen aller Users.
     * @return : alle Users.
     */
    @GetMapping("/users")
    //@Secured("Admin")
    public List<Users> showUsersList() {
        List<Users> users = usersService.getUserList();
        return users;
    }

    /**
     * Method zum Aufrufen aller Admins.
     * @return : alle Admins.
     */
    @GetMapping("/admins")
    //@Secured("Admin")
    public List<Users> showAdminList() {
        List<Users> admins = new ArrayList<>();

        for (int i = 0; i < usersService.getUserList().size(); i++) {
            if (usersService.getUserList().get(i).isAdmin()) {
                admins.add(usersService.getUserList().get(i));
            }
        }
        return admins;
    }

    /**
     * Method zum Aufrufen aller Issuers.
     * @return : alle Issuers.
     */
    @GetMapping("/issuers")
    //@Secured("Admin")
    public List<Users> showIssuerList() {
        List<Users> issuers = new ArrayList<>();

        for (int i = 0; i < usersService.getUserList().size(); i++) {
            if (usersService.getUserList().get(i).isIssuer()) {
                issuers.add(usersService.getUserList().get(i));
            }
        }
        return issuers;
    }

    /**
     * Method zum Aufrufen aller Editors.
     * @return : alle Editors.
     */
    @GetMapping("/editors")
    //@Secured("Admin")
    public List<Users> showEditorList() {
        List<Users> editors = new ArrayList<>();

        for (int i = 0; i < usersService.getUserList().size(); i++) {
            if (usersService.getUserList().get(i).isEditor()) {
                editors.add(usersService.getUserList().get(i));
            }
        }
        return editors;
    }

    /**
     * Method zum Aufrufen des gewuenschten Users.
     * @param username : Username des Users.
     * @return : der gewuenschte User.
     */
    @GetMapping("/users/{username}")
    //@Secured("Admin")
    public Users showUser(@PathVariable("username") final String username) {
        for (int i = 0; i < usersService.getUserList().size(); i++) {
            if (usersService.getUserList().get(i).getUsername().equals(username)) {
                return usersService.getUserList().get(i);
            }
        }
        return null;
    }

    /**
     * Method zum Löschen des gewuenschten Users.
     * @param username : Username des Users.
     */
    @DeleteMapping("/users/{username}")
    //@Secured("ADMIN")
    public void deleteUser(@PathVariable String username) {
        usersService.deleteUserByUsername(username);
    }

    /**
     * Method zum Editieren des Users.
     * @param username : username des Users
     * @param usersCmd : Daten vom Frontend
     */
    @PutMapping("/users/{username}")
    public void update(@PathVariable("username") String username, @RequestBody UsersCmd usersCmd) {
        usersService.updateUser(username, usersCmd.getFirstname(), usersCmd.getLastname(),
                usersCmd.getBirthday(), usersCmd.getPassword(), usersCmd.getEmail(),
                usersCmd.getPhoneNumber(), usersCmd.isAdmin(), usersCmd.isIssuer(), usersCmd.isEditor(),
                usersCmd.getRoleAdmin(), usersCmd.getRoleIssuer(), usersCmd.getRoleEditor());

        System.out.println("usersService isAdmin: " + usersCmd.getRoleAdmin());
        System.out.println("usersService isIssuer: " + usersCmd.getRoleIssuer());
        System.out.println("usersService isEditor: " + usersCmd.getRoleEditor());
    }

    /**
     * Method zum Freischalten des Users.
     * @param username : username des Users
     */
    @PutMapping("/users/{username}/activate")
    public void activate(@PathVariable String username) {
        usersService.activateUser(username);
    }
}
