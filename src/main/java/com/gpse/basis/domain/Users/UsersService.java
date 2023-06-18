package com.gpse.basis.domain.Users;

import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.domain.Door.Door;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;

public interface UsersService extends UserDetailsService {

    Users createUser(Users user);

    Users createUser(String username, String firstname,
                     String lastname, int birthday,
                     String password, String email,
                     int phoneNumber, boolean isAdmin,
                     boolean isIssuer, boolean isEditor,
                     String... roles);

    Users createUserWithLocation(String username, String firstname,
                     String lastname, int birthday,
                     String password, String email,
                     int phoneNumber, boolean isAdmin,
                     boolean isIssuer, boolean isEditor,
                      String issuerBuilding, String issuerFloor, String issuerRoomNumber,String... roles);


    public void updateResetPasswordToken(String token, String email) throws UsersNotFoundException;
    public Users getByResetPasswordToken(String token);
    public void updatePassword(Users user, String newPassword);

    public void unlockAccount(String username);
    boolean isDuplicate(String username);

    Users addCredential(Users user, Credential credential);

    Users addCredentialList(Users user, List<Credential> credential);

    Users removeCredential (Users user, Credential credential);

    List<Users> getUserList();
}
