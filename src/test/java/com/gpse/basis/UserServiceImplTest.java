package com.gpse.basis;

import com.gpse.basis.domain.Users.UserServiceImpl;
import com.gpse.basis.domain.Users.Users;
import com.gpse.basis.domain.Users.UsersRepository;
import com.gpse.basis.domain.Users.UsersService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UserServiceImplTest {

    @Mock
    private UsersRepository usersRepository;

    @InjectMocks
    private UserServiceImpl usersService;

    public UserServiceImplTest() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * Szenario: Admin wählt einen Benutzer und ändert seine Informationen im Frontend.
     * Neue Informationen des Benutzers werden in das Backend geschickt. User wird anhand
     * seines Benutzernames in der Datenbank gefunden und seine neuen Informationen gespeichert.
     */
    @Test
    public void testUpdateUser() {
        // Mock-Daten
        String username = "gduezenli";
        String firstname = "Gul";
        String lastname = "Duzenli";
        int birthday = 121314;
        String password = "password";
        String email = "gduezenli@hotmail.com";
        Long phoneNumber = 121314L;
        boolean isAdmin = true;
        boolean isIssuer = false;
        boolean isEditor = false;
        String roleAdmin = "true";
        String roleIssuer = "false";
        String roleEditor = "false";

        // Mock des vorhandenen Benutzers
        Users existingUser = new Users(username, "Old Firstname", "Old Lastname", 123456,
                "oldpassword", "oldemail@example.com", 987654L,
                true, true, true);
        when(usersRepository.findById(username)).thenReturn(java.util.Optional.of(existingUser));

        // Aufruf der updateUser-Methode
        usersService.updateUser(username, firstname, lastname, birthday, password, email, (long) phoneNumber,
                isAdmin, isIssuer, isEditor, roleAdmin, roleIssuer, roleEditor);

        // Überprüfung der Methodenaufrufe und Änderungen
        verify(usersRepository, times(1)).findById(username);
        verify(usersRepository, times(1)).save(existingUser);

        // Überprüfung der Aktualisierungen des Users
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

    /**
     * Szenario: Admin wählt einen Benutzer und schaltet es durch die Funktion activateUser.
     * Der Benutzer wird anhand seines Benutzernamens in der Datenbank gefunden und seine isAdmin-Eigenschaft
     * wird aktualisiert.
     */
    @Test
    public void testActivateUser() {
        // Mock-Daten
        String username = "gduezenli";

        // Mock des vorhandenen Benutzers
        Users existingUser = new Users(username, "Firstname", "Lastname", 123456,
                "password", "email@example.com", 987654L,
                true, false, true);
        when(usersRepository.findById(username)).thenReturn(java.util.Optional.of(existingUser));

        // Überprüfung der ersten Werte
        assertEquals("true ?", existingUser.getRoleAdmin());
        assertEquals("false ?", existingUser.getRoleIssuer());
        assertEquals("true ?", existingUser.getRoleEditor());

        // Aufruf der activateUser-Methode
        usersService.activateUser(username);

        // Überprüfung der Methodenaufrufe und Änderungen am Benutzerobjekt
        verify(usersRepository, times(1)).findById(username);
        verify(usersRepository, times(1)).save(existingUser);

        // Überprüfung der Aktualisierung des Users
        assertEquals("true", existingUser.getRoleAdmin());
        assertEquals("false", existingUser.getRoleIssuer());
        assertEquals("true", existingUser.getRoleEditor());

    }
}
