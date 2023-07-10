package com.gpse.basis.domain.users;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.gpse.basis.domain.credentials.Credential;
import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.*;

/**
 * Entitaet des Users.
 */
@Entity
public class Users implements UserDetails {

    /**
     * Konstante für String Ja.
     */
    static final String YES = "Ja";

    /**
     * Konstante für String Nein.
     */
    static final String NO = "Nein";

    /**
     * Konstante für String Angefragt.
     */
    static final String REQUESTED = "Angefragt";

    private static final long serialVersionUID = 0L;

    @Id
    @Column
    /*
    username des Users.
    @Id: username des User ist eindeutig.
    @Column: bedeutet eine Spalte in der Datenbank.
    */
    private String username;

    @Column
    /* firstname des Users. */
    private String firstname;

    @Column
    /* lastname des Users. */
    private String lastname;

    @Column
    /* birthday des Users. */
    private int birthday;

    @Column
    @JsonIgnore
    /*
    passwort des Users.
    das Passwort darf nicht in einem JSON-Objekt serialisiert werden.
    */
    private String password;

    @JsonIgnore
    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> roles;

    @Column
    /* email des Users. */
    private String email;

    @Column
    /* phoneNumber des Users. */
    private Long phoneNumber;

    @Column
    /* Gibt an, ob User Admin ist. */
    private boolean isAdmin;

    @Column
    /* Gibt an, ob User Issuer ist. */
    private boolean isIssuer;

    @Column
    private String issuerRoomNumber;

    @Column
    private String issuerFloor;

    @Column
    private String issuerBuilding;

    @Column
    @ManyToMany(fetch = FetchType.EAGER)
    private List<Credential> issuerCredentials;


    @Column
    /* Gibt an, ob User Editor ist.*/
    private boolean isEditor;

    @Column
    private String roleAdmin;

    @Column
    private String roleIssuer;

    @Column
    private String roleEditor;

    @Column
    // Token um Passwort über Link zurückzusetzen.
    private String resetPasswordToken;

    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> toDos;


    @Column
    @ManyToMany(fetch = FetchType.EAGER)
    private List<Credential> requestedCredentials;


    protected Users() {

    }


    /**
     * Konstruktor der Klasse.
     * @param username : username des Users.
     * @param firstname : firstname des Users.
     * @param lastname : lastname des Users.
     * @param birthday : birthday des Users.
     * @param password : passwort des Users.
     * @param email : email des Users.
     * @param phoneNumber : phoneNumber des Users.
     * @param isAdmin : ob User Admin ist.
     * @param isIssuer : ob User Issuer ist.
     * @param isEditor : ob User Editor ist.
     */
    public Users(final String username,
                 final String firstname,
                 final String lastname,
                 final int birthday,
                 final String password,
                 final String email,
                 final Long phoneNumber,
                 final boolean isAdmin,
                 final boolean isIssuer,
                 final boolean isEditor) {

        this.username = username;
        this.firstname = firstname;
        this.lastname = lastname;
        this.birthday = birthday;
        this.password = password;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.isAdmin = isAdmin;
        this.isIssuer = isIssuer;
        this.isEditor = isEditor;

        if (isAdmin) {
            this.roleAdmin = YES;
        } else {
            this.roleAdmin = NO;
        }

        if (isIssuer) {
            this.roleIssuer = YES;
            this.issuerCredentials = new ArrayList<>();
        } else {
            this.roleIssuer = NO;
        }

        if (isEditor) {
            this.roleEditor = YES;
        } else {
            this.roleEditor = NO;
        }
        this.toDos = new ArrayList<>();
    }

    /**
     * Konstruktor der Klasse.
     * @param username : username des Users.
     * @param firstname : firstname des Users.
     * @param lastname : lastname des Users.
     * @param birthday : birthday des Users.
     * @param password : passwort des Users.
     * @param email : email des Users.
     * @param phoneNumber : phoneNumber des Users.
     * @param isAdmin : ob User Admin ist.
     * @param isIssuer : ob User Issuer ist.
     * @param isEditor : ob User Editor ist.
     * @param issuerBuilding
     * @param issuerFloor
     * @param issuerRoomNumber
     */
    public Users(final String username,
                 final String firstname,
                 final String lastname,
                 final int birthday,
                 final String password,
                 final String email,
                 final Long phoneNumber,
                 final boolean isAdmin,
                 final boolean isIssuer,
                 final boolean isEditor,
                 final String issuerBuilding,
                 final String issuerFloor,
                 final String issuerRoomNumber) {

        this.username = username;
        this.firstname = firstname;
        this.lastname = lastname;
        this.birthday = birthday;
        this.password = password;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.isAdmin = isAdmin;
        this.isIssuer = isIssuer;
        this.isEditor = isEditor;
        this.issuerBuilding = issuerBuilding;
        this.issuerFloor = issuerFloor;
        this.issuerRoomNumber = issuerRoomNumber;

        if (isAdmin) {
            this.roleAdmin = YES;
        } else {
            this.roleAdmin = NO;
        }

        if (isIssuer) {
            this.roleIssuer = YES;
            this.issuerCredentials = new ArrayList<>();
        } else {
            this.roleIssuer = NO;
        }

        if (isEditor) {
            this.roleEditor = YES;
        } else {
            this.roleEditor = NO;
        }
        this.toDos = new ArrayList<>();
    }

    @Override
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    @JsonIgnore
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return AuthorityUtils.createAuthorityList(roles.toArray(new String[0]));
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public int getBirthday() {
        return birthday;
    }

    public void setBirthday(int birthday) {
        this.birthday = birthday;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(Long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public boolean isAdmin() {
        return isAdmin;
    }

    public void setAdmin(boolean admin) {
        isAdmin = admin;
    }

    public boolean isIssuer() {
        return isIssuer;
    }

    public void setIssuer(boolean issuer) {
        isIssuer = issuer;
    }

    public boolean isEditor() {
        return isEditor;
    }

    public void setEditor(boolean editor) {
        isEditor = editor;
    }

    public String getRoleAdmin() {
        return roleAdmin;
    }

    public void setRoleAdmin(String roleAdmin) {
        this.roleAdmin = roleAdmin;
    }

    public String getRoleIssuer() {
        return roleIssuer;
    }

    public void setRoleIssuer(String roleIssuer) {
        this.roleIssuer = roleIssuer;
    }

    public String getRoleEditor() {
        return roleEditor;
    }

    public void setRoleEditor(String roleEditor) {
        this.roleEditor = roleEditor;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @JsonIgnore
    public void setPassword(String password) {
        this.password = password;
    }

    @JsonIgnore
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @JsonIgnore
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @JsonIgnore
    @Override
    public boolean isEnabled() {
        return true;
    }

    @JsonIgnore
    public void setResetPasswordToken(String token) {
        this.resetPasswordToken = token;
    }

    @JsonIgnore
    public String getResetPasswordToken() {
        return this.resetPasswordToken;
    }

    /**
     * Method, um dem User eine Rolle zu geben.
     * @param role : Roles-Liste
     */
    public void addRole(String role) {
        if (roles == null) {
            this.roles = new ArrayList<>();
        }
        this.roles.add(role);
    }

    public List<Credential> getIssuerCredentials() {
        return issuerCredentials;
    }

    public void setIssuerCredentials(List<Credential> issuerCredentials) {
        this.issuerCredentials = issuerCredentials;
    }

    public void addCredential(Credential credential) {
        this.issuerCredentials.add(credential);
    }

    /**
     * Nimmt dem Nutzer die Berechtigung das angegebene Credential auszustellen.
     * @param credential
     */
    public void removeCredential(Credential credential) {
        for (Credential cred: this.issuerCredentials) {
            if (Objects.equals(credential.getId(), cred.getId())) {
                this.issuerCredentials.remove(credential);
            }
        }
    }
    public String getIssuerFloor() {
        return issuerFloor;
    }

    public void setIssuerFloor(String issuerFloor) {
        this.issuerFloor = issuerFloor;
    }

    public String getIssuerRoomNumber() {
        return issuerRoomNumber;
    }

    public void setIssuerRoomNumber(String issuerRoomNumber) {
        this.issuerRoomNumber = issuerRoomNumber;
    }

    public String getIssuerBuilding() {
        return issuerBuilding;
    }

    public void setIssuerBuilding(String issuerBuilding) {
        this.issuerBuilding = issuerBuilding;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }

    public List<String> getToDos() {
        return toDos;
    }

    public void setToDos(List<String> toDos) {
        this.toDos = toDos;
    }

    public void addToDo(String toDo) {
        this.toDos.add(toDo);
    }

    /**
     * Entfernt eine Aufgabe aus der individuellen To-Do List des Users
     * @param index
     */
    public void removeToDo(int index) {
        this.toDos.remove(index);
    }

    public void editToDo(int index, String editedToDo) {
        this.toDos.set(index, editedToDo);
    }
    public List<Credential> getRequestedCredentials() {
        return requestedCredentials;
    }

    public void setRequestedCredentials(List<Credential> requestedCredentials) {
        this.requestedCredentials = requestedCredentials;
    }

    /**
     * Löscht alle Rollenanfragen.
     */
    public void removeAllRoleRequests() {
        if (this.getRoleAdmin().equals(REQUESTED)) {
            this.setRoleAdmin(NO);
        }
        if (this.getRoleIssuer().equals(REQUESTED)) {
            this.setRoleIssuer(NO);
        }
        if (this.getRoleEditor().equals(REQUESTED)) {
            this.setRoleEditor(NO);
        }
    }
}
