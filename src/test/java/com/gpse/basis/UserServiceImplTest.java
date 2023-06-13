package com.gpse.basis;

import com.gpse.basis.domain.Users.UserServiceImpl;
import com.gpse.basis.domain.Users.Users;
import com.gpse.basis.domain.Users.UsersRepository;
import com.gpse.basis.domain.Users.UsersService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class UserServiceImplTest {

    @Mock
    private UsersRepository usersRepository;

    @InjectMocks
    private UserServiceImpl usersService;

    public UserServiceImplTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testUpdateUser() {
        // Mock-Daten
        String username = "gduezenli";
        String firstname = "Gul";
        String lastname = "Duzenli";
        int birthday = 121314;
        String password = "password";
        String email = "gduezenli@hotmail.com";
        int phoneNumber = 121314;
        boolean isAdmin = true;
        boolean isIssuer = false;
        boolean isEditor = false;
        String roleAdmin = "true";
        String roleIssuer = "false";
        String roleEditor = "false";

        // Mock des vorhandenen Benutzers
        Users existingUser = new Users(username, "Old Firstname", "Old Lastname", 123456,
                "oldpassword", "oldemail@example.com", 987654,
                true, true, true);
        when(usersRepository.findById(username)).thenReturn(java.util.Optional.of(existingUser));

        // Aufruf der updateUser-Methode
        usersService.updateUser(username, firstname, lastname, birthday, password, email, phoneNumber,
                isAdmin, isIssuer, isEditor, roleAdmin, roleIssuer, roleEditor);

        // Überprüfung der Methodenaufrufe und Änderungen am Benutzerobjekt
        verify(usersRepository, times(1)).findById(username);
        verify(usersRepository, times(1)).save(existingUser);

        // Überprüfung der Aktualisierungen am Benutzerobjekt
        assertEquals(username, existingUser.getUsername());
        assertEquals(firstname, existingUser.getFirstname());
        assertEquals(lastname, existingUser.getLastname());
        assertEquals(birthday, existingUser.getBirthday());
        assertEquals(password, existingUser.getPassword());
        assertEquals(email, existingUser.getEmail());
        assertEquals(phoneNumber, existingUser.getPhoneNumber());
        assertEquals(isAdmin, existingUser.isAdmin());
        assertEquals(isIssuer, existingUser.isIssuer());
        assertEquals(isEditor, existingUser.isEditor());
        assertEquals(roleAdmin, existingUser.getRoleAdmin());
        assertEquals(roleIssuer, existingUser.getRoleIssuer());
        assertEquals(roleEditor, existingUser.getRoleEditor());

    }
}
