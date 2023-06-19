package com.gpse.basis.web.cmd;

import java.util.List;

/**
 * Klasse zum erstellen und editieren von Nutzern. {@link com.gpse.basis.domain.Users.Users}
 */
public class UsersCmd {

    private String username;
    private String firstname;
    private String lastname;
    private int birthday;
    private String password;
    private String email;
    private Long phoneNumber;
    private String isAdmin;
    private String isIssuer;
    private String isEditor;
    private List<String> roles;
    private String issuerBuilding;
    private String issuerFloor;
    private String issuerRoomNumber;

    public String getIsEditor() {
        return isEditor;
    }

    public void setIsEditor(String isEditor) {
        this.isEditor = isEditor;
    }

    public String getIsIssuer() {
        return isIssuer;
    }

    public String getIssuerRoomNumber() {
        return issuerRoomNumber;
    }

    public void setIssuerRoomNumber(String issuerRoomNumber) {
        this.issuerRoomNumber = issuerRoomNumber;
    }

    public String getIssuerFloor() {
        return issuerFloor;
    }

    public void setIssuerFloor(String issuerFloor) {
        this.issuerFloor = issuerFloor;
    }

    public String getIssuerBuilding() {
        return issuerBuilding;
    }

    public void setIssuerBuilding(String issuerBuilding) {
        this.issuerBuilding = issuerBuilding;
    }

    public void setIsIssuer(String isIssuer) {
        this.isIssuer = isIssuer;
    }

    public String getIsAdmin() {
        return isAdmin;
    }

    public void setIsAdmin(String isAdmin) {
        this.isAdmin = isAdmin;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }

    public Long getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(Long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getBirthday() {
        return birthday;
    }

    public void setBirthday(int birthday) {
        this.birthday = birthday;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
