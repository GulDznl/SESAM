package com.gpse.basis.domain.credentialMapping;

import com.gpse.basis.domain.credentials.Credential;

import java.util.List;
import java.util.Optional;

/**
 * Service für die CredentialMappings.
 */
public interface CredentialMappingService {

    /**
     * Gibt die MappingList mit der angegeben id zurück.
     * @param id
     * @return Liste von Credentials
     * @throws CredentialMappingNotFoundException
     */
    Optional<List<Credential>> getMappingListById(Long id) throws CredentialMappingNotFoundException;

    /**
     * Gitb alle Mappings in der Datenbank zurück.
     * @return Liste von CredentialMappings
     */
    List<CredentialMapping> getAllMappings();

    /**
     * Erstellt ein neues CredentialMapping.
     * @param name
     * @return Das erstellte CredentialMapping
     */
    CredentialMapping createCredentialMap(String name);

    /**
     * Verändert das CredentialMapping mit der angegebenen id.
     * @param id
     * @param credentials
     * @return Das veränderte CredentialMapping
     */
    CredentialMapping changeCredentials(String id, List<Credential> credentials);
}

