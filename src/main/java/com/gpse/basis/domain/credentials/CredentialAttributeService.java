package com.gpse.basis.domain.credentials;

import java.util.List;
import java.util.Optional;

/**
 * Service für die CredentialAttributes.
 */
public interface CredentialAttributeService {

    /**
     * Gibt eine Liste aller CredentialAttributes in der Datenbank zurück.
     * @return Liste aller CredentialAttributes
     */
    List<CredentialAttribute> getList();

    /**
     * Gibt das CredentialAttribute mit der angegebenen id zurück.
     * @param id
     * @return Das gesuchte CredentialAttribute
     */
    Optional<CredentialAttribute> getById(Long id);

    /**
     * Erstellt ein neues CredentialAttribute.
     * @param name
     * @param value
     * @param datatype
     * @param clientRep
     * @return Das erstellte CredentialAttribute
     */
    CredentialAttribute create(String name, String value, String datatype, String clientRep);


}
