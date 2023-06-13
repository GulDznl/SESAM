package com.gpse.basis.domain.Users;

import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;

/**
 * Interface-Klasse für UsersService.
 */
public interface UsersService extends UserDetailsService {

    Users createUser(Users user);

    Users createUser(String username, String firstname,
                     String lastname, int birthday,
                     String password, String email,
                     int phoneNumber, boolean isAdmin,
                     boolean isIssuer, boolean isEditor,
                     String... roles);

    List<Users> getUserList();

    void deleteUserByUsername(String username);

    void updateUser(String username, String firstname,
                     String lastname, int birthday,
                     String password, String email,
                     int phoneNumber, boolean isAdmin,
                     boolean isIssuer, boolean isEditor,
                    String roleAdmin, String roleIssuer, String roleEditor);

}
