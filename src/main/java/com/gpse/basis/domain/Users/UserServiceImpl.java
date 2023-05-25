package com.gpse.basis.domain.Users;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service-Klasse fuer User..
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
        return usersRepository.findById(username)
                .orElseThrow(() -> new UsernameNotFoundException("ExampleUser name " + username + " not found."));
    }


    @Override
    public Users createUser(final Users user) {
        return usersRepository.save(user);
    }


    @Override
    public Users createUser(final String username, final String firstname,
                            final String lastname, final int birthday,
                            final String password, final String email,
                            final int phoneNumber, final boolean isAdmin,
                            final boolean isIssuer, final boolean isEditor,
                            final String... roles) {

        final Users user = new Users(username, firstname, lastname, birthday,
                password, email, phoneNumber, isAdmin, isIssuer, isEditor);
                for (final String role: roles) {
            user.addRole(role);
        }
        final Users saved = usersRepository.save(user);
        return saved;
    }

    /**
     * Method für die Liste aller Users.
     * @return : Liste aller Users
     */
    @Override
    public List<Users> getUserList() {
        return usersRepository.findAll();
    }

    /**
     * Method zum Löschen des Users.
     * @param username : User ID.
     */
    public void deleteUserByUsername(String username) {
        usersRepository.deleteById(username);
    }

}
