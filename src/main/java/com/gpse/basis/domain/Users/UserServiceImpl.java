package com.gpse.basis.domain.Users;

import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserServiceImpl implements UsersService {
    @Autowired
    private UsersRepository usersRepo;

    @Override
    public void updateResetPasswordToken(String token, String email) throws UsersNotFoundException {
        Users users = usersRepo.findByEmail(email);
        if (users != null) {
            users.setResetPasswordToken(token);
            usersRepo.save(users);
        } else {
            throw new UsersNotFoundException("Could not find any customer with the email " + email);
        }
    }
    @Override
    public Users getByResetPasswordToken(String token) {
        return usersRepo.findByResetPasswordToken(token);
    }
    /*@Override
        public void updatePassword(Users users, String newPassword) {
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        String encodedPassword = passwordEncoder.encode(newPassword);
        users.setPassword(encodedPassword);
        users.setResetPasswordToken(null);
        usersRepo.save(users);
    }*/
    public void updatePassword(Users users, String newPassword) {}
}
