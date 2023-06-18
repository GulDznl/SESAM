package com.gpse.basis.domain.Credentials;

import com.gpse.basis.domain.Users.Users;

import javax.security.auth.login.CredentialNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public interface CredentialService {

    // Returns a list of all credentials in the database //
    List<Credential> getCredentialList();

    // Returns a single credential by its id //
    Optional<Credential> getCredentialById(Long id) throws CredentialNotFoundException;

    // Inserts a new credential definition into the database //
    Credential createNewCredential( String name, String description, ArrayList<CredentialAttribute> attributes);

    Credential addIssuer(Credential credential, Users user);

    Credential addIssuerList(Credential credential, List<Users> users);
}