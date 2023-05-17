package com.gpse.basis.domain.Credentials;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public interface CredentialService {

    // Returns a list of all credentials in the database //
    List<Credential> getCredentialList();

    // Returns a single credential by its id //
    Optional<Credential> getCredentialById(Long id);

    // Inserts a new credential definition into the database //
    Credential createNewCredential( String name, String description, ArrayList<CredentialAttribute> attributes);

}