package com.gpse.basis.domain.Users;

import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.web.BadRequestException;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;
import java.util.Optional;

import java.util.List;

/**
 * Interface-Klasse für UsersService.
 */
public interface UsersService extends UserDetailsService {

    Users createUser(Users user);

    Users createUser(String username, String firstname,
                     String lastname, int birthday,
                     String password, String email,
                     Long phoneNumber, boolean isAdmin,
                     boolean isIssuer, boolean isEditor,
                     String... roles);

    /**
     * Method um alle User anzuzeigen.
     * @return : Liste von allen Usern
     */
    Users createUserWithLocation(String username, String firstname,
                     String lastname, int birthday,
                     String password, String email,
                     Long phoneNumber, boolean isAdmin,
                     boolean isIssuer, boolean isEditor,
                      String issuerBuilding, String issuerFloor, String issuerRoomNumber,String... roles);


    public void updateResetPasswordToken(String token, String email) throws UsersNotFoundException;

    void updateUserProfile(Users newUser);

    Optional<Users> getUserByUsername(String username) throws UsersNotFoundException;

    public Users getByResetPasswordToken(String token);
    public void updatePassword(Users user, String newPassword);

    boolean isDuplicate(String username);

    Users addCredential(Users user, Credential credential);

    Users addCredentialList(Users user, List<Credential> credential);

    Users removeCredential (Users user, Credential credential);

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

    void updateUser(String username,
                    String firstname,
                    String lastname,
                    int birthday,
                    String password,
                    String email,
                    Long phoneNumber,
                    boolean isAdmin,
                    boolean isIssuer,
                    boolean isEditor,
                    String roleAdmin,
                    String roleIssuer,
                    String roleEditor) throws BadRequestException;

    /**
     * Method um de ausgewählten User freizuschalten.
     * @param username : username des Users
     */
    void activateUser(String username);

}
