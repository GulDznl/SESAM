package com.gpse.basis.domain.CredentialScheme;

import com.gpse.basis.domain.Credentials.Credential;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public interface CredentialSchemeService {

    List<CredentialScheme> getCredentialSchemeList();

    // Returns a single credential by its id //
    Optional<CredentialScheme> getCredentialSchemeById(Long id);

    CredentialScheme createCredentialScheme(int id, String name, ArrayList<String> attributes);

    CredentialScheme createCredentialScheme(int id, String name, ArrayList<String> attributes,
                                            List<CredentialSchemeAttribute> credentialSchemeAttributes);
}
