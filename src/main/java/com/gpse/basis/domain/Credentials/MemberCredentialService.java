package com.gpse.basis.domain.Credentials;

import java.time.LocalDate;
import java.util.Optional;

public interface MemberCredentialService {

    MemberCredential createMemberCredential(String firstName, String lastName, LocalDate birthDate, LocalDate expirationDate);

    Optional<CredentialDefinition> getCredentialByCredentialDefinitionId(String id);
}