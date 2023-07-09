package com.gpse.basis.domain.credentials;

import com.gpse.basis.domain.credential_scheme.CredentialScheme;
import com.gpse.basis.domain.users.Users;

import javax.security.auth.login.CredentialNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Service für die Credential Klasse.
 */
public interface CredentialService {

    /**
     * Gibt eine Liste aller Credentials in der Datenbank zurück.
     * @return Liste aller Credentials
     */
    List<Credential> getCredentialList();

    // Returns a single credential by its id //

    /**
     * Gibt das Credential mit der angegebenen id zurück.
     * @param id
     * @return Das gesuchte Credential
     * @throws CredentialNotFoundException
     */
    Optional<Credential> getCredentialById(Long id) throws CredentialNotFoundException;

    /**
     * Erstellt eine neue Credential Defintion.
     * @param name
     * @param description
     * @param attribute
     * @return Das erstellte Credential
     */
    Credential createNewCredential(String name, String description, ArrayList<CredentialAttribute> attribute, CredentialScheme scheme, List<String> requirements, boolean intern);

    /**
     * Fügt einem Credential neue Herausgeber hinzu.
     * @param credential
     * @param user
     * @return Das bearbeitete Credential
     */
    Credential addIssuer(Credential credential, Users user);

    /**
     * Fügt einem Credential eine Liste von neuen Herausgebern hinzu.
     * @param credential
     * @param users
     * @return Das bearbeitete Credential
     */
    Credential addIssuerList(Credential credential, List<Users> users);

    Credential addRequirement(Credential credential, String requirement);

    Credential addRequirementList(Credential credential, List<String> requirements);

    Credential removeRequirement(Credential credential, String requirement);
}
