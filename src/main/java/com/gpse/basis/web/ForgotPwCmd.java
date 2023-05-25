package com.gpse.basis.web;

public class ForgotPwCmd {
    private String token;

    private String password;

    public String getToken() {
        return this.token;
    }

    public String getPassword() {
        return this.password;
    }

    public void setToken(String token) {
        this.token = token;
    }
    public void setPassword(String password) {
        this.password = password;
    }
}
