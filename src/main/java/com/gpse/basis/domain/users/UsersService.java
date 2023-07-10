package com.gpse.basis.domain.users;

import com.gpse.basis.domain.credentials.Credential;
import com.gpse.basis.web.BadRequestException;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;
import java.util.Optional;


/**
 * Interface-Klasse für UsersService.
 */
public interface UsersService extends UserDetailsService {

    /**
     * Hinterlegt den angegebenen User in der Datenbank.
     * @param user
     * @return Der erstellte User
     */
    Users createUser(Users user);

    /**
     * Erstellt den User mit Hilfe der angegebenen Attribute.
     * @param username
     * @param firstname
     * @param lastname
     * @param birthday
     * @param password
     * @param email
     * @param phoneNumber
     * @param isAdmin
     * @param isIssuer
     * @param isEditor
     * @param roles
     * @return Der erstellte User
     */
    Users createUser(String username, String firstname,
                     String lastname, int birthday,
                     String password, String email,
                     Long phoneNumber, boolean isAdmin,
                     boolean isIssuer, boolean isEditor,
                     String... roles);

    /**
     * Erstellt den User mit Hilfe der angegebenen Attribute (Mit Adresse falls Issuer).
     * @param username
     * @param firstname
     * @param lastname
     * @param birthday
     * @param password
     * @param email
     * @param phoneNumber
     * @param isAdmin
     * @param isIssuer
     * @param isEditor
     * @param issuerBuilding
     * @param issuerFloor
     * @param issuerRoomNumber
     * @param roles
     * @return Der erstellte User
     */
    Users createUserWithLocation(String username, String firstname,
                     String lastname, int birthday,
                     String password, String email,
                     Long phoneNumber, boolean isAdmin,
                     boolean isIssuer, boolean isEditor,
                      String issuerBuilding, String issuerFloor, String issuerRoomNumber, String... roles);


    /**
     * Aktualisiert den angegebenen PasswordToken des Benutzers mit der angegebenen Email.
     * @param token
     * @param email
     * @throws UsersNotFoundException
     */
    public void updateResetPasswordToken(String token, String email) throws UsersNotFoundException;

    void updateUserProfile(Users newUser);

    Optional<Users> getUserByUsername(String username) throws UsersNotFoundException;

    /**
     * Gibt den User mit dem angegebenen PasswordToken zurück.
     * @param token
     * @return Der gesuchte User
     */
    public Users getByResetPasswordToken(String token);

    /**
     * Aktualisiert das Passwort des angegebenen Nutzers.
     * @param user
     * @param newPassword
     */
    public void updatePassword(Users user, String newPassword);


    /**
     * Überprüft, ob der User schon in der Datenbank existiert.
     * @param username
     * @return True, falls er existiert. False, wenn nicht
     */
    boolean isDuplicate(String username);

    /**
     * Fügt einem User(Issuer) ein Credential hinzu, die er ausstellen darf.
     * @param user
     * @param credential
     * @return Der bearbeitete Nutzer
     */
    Users addCredential(Users user, Credential credential);

    /**
     * Fügt einem User(Issuer) mehrere Credentials hinzu, die er ausstellen darf.
     * @param user
     * @param credential
     * @return Der bearbeitete Nutzer
     */
    Users addCredentialList(Users user, List<Credential> credential);

    /**
     * Entfernt das angegebene Credential von dem User(Issuer).
     * @param user
     * @param credential
     * @return Der bearbeitete Nutzer
     */
    Users removeCredential(Users user, Credential credential);

    /**
     * Gibt eine Liste aller Nutzer in der Datenbank zurück.
     * @return Liste aller User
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

    Users addToDo(Users user, String toDo);

    Users removeToDo(Users user, int toDo);
    /**
     * Entfernt angefragte Rollen für einen User
     *  @param username : username des Users
     */
    void rejectUserRoles(String username);

    Users editToDo(Users user, int index,
                   String editedToDo);

    /**
     * Entfernt das angefragte Credential
     */
    void removeRequestedCredential(String username, Long credentialId);

}
