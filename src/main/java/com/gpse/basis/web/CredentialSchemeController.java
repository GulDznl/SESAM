package com.gpse.basis.web;

import com.gpse.basis.domain.CredentialScheme.CredentialScheme;
import com.gpse.basis.domain.CredentialScheme.CredentialSchemeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@CrossOrigin
@RequestMapping("/api")
public class CredentialSchemeController
{

    private CredentialSchemeService service;

    @Autowired
    public CredentialSchemeController(CredentialSchemeService service)
    {
        this.service = service;
    }

    @GetMapping("/schemes")
    public List<CredentialScheme> showCredentialList()
    {
        List<CredentialScheme> credentialSchemes = service.getCredentialSchemeList();
        return credentialSchemes;
    }

    @GetMapping("/schemes/{id:\\d+}")
    public CredentialScheme showCredential(@PathVariable("id") final Long id) {
        if (service.getCredentialSchemeById(id).isPresent()) {
            return service.getCredentialSchemeById(id).get();
        } else {
            throw new BadRequestException();
        }
    }

}
