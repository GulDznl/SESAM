package com.gpse.basis.web;

import com.gpse.basis.domain.Users.UserAlreadyExistsException;
import com.gpse.basis.domain.Users.Users;
import com.gpse.basis.domain.Users.UsersService;
import com.gpse.basis.web.cmd.UsersCmd;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.security.Principal;
import java.util.List;
import java.util.Objects;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class UsersController {

    private final UsersService usersService;


    @Autowired
    public UsersController(final UsersService usersService) {
        this.usersService = usersService;
    }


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

        if(isAdmin){
            user.addRole("ADMIN");
        }
        if(isIssuer){
            user.addRole("ISSUER");
        }
        if(isEditor){
            user.addRole("EDITOR");
        }

        if(usersService.isDuplicate(mail)){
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

    @GetMapping("/getUsername")
    public String getUsername(Principal principal){
        Users user = (Users) ((UsernamePasswordAuthenticationToken) principal).getPrincipal();
        return user.getUsername();
    }
    @GetMapping("/users/{username}")
    public ResponseEntity<Users> showUser(@PathVariable("username") final String username){
        return ResponseEntity.ok((Users) usersService.loadUserByUsername(username));
    }

    @PutMapping("/users/{username}/addToDo")
    public void addToDo(@PathVariable("username") final String username,
                        @RequestParam(name = "toDo") String toDo){
        final Users user = (Users) usersService.loadUserByUsername(username);
        usersService.addToDo(user, toDo);
    }

    @DeleteMapping("/users/{username}/removeToDo")
    public void removeToDo(@PathVariable("username") final String username,
                           @RequestParam(name = "toDo") String toDo){
        final Users user = (Users) usersService.loadUserByUsername(username);
        usersService.removeToDo(user, toDo);
    }
}
