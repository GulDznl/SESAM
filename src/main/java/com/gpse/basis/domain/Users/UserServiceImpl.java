package com.gpse.basis.domain.Users;

import com.gpse.basis.web.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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

    /**
     * Method für die Aktualisierung des Users.
     * @param username : username des Users.
     * @param firstname : firstname des Users.
     * @param lastname : lastname des Users.
     * @param birthday : birthday des Users.
     * @param password : password des Users.
     * @param email : email des Users.
     * @param phoneNumber : phoneNumber des Users.
     * @param isAdmin : isAdmin des Users.
     * @param isIssuer : isIssuer des Users.
     * @param isEditor : isEditor des Users.
     * @throws BadRequestException : Fehlermeldung, falls der User nicht existiert.
     */
    @Override
    public void updateUser(final String username,
                            final String firstname,
                            final String lastname,
                            final int birthday,
                            final String password,
                            final String email,
                            final int phoneNumber,
                            final boolean isAdmin,
                            final boolean isIssuer,
                            final boolean isEditor,
                            final String roleAdmin,
                            final String roleIssuer,
                            final String roleEditor) throws BadRequestException {

        Users user = usersRepository.findById(username)
                .orElseThrow(BadRequestException::new);

        user.setFirstname(firstname);
        user.setLastname(lastname);
        user.setBirthday(birthday);
        user.setPassword(password);
        user.setEmail(email);
        user.setPhoneNumber(phoneNumber);
        user.setAdmin(isAdmin);
        user.setIssuer(isIssuer);
        user.setEditor(isEditor);
        user.setRoleAdmin(roleAdmin);
        user.setRoleIssuer(roleIssuer);
        user.setRoleEditor(roleEditor);

        List<String> roles = new ArrayList<>();

        if (isAdmin) {
            roles.add("ADMIN");
        }

        if (isIssuer) {
            roles.add("ISSUER");
        }

        if (isEditor) {
            roles.add("EDITOR");
        }

        user.setRoles(roles);

        usersRepository.save(user);

    }

    /**
     * Method zum Freischalten des Users.
     * @param username : username des Users
     */
    @Override
    public void activateUser(final String username) {

        Users user = usersRepository.findById(username)
                .orElseThrow(BadRequestException::new);

        List<String> roles = new ArrayList<>();

        if(user.getRoleAdmin().equals("true ?")) {
            user.setAdmin(true);
            user.setRoleAdmin("true");
            roles.add("ADMIN");
        } else if (user.getRoleAdmin().equals("false ?")){
            user.setAdmin(false);
            user.setRoleAdmin("false");
        }

        if(user.getRoleIssuer().equals("true ?")) {
            user.setIssuer(true);
            user.setRoleIssuer("true");
            roles.add("ISSUER");
        } else if (user.getRoleIssuer().equals("false ?")){
            user.setIssuer(false);
            user.setRoleIssuer("false");
        }

        if(user.getRoleEditor().equals("true ?")) {
            user.setEditor(true);
            user.setRoleEditor("true");
            roles.add("EDITOR");
        } else if (user.getRoleEditor().equals("false ?")) {
            user.setEditor(false);
            user.setRoleEditor("false");
        }

        user.setRoles(roles);

        usersRepository.save(user);

    }

}
