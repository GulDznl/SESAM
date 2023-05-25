package com.gpse.basis.domain.Users;

import java.io.Serial;
public class UserAlreadyExistsException extends RuntimeException{
    @Serial
    private static final long serialVersionUID = 42L;
    public UserAlreadyExistsException(final String mail) {
        super("A User with mail " + mail + " already exists");
    }
}
