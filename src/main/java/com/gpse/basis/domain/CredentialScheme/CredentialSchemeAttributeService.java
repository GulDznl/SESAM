package com.gpse.basis.domain.CredentialScheme;

import com.gpse.basis.domain.Credentials.CredentialAttribute;

import java.util.List;
import java.util.Optional;

public interface CredentialSchemeAttributeService {

    // Returns a list of all credential scheme attributes in the database //
    List<CredentialSchemeAttribute> getList();

    // Returns a single credential scheme attribute by its id //
    Optional<CredentialSchemeAttribute> getById(Long id);

    // Inserts a new credential scheme attribute into the database //
    CredentialSchemeAttribute create(String name, String datatype, String clientRepresentation);
}
