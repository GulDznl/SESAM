package com.gpse.basis.domain.Users;

public class UsersNotFoundException extends Exception {
    public UsersNotFoundException() {}

    public UsersNotFoundException(String message)
    {
        super(message);
    }
}
