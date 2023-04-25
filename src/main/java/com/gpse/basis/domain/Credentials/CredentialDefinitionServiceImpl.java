package com.gpse.basis.domain.Credentials;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CredentialDefinitionServiceImpl implements  CredentialDefinitionService{

    private CredentialDefinitionRepository credentialDefinitionRepository;

    @Autowired
    public CredentialDefinitionServiceImpl(final CredentialDefinitionRepository credentialDefinitionRepository)
    {
        this.credentialDefinitionRepository = credentialDefinitionRepository;
    }
    @Override
    public CredentialDefinition createCredentialDefinition(String credentialDefinitionId) {

        final CredentialDefinition newCredential = new CredentialDefinition(credentialDefinitionId);

        final CredentialDefinition saved = this.credentialDefinitionRepository.save(newCredential);
        return saved;
    }

    @Override
    public List<CredentialDefinition> getAllCredentialDefinition() {
        return (List<CredentialDefinition>) this.credentialDefinitionRepository.findAll();
    }
}
