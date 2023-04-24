package com.gpse.basis;

import com.gpse.basis.*;
import com.gpse.basis.domain.CredentialScheme.CredentialSchemeService;
import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.domain.Credentials.CredentialService;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class InitializeDatabase implements InitializingBean {

    private final CredentialService credentialService;
    private final CredentialSchemeService credentialSchemeService;

    @Autowired
    public InitializeDatabase(final CredentialService credentialService,final CredentialSchemeService credentialSchemeService) {
        this.credentialService = credentialService;
        this.credentialSchemeService = credentialSchemeService;
    }

    @Override
    public void afterPropertiesSet() {
ArrayList<String> attributes = new ArrayList<>();
attributes.add("Vorname");
attributes.add("Nachname");
ArrayList<String> knownAttributes = new ArrayList<>();
knownAttributes.add("Training: Brandschutz");
credentialSchemeService.createCredentialScheme(1,"T-Member",attributes);
        credentialSchemeService.createCredentialScheme(34,"T-Training",attributes);
        credentialService.createCredential(Long.valueOf(1),"U-Example", "This credential is an example", attributes, null);
        credentialService.createCredential(Long.valueOf(2),"T-Example", "This credential is another example",attributes,null);
        credentialService.createCredential(Long.valueOf(3),"ExampleTraining", "This is an example training credential", attributes,knownAttributes);
        credentialService.createCredential(Long.valueOf(4),"U-Member", "This is an U-Member example",attributes,null);

    }
}
