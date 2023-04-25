package com.gpse.basis.web;

import com.gpse.basis.domain.Credentials.CredentialDefinition;
import com.gpse.basis.domain.Credentials.CredentialDefinitionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CredentialDefinitionController {

    private CredentialDefinitionService credentialDefinitionService;

    @Autowired
    public CredentialDefinitionController(CredentialDefinitionService credentialDefinitionService) {
        this.credentialDefinitionService = credentialDefinitionService;
    }

    @GetMapping("/credential-definitions")
    public List<CredentialDefinition> getAllCredentialDefinitions() {
        return credentialDefinitionService.getAllCredentialDefinition();
    }
}
