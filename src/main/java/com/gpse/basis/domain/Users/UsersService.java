package com.gpse.basis.domain.Users;

import org.springframework.security.core.userdetails.UserDetailsService;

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
                     final String issuerBuilding, final String issuerFloor, final String issuerRoomNumber,String... roles);


    public void updateResetPasswordToken(String token, String email) throws UsersNotFoundException;
    public Users getByResetPasswordToken(String token);
    public void updatePassword(Users user, String newPassword);

    boolean isDuplicate(String username);
}
