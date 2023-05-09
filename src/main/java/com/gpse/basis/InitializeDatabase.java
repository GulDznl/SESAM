package com.gpse.basis;

import com.gpse.basis.*;
import com.gpse.basis.domain.CredentialMapping.CredentialMappingService;
import com.gpse.basis.domain.CredentialScheme.CredentialSchemeAttribute;
import com.gpse.basis.domain.CredentialScheme.CredentialSchemeAttributeService;
import com.gpse.basis.domain.CredentialScheme.CredentialSchemeService;
import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.domain.Credentials.CredentialAttribute;
import com.gpse.basis.domain.Credentials.CredentialService;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class InitializeDatabase implements InitializingBean {

    private final CredentialService credentialService;
    private final CredentialSchemeService credentialSchemeService;
    private final CredentialMappingService credentialMappingService;

    private final CredentialSchemeAttributeService credentialSchemeAttributeService;

    @Autowired
    public InitializeDatabase(final CredentialService credentialService,final CredentialSchemeService credentialSchemeService,
                              final CredentialSchemeAttributeService credentialSchemeAttributeService, final CredentialMappingService credentialMappingService) {
        this.credentialService = credentialService;
        this.credentialSchemeService = credentialSchemeService;
        this.credentialSchemeAttributeService = credentialSchemeAttributeService;
        this.credentialMappingService = credentialMappingService;
    }

    @Override
    public void afterPropertiesSet() {
        ArrayList<CredentialAttribute> attributes = new ArrayList<>();
        CredentialAttribute newAttribute = new CredentialAttribute("Vorname",null,"String");
        attributes.add(newAttribute);

        List<CredentialSchemeAttribute> credentialSchemeAttributes = new ArrayList<>();
        credentialSchemeAttributes.add(credentialSchemeAttributeService.create("id", "String", "ID"));
        credentialSchemeAttributes.add(credentialSchemeAttributeService.create("first_name", "String", "Vorname"));
        credentialSchemeAttributes.add(credentialSchemeAttributeService.create("last_name", "String", "Nachname"));
        credentialSchemeAttributes.add(credentialSchemeAttributeService.create("birth_date", "LocalDate", "Geburtsdatum"));
        credentialSchemeAttributes.add(credentialSchemeAttributeService.create("expiration_date", "LocalDate", "Ablaufdatum"));

        List<CredentialSchemeAttribute> credentialSchemeAttributes2 = new ArrayList<>();
        credentialSchemeAttributes2.add(credentialSchemeAttributeService.create("first_name", "String", "Vorname"));
        credentialSchemeAttributes2.add(credentialSchemeAttributeService.create("last_name", "String", "Nachname"));
        credentialSchemeAttributes2.add(credentialSchemeAttributeService.create("type_of_training", "String", "Trainingstyp"));
        credentialSchemeAttributes2.add(credentialSchemeAttributeService.create("expiration_date", "LocalDate", "Ablaufdatum"));

        credentialSchemeService.createCredentialScheme(1,"T-MEMBER",null, credentialSchemeAttributes);
        credentialSchemeService.createCredentialScheme(34,"T-TRAINING",null, credentialSchemeAttributes2);
        credentialService.createNewCredential(1L,"U-Example", "This credential is an example", null);
        credentialService.createNewCredential(2L,"T-Example", "This credential is another example",null);
        CredentialAttribute newAttributewithValue = new CredentialAttribute("Training","Brandschutz","String");
        attributes.add(newAttributewithValue);
        credentialService.createNewCredential(3L,"ExampleTraining", "This is an example training credential", null);
        credentialService.createNewCredential(Long.valueOf(4),"U-Member", "This is an U-Member example",null);

        credentialMappingService.createCredentialMap(1,"Brandschutz");
        credentialMappingService.createCredentialMap(2,"Erste Hilfe");

    }
}
