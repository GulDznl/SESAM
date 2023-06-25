package com.gpse.basis.domain.CredentialScheme;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Service für die Credential Schemata.
 */
public interface CredentialSchemeService {

    /**
     * Gibt eine Liste aller Credential Schemata in der Datenbank zurück.
     * @return Liste aller Credential Schemata
     */
    List<CredentialScheme> getCredentialSchemeList();

    /**
     * Gibt das Credential Schema mit der angegebenen id zurück.
     * @param id
     * @return Das gesuchte Credential Schema
     */
    Optional<CredentialScheme> getCredentialSchemeById(Long id);

    /**
     * Erstellt ein neues Credential Schema.
     * @param id
     * @param name
     * @param attributes
     * @return Das erstellte Credential Schema
     */
    CredentialScheme createCredentialScheme(int id, String name, ArrayList<String> attributes);

    /**
     * Erstellt ein neues Credential Schema.
     * @param id
     * @param name
     * @param attributes
     * @param credentialSchemeAttributes
     * @return Das erstellte Credential Schema
     */
    CredentialScheme createCredentialScheme(int id, String name, ArrayList<String> attributes,
                                            List<CredentialSchemeAttribute> credentialSchemeAttributes);
}
