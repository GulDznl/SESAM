package com.gpse.basis.web.controller;

import com.gpse.basis.domain.credential_scheme.CredentialScheme;
import com.gpse.basis.domain.credential_scheme.CredentialSchemeService;
import com.gpse.basis.web.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller für die Credential Schemata.
 */
@RestController
@CrossOrigin
@RequestMapping("/api")
public class CredentialSchemeController {

    private CredentialSchemeService service;

    @Autowired
    public CredentialSchemeController(CredentialSchemeService service) {
        this.service = service;
    }

    /**
     * Gitb eine Liste aller Credential Schemata in der Datenbank zurück.
     * @return Liste aller Credential Schemata
     */
    @GetMapping("/schemes")
    public List<CredentialScheme> showCredentialList() {
        List<CredentialScheme> credentialSchemes = service.getCredentialSchemeList();
        return credentialSchemes;
    }

    /**
     * Gibt das Credential Schema mit der angegebenen id zurück.
     * @param id
     * @return Das gesuchte Credential Schema
     */
    @GetMapping("/schemes/{id:\\d+}")
    public CredentialScheme showCredential(@PathVariable("id") final Long id) {
        if (service.getCredentialSchemeById(id).isPresent()) {
            return service.getCredentialSchemeById(id).get();
        } else {
            throw new BadRequestException();
        }
    }

}
