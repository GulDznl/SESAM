package com.gpse.basis.domain.Users;

public class UsersNotFoundException extends Exception {
    static final long serialVersionUID = 42L;
    public UsersNotFoundException() {}

    public UsersNotFoundException(String message)
    {
        super(message);
    }
}
