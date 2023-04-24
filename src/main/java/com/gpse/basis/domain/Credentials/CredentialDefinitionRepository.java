package com.gpse.basis.domain.Credentials;

import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface CredentialDefinitionRepository extends CrudRepository<CredentialDefinition, Long> {

    Optional<CredentialDefinition> findByCredentialDefinitionId(String credentialDefinitionId);
}