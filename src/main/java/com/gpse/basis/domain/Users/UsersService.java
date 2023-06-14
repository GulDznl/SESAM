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

    /**
     * Method um alle User anzuzeigen.
     * @return : Liste von allen Usern
     */
    List<Users> getUserList();

    /**
     * Method um die ausgewählten User aus der Datenbank zu löschen.
     * @param username : Username des Users
     */
    void deleteUserByUsername(String username);

    /**
     * Method um einen User zu editieren.
     * @param username : username des Users
     * @param firstname : firstname des Users
     * @param lastname : lastname des Users
     * @param birthday : birthday des Users
     * @param password : password des Users
     * @param email : email des Users
     * @param phoneNumber : phoneNumber des Users
     * @param isAdmin : isAdmin des Users
     * @param isIssuer : isIssuer des Users
     * @param isEditor : isEditor des Users
     * @param roleAdmin : roleAdmin des Users
     * @param roleIssuer : roleIssuer des Users
     * @param roleEditor : roleEditor des Users
     */
    void updateUser(String username, String firstname,
                     String lastname, int birthday,
                     String password, String email,
                     int phoneNumber, boolean isAdmin,
                     boolean isIssuer, boolean isEditor,
                    String roleAdmin, String roleIssuer, String roleEditor);

    /**
     * Method um de ausgewählten User freizuschalten.
     * @param username : username des Users
     */
    void activateUser(String username);

}
