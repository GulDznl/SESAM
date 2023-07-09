package com.gpse.basis.domain.credential_scheme;
import java.util.List;
import java.util.Optional;

/**
 * Service für Credential Schema Attribute.
 */
public interface CredentialSchemeAttributeService {

    /**
     * Gibt eine Liste aller Credential Schema Attribute in der Datenbank zurück.
     * @return Liste aller Credential Schema Attribute
     */
    List<CredentialSchemeAttribute> getList();

    /**
     * Gibt das Credential Schema Attribut mit der angegebenen id zurück.
     * @param id
     * @return Das gesuchte Credential Schema Attribut
     */
    Optional<CredentialSchemeAttribute> getById(Long id);

    /**
     * Erstellt ein neues Credential Schema Attribut.
     * @param name
     * @param datatype
     * @param clientRepresentation
     * @return Das erstellte Credential Schema Attribut
     */
    CredentialSchemeAttribute create(String name, String datatype, String clientRepresentation);
}
