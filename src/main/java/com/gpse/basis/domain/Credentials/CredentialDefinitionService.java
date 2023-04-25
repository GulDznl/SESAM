package com.gpse.basis.domain.Credentials;

import java.util.List;

public interface CredentialDefinitionService {

    CredentialDefinition createCredentialDefinition (String credentialDefinitionId);

    List<CredentialDefinition> getAllCredentialDefinition ();
}
