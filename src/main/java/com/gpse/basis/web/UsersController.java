package com.gpse.basis.web;

import com.gpse.basis.domain.Users.Users;
import com.gpse.basis.domain.Users.UsersService;
import com.gpse.basis.web.cmd.UsersCmd;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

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

        if(usersCmd.isAdmin()){
            user.addRole("ADMIN");
        }
        if(usersCmd.isIssuer()){
            user.addRole("ISSUER");
        }
        if(usersCmd.isEditor()){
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

}
