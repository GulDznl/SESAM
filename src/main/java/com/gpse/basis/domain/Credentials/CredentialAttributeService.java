package com.gpse.basis.domain.Credentials;

import java.util.List;
import java.util.Optional;

public interface CredentialAttributeService {

    // Returns a list of all credential attributes in the database //
    List<CredentialAttribute> getList();

    // Returns a single credential attribute by its id //
    Optional<CredentialAttribute> getById(Long id);

    // Inserts a new credential attribute into the database //
    CredentialAttribute create(String name, String value, String datatype, String clientRep);


}
