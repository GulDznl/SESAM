package com.gpse.basis.web.cmd;

import com.gpse.basis.domain.Users.Users;

import java.util.List;

/**
 * UsersCmd Klasse, um Daten von Frontend nach Backend zu übertragen.
 */
public class UsersCmd {

    /**
     * User Variable für User.
     */
    private Users user;

    /**
     * String Variable für Username.
     */
    private String username;

    /**
     * String Variable für firstname.
     */
    private String firstname;

    /**
     * String Variable für lastname.
     */
    private String lastname;

    /**
     * Integer Variable für birthday.
     */
    private int birthday;

    /**
     * String Variable für password.
     */
    private String password;

    /**
     * String Variable für email.
     */
    private String email;

    /**
     * Integer Variable für phoneNumber.
     */
    private int phoneNumber;

    /**
     * Boolean Variable für Admin.
     */
    private boolean isAdmin;

    /**
     * Boolean Variable für Issuer.
     */
    private boolean isIssuer;

    /**
     * Boolean Variable für Editor.
     */
    private boolean isEditor;

    /**
     * Liste für roles.
     */
    private List<String> roles;

    /**
     * String Variable von isAdmin.
     */
    private String roleAdmin;

    /**
     * String Variable von isIssuer.
     */
    private String roleIssuer;

    /**
     * String Variable von isEditor.
     */
    private String roleEditor;

    /**
     * Get-Method roleAdmin.
     * @return : roleAdmin Wert.
     */
    public String getRoleAdmin() {
        return roleAdmin;
    }

    /**
     * Set-Method roleAdmin.
     * @param roleAdmin : roleAdmin
     */
    public void setRoleAdmin(String roleAdmin) {
        this.roleAdmin = roleAdmin;
    }

    /**
     * Get-Method roleIssuer.
     * @return : roleIssuer Wert.
     */
    public String getRoleIssuer() {
        return roleIssuer;
    }

    /**
     * Set-Method roleIssuer.
     * @param roleIssuer : roleIssuer
     */
    public void setRoleIssuer(String roleIssuer) {
        this.roleIssuer = roleIssuer;
    }

    /**
     * Get-Method roleEditor.
     * @return : roleEditor Wert.
     */
    public String getRoleEditor() {
        return roleEditor;
    }

    /**
     * Set-Method roleEditor.
     * @param roleEditor : roleEditor
     */
    public void setRoleEditor(String roleEditor) {
        this.roleEditor = roleEditor;
    }

    /**
     * Get-Method isEditor.
     * @return : Editor Wert.
     */
    public boolean isEditor() {
        return isEditor;
    }

    /**
     * Set-Method isEditor.
     * @param editor : True & False
     */
    public void setEditor(boolean editor) {
        isEditor = editor;
    }

    /**
     * Get-Method für Issuer.
     * @return : True & False
     */
    public boolean isIssuer() {
        return isIssuer;
    }

    /**
     * Set-Method für Issuer.
     * @param issuer : True & False
     */
    public void setIssuer(boolean issuer) {
        isIssuer = issuer;
    }

    /**
     * Get-Method für Admin.
     * @return : True & False
     */
    public boolean isAdmin() {
        return isAdmin;
    }

    /**
     * Set-Method für Admin.
     * @param admin : True & False
     */
    public void setAdmin(boolean admin) {
        isAdmin = admin;
    }

    /**
     * Get-Method für Roles-List.
     * @return : Roles-List
     */
    public List<String> getRoles() {
        return roles;
    }

    /**
     * Set-Method für Roles-List.
     * @param roles : Roles-List
     */
    public void setRoles(List<String> roles) {
        this.roles = roles;
    }

    /**
     * Get-Method für PhoneNumber.
     * @return : PhoneNumber
     */
    public int getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Set-Method für PhoneNumber.
     * @param phoneNumber : integer.
     */
    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    /**
     * Get-Method für Email.
     * @return : Email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set-Method für Email.
     * @param email : Email
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Get-Method für Password.
     * @return : Password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Set-Method für Password.
     * @param password : Password
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Get-Method für Birthday.
     * @return : Birthday
     */
    public int getBirthday() {
        return birthday;
    }

    /**
     * Set-Method für Birthday.
     * @param birthday : Birthday
     */
    public void setBirthday(int birthday) {
        this.birthday = birthday;
    }

    /**
     * Get-Method für Lastname.
     * @return : Lastname
     */
    public String getLastname() {
        return lastname;
    }

    /**
     * Set-Method für Lastname.
     * @param lastname : Lastname
     */
    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    /**
     * Get-Method für Firstname.
     * @return : Firstname
     */
    public String getFirstname() {
        return firstname;
    }

    /**
     * Set-Method für Firstname.
     * @param firstname : Firstname
     */
    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    /**
     * Get-Method für Username.
     * @return : Username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Set-Method für Username.
     * @param username : Username
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Get-Method für User.
     * @return : user
     */
    public Users getUser() {
        return user;
    }

    /**
     * Set-Method für User.
     * @param user : user
     */
    public void setUser(Users user) {
        this.user = user;
    }
}
