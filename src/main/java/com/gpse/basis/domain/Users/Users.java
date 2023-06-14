package com.gpse.basis.domain.Users;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * Entitaet des Users.
 */
@Entity
public class Users implements UserDetails {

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
    private int phoneNumber;

    @Column
    /* Gibt an, ob User Admin ist. */
    private boolean isAdmin;

    @Column
    /* Gibt an, ob User Issuer ist. */
    private boolean isIssuer;

    @Column
    /* Gibt an, ob User Editor ist.*/
    private boolean isEditor;

    @Column
    private String roleAdmin;

    @Column
    private String roleIssuer;

    @Column
    private String roleEditor;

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
                 final int phoneNumber,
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
        this.roleAdmin = String.valueOf(isAdmin) + " ?";
        this.roleEditor = String.valueOf(isEditor) + " ?";
        this.roleIssuer = String.valueOf(isIssuer) + " ?";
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
        if (isAdmin()) {
            return AuthorityUtils.createAuthorityList("Admin");
        }
        return AuthorityUtils.createAuthorityList();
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

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(int phoneNumber) {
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

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }
}
