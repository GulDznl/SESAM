package com.gpse.basis.domain.Users;

import org.springframework.beans.factory.annotation.Autowired;

public interface UsersService {
    public void updateResetPasswordToken(String token, String email) throws UsersNotFoundException;
    public Users getByResetPasswordToken(String token);
    public void updatePassword(Users user, String newPassword);
}
