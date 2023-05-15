package com.gpse.basis.domain.CredentialMapping;

import com.gpse.basis.domain.Credentials.Credential;

import java.util.List;
import java.util.Optional;

public interface CredentialMappingService {

    Optional<List<Credential>> getMappingListById(Long id);

    List<CredentialMapping> getAllMappings();

    CredentialMapping createCredentialMap(String name);

    CredentialMapping changeCredentials(String id, List<Credential> c);
}
