package com.gpse.basis.domain.CredentialMapping;

import java.io.Serial;

/**
 * Exception wenn ein CredentialMapping nicht gefunden wurde.
 */
public class CredentialMappingNotFoundException extends Exception {
    @Serial
    private static final long serialVersionUID = 464L;
    public CredentialMappingNotFoundException(final String id) {
        super("A Mapping with id " + id + " already exists");
    }
}
