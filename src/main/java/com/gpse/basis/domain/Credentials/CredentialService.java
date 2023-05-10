package com.gpse.basis.domain.Credentials;

import com.gpse.basis.domain.CredentialScheme.CredentialScheme;
import com.gpse.basis.domain.CredentialScheme.CredentialSchemeAttribute;
import com.gpse.basis.domain.Users.Users;
import jakarta.persistence.Tuple;
import org.springframework.data.util.Pair;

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
    //CredentialAttribute createNewCredentialAttribute(String name, String dataType, String value);

    Credential createCredential(CredentialScheme credentialScheme, List<Pair<CredentialSchemeAttribute, Object>> attributes);

}