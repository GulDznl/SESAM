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
    public void updateResetPasswordToken(String token, String email) throws UsersNotFoundException;
    public Users getByResetPasswordToken(String token);
    public void updatePassword(Users user, String newPassword);

    public void unlockAccount(String username);
    boolean isDuplicate(String username);
}
