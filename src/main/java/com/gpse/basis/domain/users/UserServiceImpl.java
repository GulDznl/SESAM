package com.gpse.basis.domain.users;

import com.gpse.basis.domain.credentials.Credential;
import com.gpse.basis.web.BadRequestException;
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
    @Override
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
                           final Long phoneNumber,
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
            user.setRoleAdmin("Ja");
        } else {
            user.setRoleAdmin("Nein");
        }

        if (isIssuer) {
            roles.add("ISSUER");
            user.setRoleIssuer("Ja");
        } else {
            user.setRoleIssuer("Nein");
        }

        if (isEditor) {
            roles.add("EDITOR");
            user.setRoleEditor("Ja");
        } else {
            user.setRoleEditor("Nein");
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
        if(user.getRoleAdmin().equals("Angefragt")
                || user.getRoleAdmin().equals("Ja")) {
            user.setAdmin(true);
            user.setRoleAdmin("Ja");
            roles.add("ADMIN");
        } else if (user.getRoleAdmin().equals("false")){
            user.setAdmin(false);
            user.setRoleAdmin("Nein");
        }
        if(user.getRoleIssuer().equals("Angefragt")
                || user.getRoleIssuer().equals("Ja")) {
            user.setIssuer(true);
            user.setRoleIssuer("Ja");
            roles.add("ISSUER");
        } else if (user.getRoleIssuer().equals("false")){
            user.setIssuer(false);
            user.setRoleIssuer("Nein");
        }
        if(user.getRoleEditor().equals("Angefragt")
                || user.getRoleEditor().equals("Ja")) {
            user.setEditor(true);
            user.setRoleEditor("Ja");
            roles.add("EDITOR");
        } else if (user.getRoleEditor().equals("false")) {
            user.setEditor(false);
            user.setRoleEditor("Nein");
        }
        user.setRoles(roles);
        usersRepository.save(user);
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
    public void updateUserProfile(Users newUser) {
        usersRepository.save(newUser);
    }

    @Override
    public Optional<Users> getUserByUsername(String username) throws UsersNotFoundException {
        Optional<Users> users = usersRepository.findById(username);
        if (users.isPresent()) {
            return users;
        } else {
            throw new UsersNotFoundException("Es konnte der Benutzer nicht gefunden werden: " + username);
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

    /**
     * Entfernt angefragte Rollen für einen User
     *  @param username : username des Users
     */
    @Override
    public void rejectUserRoles(String username) {
        Users user = usersRepository.findById(username)
                .orElseThrow(BadRequestException::new);
        user.removeAllRoleRequests();
        usersRepository.save(user);
    }

    @Override
    public Users addToDo(final Users user, final String toDo) {
        user.addToDo(toDo);
        return usersRepository.save(user);
    }

    @Override
    public Users removeToDo(final Users user, final int index) {
        user.removeToDo(index);
        return usersRepository.save(user);
    }

    @Override
    public Users editToDo(final Users user, final int index,
                          final String editedToDo) {
        user.editToDo(index, editedToDo);
        return usersRepository.save(user);
    }

    @Override
    public void removeRequestedCredential(String username, Long credentialId) {
        Users user = usersRepository.findById(username)
                .orElseThrow(BadRequestException::new);
        user.getRequestedCredentials().removeIf(cred -> cred.getId() == credentialId);
        usersRepository.save(user);
    }

}
