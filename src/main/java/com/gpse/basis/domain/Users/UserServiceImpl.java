package com.gpse.basis.domain.Users;

import com.gpse.basis.domain.Credentials.Credential;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Implementiert die Methoden von UsersService.
 */
@Service
public class UserServiceImpl implements UsersService {

    private final UsersRepository usersRepository;

    @Autowired
    public UserServiceImpl(final UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        //System.out.println(username);
        return usersRepository.findById(username)
                .orElseThrow(() -> new UsernameNotFoundException("ExampleUser name " + username + " not found."));
    }


    @Override
    public Users createUser(final Users user) {
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        final String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        return usersRepository.save(user);
    }


    @Override
    public Users createUser(final String username, final String firstname,
                            final String lastname, final int birthday,
                            final String password, final String email,
                            final Long phoneNumber, final boolean isAdmin,
                            final boolean isIssuer, final boolean isEditor,
                            final String... roles) {
        final Users user = new Users(username, firstname, lastname, birthday,
                password, email, phoneNumber, isAdmin, isIssuer, isEditor);
        return getUsers(user, roles);

    }


    @Override
    public Users createUserWithLocation(final String username, final String firstname,
                            final String lastname, final int birthday,
                            final String password, final String email,
                            final Long phoneNumber, final boolean isAdmin,
                            final boolean isIssuer, final boolean isEditor,
                            final String issuerBuilding, final String issuerFloor,
                                        final String issuerRoomNumber, String... roles) {
        final Users user = new Users(username, firstname, lastname, birthday,
                password, email, phoneNumber, isAdmin, isIssuer, isEditor,
                issuerBuilding, issuerFloor, issuerRoomNumber);
        return getUsers(user, roles);

    }

    private Users getUsers(Users user, String[] roles) {
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        final String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        for (final String role: roles) {
            user.addRole(role);
        }
        final Users saved = usersRepository.save(user);
        return saved;

    }

    @Override
    public void updateResetPasswordToken(String token, String email) throws UsersNotFoundException {
        Users users = usersRepository.findByEmail(email);
        if (users != null) {
            users.setResetPasswordToken(token);
            usersRepository.save(users);
        } else {
            throw new UsersNotFoundException("Could not find any customer with the email " + email);
        }
    }

    @Override
    public void updateUser(Users newUser) {
        usersRepository.save(newUser);
    }

    @Override
    public Optional<Users> getUserByUsername(String username) throws UsersNotFoundException {
        Optional<Users> users = usersRepository.findById(username);
        if (users.isPresent()) {
            return users;
        } else {
            throw new UsersNotFoundException("Es konnte der Benutzer nich gefunden werden: " + username);
        }
    }

    @Override
    public Users getByResetPasswordToken(String token) {
        return usersRepository.findByResetPasswordToken(token);
    }

    @Override
    public void updatePassword(Users users, String newPassword) {
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        String encodedPassword = passwordEncoder.encode(newPassword);
        users.setPassword(encodedPassword);
        users.setResetPasswordToken(null);
        usersRepository.save(users);
    }

    @Override
    public boolean isDuplicate(final String username) {
        return usersRepository.findByMail(username).isPresent();
    }

    @Override
    public Users addCredential(final Users user, final Credential credential) {
        user.addCredential(credential);
        return usersRepository.save(user);
    }

    @Override
    public Users addCredentialList(final Users user, final List<Credential> credentials) {
        for (Credential credential: credentials) {
            user.addCredential(credential);
        }
        return usersRepository.save(user);
    }

    @Override
    public Users removeCredential(final Users user, final Credential credential) {
        user.removeCredential(credential);
        return usersRepository.save(user);
    }

    @Override
    public List<Users> getUserList() {
        final List<Users> userList = new ArrayList<>();

        usersRepository.findAll().forEach(userList::add);

        return userList;
    }



    @Override
    public void unlockAccount(String username) {
        System.out.println("Unlocking "+username); //TODO
    }
}
