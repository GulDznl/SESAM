package com.gpse.basis.web.cmd;

import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.domain.users.Users;

import java.util.List;

/**
 * Klasse zum erstellen und editieren von Nutzern. {@link com.gpse.basis.domain.users.Users}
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
    private Long phoneNumber;

    /**
     * Boolean Variable für Admin.
     */
    private String isAdmin;
    /**
     * Boolean Variable für Issuer.
     */
    private String isIssuer;
    /**
     * Boolean Variable für Editor.
     */
    private String isEditor;

    /**
     * Liste für roles.
     */
    private List<String> roles;

    private String issuerBuilding;

    private String issuerFloor;

    private String issuerRoomNumber;

    private String requestedRole;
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


    private List<Credential> requestedCredentials;


    /**
     * Get-Method isEditor.
     * @return : Editor Wert.
     */
    public String getIsEditor() {
        return isEditor;
    }
    /**
     * Set-Method isEditor.
     * @param isEditor : True & False
     */
    public void setIsEditor(final String isEditor) {
        this.isEditor = isEditor;
    }

    /**
     * Get-Method für Issuer.
     * @return : True & False
     */
    public String getIsIssuer() {
        return isIssuer;
    }

    /**
     * Set-Method für Issuer.
     * @param isIssuer : True & False
     */
    public void setIsIssuer(final String isIssuer) {
        this.isIssuer = isIssuer;
    }

    /**
     * Get-Method für Admin.
     * @return : True & False
     */
    public String getIsAdmin() {
        return isAdmin;
    }
    /**
     * Set-Method für Admin.
     * @param isAdmin : True & False
     */
    public void setIsAdmin(final String isAdmin) {
        this.isAdmin = isAdmin;
    }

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
    public void setRoleAdmin(final String roleAdmin) {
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
    public void setRoleIssuer(final String roleIssuer) {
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
    public void setRoleEditor(final String roleEditor) {
        this.roleEditor = roleEditor;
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
    public void setRoles(final List<String> roles) {
        this.roles = roles;
    }

    /**
     * Get-Method für PhoneNumber.
     * @return : PhoneNumber
     */
    public Long getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Set-Method für PhoneNumber.
     * @param phoneNumber : integer.
     */
    public void setPhoneNumber(final Long phoneNumber) {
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
    public void setEmail(final String email) {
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
    public void setPassword(final String password) {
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
    public void setBirthday(final int birthday) {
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
    public void setLastname(final String lastname) {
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
    public void setFirstname(final String firstname) {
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
    public void setUsername(final String username) {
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
    public void setUser(final Users user) {
        this.user = user;
    }

    public String getIssuerRoomNumber() {
        return issuerRoomNumber;
    }

    public void setIssuerRoomNumber(final String issuerRoomNumber) {
        this.issuerRoomNumber = issuerRoomNumber;
    }

    public String getIssuerFloor() {
        return issuerFloor;
    }

    public void setIssuerFloor(final String issuerFloor) {
        this.issuerFloor = issuerFloor;
    }

    public String getIssuerBuilding() {
        return issuerBuilding;
    }

    public void setIssuerBuilding(final String issuerBuilding) {
        this.issuerBuilding = issuerBuilding;
    }

    public String getRequestedRole() {
        return requestedRole;
    }

    public void setRequestedRole(final String requestedRole) {
        this.requestedRole = requestedRole;
    }

    public List<Credential> getRequestedCredentials() {
        return requestedCredentials;
    }

    public void setRequestedCredentials(final List<Credential> requestedCredentials) {
        this.requestedCredentials = requestedCredentials;
    }
}
