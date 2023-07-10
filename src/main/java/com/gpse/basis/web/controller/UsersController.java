package com.gpse.basis.web.controller;

import com.gpse.basis.domain.credentials.Credential;
import com.gpse.basis.domain.credentials.CredentialService;
import com.gpse.basis.domain.users.UserAlreadyExistsException;
import com.gpse.basis.domain.users.Users;
import com.gpse.basis.domain.users.UsersNotFoundException;
import com.gpse.basis.domain.users.UsersService;
import com.gpse.basis.web.cmd.UsersCmd;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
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
 * Controller-Klasse fuer User.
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
        final String trueString = "true";
        final String mail = usersCmd.getEmail();
        boolean isAdmin = false;
        boolean isIssuer = false;
        boolean isEditor = false;
        if (Objects.equals(usersCmd.getIsAdmin(), trueString)) {
            isAdmin = true;
        }
        if (Objects.equals(usersCmd.getIsIssuer(), trueString)) {
            isIssuer = true;
        }
        if (Objects.equals(usersCmd.getIsEditor(), trueString)) {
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
            user.addRole("ADMIN ?");
            user.setRoleAdmin("Angefragt");
        }
        if (isIssuer) {
            user.addRole("ISSUER ?");
            user.setRoleIssuer("Angefragt");

        }
        if (isEditor) {
            user.addRole("EDITOR ?");
            user.setRoleEditor("Angefragt");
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
     * Gibt den Usernamen des eingeloggten Users zurück.
     * @param principal
     * @return Username
     */
    @GetMapping("/getUsername")
    public String getUsername(final Principal principal) {
        final Users user = (Users) ((UsernamePasswordAuthenticationToken) principal).getPrincipal();
        return user.getUsername();
    }

    /*

    /**
     * Gibt den User mit dem angegebenen Usernamen zurück.
     * @param username
     * @return ResponseEntity mit dem gesuchten User
    @GetMapping("/users/{username}")
    public ResponseEntity<Users> showUser(@PathVariable("username") final String username) {
        return ResponseEntity.ok((Users) usersService.loadUserByUsername(username));
    }*/

    @PutMapping("/users/unlock/{username}")
    @Secured("ADMIN")
    public ResponseEntity<String> unlockAccount(@PathVariable ("username") final String username) {
        try {
            usersService.loadUserByUsername(username);
        }
        catch(UsernameNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
        usersService.activateUser(username);
        return ResponseEntity.ok(username+" unlocked successfully");

    }

    /**
     * Gibt eine Liste aller User in der Datenbank zurück.
     * @return Liste aller User
     */
    @GetMapping("/userList")
    public List<Users> getUserList() {
        final List<Users> users = usersService.getUserList();
        return users;
    }

    /**
     * Methode um die Profildaten zu aktualiseren.
     * @param userCmd beinhaltet alle Felder einer User Klasse
     * @throws UsersNotFoundException
     */
    @PostMapping("/updateProfile")
    public void updateProfile(@RequestBody final UsersCmd userCmd) throws UsersNotFoundException {
        final Optional<Users> user = usersService.getUserByUsername(userCmd.getUsername());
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
        usersService.updateUserProfile(user.get());
    }

    /**
     * requestRole wird verwendet um eine neue Rolle anzufragen.
     * @param userCmd
     * @throws UsersNotFoundException
     */
    @PostMapping("/profile/requestRole")
    public void requestRole(@RequestBody final UsersCmd userCmd) throws UsersNotFoundException {
        final String roleRequested = "Angefragt";
        final String rolename = userCmd.getRequestedRole();
        final Optional<Users> user = usersService.getUserByUsername(userCmd.getUsername());
        if (user.isEmpty()) {
            return;
        }
        switch (rolename) {
            case "Admin" -> {
                user.get().setRoleAdmin(roleRequested);
                user.get().setAdmin(true);
            }
            case "Issuer" -> {
                user.get().setRoleIssuer(roleRequested);
                user.get().setIssuer(true);
            }
            case "Editor" -> {
                user.get().setRoleEditor(roleRequested);
                user.get().setEditor(true);
            }
            default -> {
                return;
            }
        }
        usersService.updateUserProfile(user.get());
    }


    /**
     * Aktualisert die Liste der angefragten Credentials
     * @param userCmd
     * @throws UsersNotFoundException
     */
    @PostMapping("/profile/requestCredential")
    public void requestCredential(@RequestBody final UsersCmd userCmd) throws UsersNotFoundException {
        final List <Credential> requestedCredentials = userCmd.getRequestedCredentials();
        final Optional<Users> user = usersService.getUserByUsername(userCmd.getUsername());
        if (user.isEmpty()) {
            return;
        }
        user.get().setRequestedCredentials(requestedCredentials);
        usersService.updateUserProfile(user.get());
    }

    /**
     * Eine Liste aller Credential Ids, die der eingeloggte User(Issuer) ausstellen darf.
     * @param principal
     * @return Liste von Credential Ids
     */
    @GetMapping("/users/getCredentialIds")
    @Secured({"ISSUER", "ADMIN"})
    public List<Long> getCredentialIds(final Principal principal) {
        final Users user = (Users) ((UsernamePasswordAuthenticationToken) principal).getPrincipal();
        final List<Long> credentialIds = new ArrayList<>();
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
    public List<Credential> getCredentials(final Principal principal) {
        final Users user = (Users) ((UsernamePasswordAuthenticationToken) principal).getPrincipal();
        return new ArrayList<>(user.getIssuerCredentials());
    }
    /**
     * Method zum Aufrufen aller Users.
     * @return : alle Users.
     */
    @GetMapping("/users")
    //@Secured("Admin")
    public List<Users> showUsersList() {
        final List<Users> users = usersService.getUserList();
        return users;
    }

    /**
     * Method zum Aufrufen aller Admins.
     * @return : alle Admins.
     */
    @GetMapping("/admins")
    //@Secured("Admin")
    public List<Users> showAdminList() {
        final List<Users> admins = new ArrayList<>();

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
        final List<Users> issuers = new ArrayList<>();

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
        final List<Users> editors = new ArrayList<>();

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
    public ResponseEntity<Users> showUser(@PathVariable("username") final String username) {
        return ResponseEntity.ok((Users) usersService.loadUserByUsername(username));
    }

    /**
     * Method zum Löschen des gewuenschten Users.
     * @param username : Username des Users.
     */
    @DeleteMapping("/users/{username}")
    //@Secured("ADMIN")
    public void deleteUser(@PathVariable final String username) {
        usersService.deleteUserByUsername(username);
    }

    /**
    /**
     * Method zum Editieren des Users.
     * @param username : username des Users
     * @param usersCmd : Daten vom Frontend
     */
    @PutMapping("/users/{username}")
    public void update(@PathVariable("username") final String username, @RequestBody final UsersCmd usersCmd) {

        boolean isAdmin;
        boolean isIssuer;
        boolean isEditor;

        isAdmin = Objects.equals(usersCmd.getRoleAdmin(), "Ja")
                || Objects.equals(usersCmd.getRoleAdmin(), "Angefragt");

        isIssuer = Objects.equals(usersCmd.getRoleIssuer(), "Ja")
                || Objects.equals(usersCmd.getRoleIssuer(), "Angefragt");

        isEditor = Objects.equals(usersCmd.getRoleEditor(), "Ja")
                || Objects.equals(usersCmd.getRoleEditor(), "Angefragt");

        usersService.updateUser(username, usersCmd.getFirstname(), usersCmd.getLastname(),
                usersCmd.getBirthday(), usersCmd.getPassword(), usersCmd.getEmail(),
                usersCmd.getPhoneNumber(), isAdmin, isIssuer, isEditor,
                usersCmd.getRoleAdmin(), usersCmd.getRoleIssuer(), usersCmd.getRoleEditor());
        /*System.out.println("usersService isAdmin: " + usersCmd.getRoleAdmin());
        System.out.println("usersService isIssuer: " + usersCmd.getRoleIssuer());
        System.out.println("usersService isEditor: " + usersCmd.getRoleIssuer());*/
    }


    /**
     * Method zum Freischalten des Users.
     * @param username : username des Users
     */
    @PutMapping("/users/{username}/activate")
    public void activate(@PathVariable final String username) {
        usersService.activateUser(username);
    }

    @PutMapping("/users/{username}/addToDo")
    public void addToDo(@PathVariable("username") final String username,
                        @RequestParam(name = "toDo") final String toDo) {
        final Users user = (Users) usersService.loadUserByUsername(username);
        usersService.addToDo(user, toDo);
    }

    @DeleteMapping("/users/{username}/removeToDo")
    public void removeToDo(@PathVariable("username") final String username,
                           @RequestParam(name = "index")final int index) {
        final Users user = (Users) usersService.loadUserByUsername(username);
        usersService.removeToDo(user, index);
    }

    @PutMapping("/users/{username}/editToDo")
    public void editToDo(@PathVariable("username") final String username,
                         @RequestParam(name = "index")final int index,
                         @RequestParam(name = "editedToDo") final String editedToDo) {
        final Users user = (Users) usersService.loadUserByUsername(username);
        usersService.editToDo(user, index, editedToDo);
    }

    /**
     * Method zum Hinzufügen von Credential-Berechtigungen zu einem User.
     * @param username : username des Users
     */
    @PutMapping("/users/{username}/addCredential/{credentialId}")
    public void addCredential(@PathVariable final String username, @PathVariable final Long credentialId) {
        try {
            final Optional<Credential> credential = credentialService.getCredentialById(credentialId);
            final Optional<Users> user = usersService.getUserByUsername(username);
            usersService.addCredential(user.get(),credential.get());
            credentialService.addIssuer(credential.get(),user.get());
        } catch (Exception e) {
            System.err.println("Error");
        }
    }

    /**
     * Methode zum Ablehnen des Users.
     * @param username : username des Users
     */
    @PutMapping("/users/reject/{username}")
    @Secured("ADMIN")
    public void reject(@PathVariable final String username) {
        usersService.rejectUserRoles(username);
    }

    /**
     * Method zum Ablehnen des Users.
     * @param username : username des Users
     */
    @PutMapping("/users/{username}/rejectIssuerRequest/{credentialId}")
    @Secured("ADMIN")
    public void rejectIssuerRequest(@PathVariable String username, @PathVariable String credentialId) {
        System.out.println("Rejected request by "+username+" to issue credential with id "+credentialId);
        usersService.removeRequestedCredential(username,Long.parseLong(credentialId));

    }
    @PutMapping("/users/{username}/acceptIssuerRequest/{credentialId}")
    @Secured("ADMIN")
    public void acceptIssuerRequest(@PathVariable String username, @PathVariable String credentialId) {
        System.out.println("Accepted request by "+username+" to issue credential with id "+credentialId);
        usersService.removeRequestedCredential(username,Long.parseLong(credentialId));
        try {
            usersService.addCredential(usersService.getUserByUsername(username).get(), credentialService.getCredentialById(Long.parseLong(credentialId)).get());
        }
        catch (Exception e)
        {
            System.err.println("error");
        }
    }
}
