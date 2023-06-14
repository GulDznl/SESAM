package com.gpse.basis;

import com.gpse.basis.*;
import com.gpse.basis.domain.CredentialMapping.CredentialMappingService;

import com.gpse.basis.domain.CredentialScheme.CredentialSchemeAttribute;
import com.gpse.basis.domain.CredentialScheme.CredentialSchemeAttributeService;
import com.gpse.basis.domain.CredentialScheme.CredentialSchemeService;
import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.domain.Credentials.CredentialAttribute;
import com.gpse.basis.domain.Credentials.CredentialService;
import com.gpse.basis.domain.Users.Users;
import com.gpse.basis.domain.Users.UsersService;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class InitializeDatabase implements InitializingBean {

    private final CredentialService credentialService;

    private final CredentialSchemeService credentialSchemeService;
    private final CredentialMappingService credentialMappingService;

    private final CredentialSchemeAttributeService credentialSchemeAttributeService;

    private final UsersService usersService;


    @Autowired
    public InitializeDatabase(final CredentialService credentialService,final CredentialSchemeService credentialSchemeService,
                              final CredentialSchemeAttributeService credentialSchemeAttributeService, final CredentialMappingService credentialMappingService, final UsersService usersService) {

        this.credentialService = credentialService;

        this.credentialSchemeService = credentialSchemeService;

        this.credentialSchemeAttributeService = credentialSchemeAttributeService;

        this.usersService = usersService;
        this.credentialMappingService = credentialMappingService;
    }

    @Override
    public void afterPropertiesSet() {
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
        credentialSchemeService.createCredentialScheme(2,"T-TRAINING",null, credentialSchemeAttributes2);
        credentialService.createNewCredential("U-Example", "This credential is an example", null);
        credentialService.createNewCredential("T-Example", "This credential is another example",null);
        credentialService.createNewCredential("ExampleTraining", "This is an example training credential", null);
        credentialService.createNewCredential("U-Member", "This is an U-Member example",null);

        credentialMappingService.createCredentialMap("Brandschutz");
        credentialMappingService.createCredentialMap("Erste Hilfe");


        final Users user01 = usersService.createUser("user01",
                "Max01",
                "Mustermann",
                123456789,
                "$2a$10$WoG5Z4YN9Z37EWyNCkltyeFr6PtrSXSLMeFWOeDUwcanht5CIJgPa",
                "example@gmail.com",
                12345,
                true,
                true,
                true,
                "ADMIN ?", "ISSUER ?", "EDITOR ?"
                );
        usersService.createUser(user01);

        final Users user02 = usersService.createUser("user02",
                "Max02",
                "Mustermann",
                123456789,
                "$2a$10$WoG5Z4YN9Z37EWyNCkltyeFr6PtrSXSLMeFWOeDUwcanht5CIJgPa",
                "example@gmail.com",
                12345,
                true,
                false,
                false,
                "ADMIN ?"
        );
        usersService.createUser(user02);

        final Users user03 = usersService.createUser("user03",
                "Max03",
                "Mustermann",
                123456789,
                "$2a$10$WoG5Z4YN9Z37EWyNCkltyeFr6PtrSXSLMeFWOeDUwcanht5CIJgPa",
                "example@gmail.com",
                12345,
                true,
                false,
                true,
                "ADMIN ?", "EDITOR ?"
        );
        usersService.createUser(user03);

        final Users user04 = usersService.createUser("user04",
                "Max04",
                "Mustermann",
                123456789,
                "$2a$10$WoG5Z4YN9Z37EWyNCkltyeFr6PtrSXSLMeFWOeDUwcanht5CIJgPa",
                "example@gmail.com",
                12345,
                true,
                true,
                false,
                "ADMIN ?", "ISSUER ?"
        );
        usersService.createUser(user04);

        final Users user05 = usersService.createUser("user05",
                "Max05",
                "Mustermann",
                123456789,
                "$2a$10$WoG5Z4YN9Z37EWyNCkltyeFr6PtrSXSLMeFWOeDUwcanht5CIJgPa",
                "example@gmail.com",
                12345,
                true,
                true,
                true,
                "ADMIN ?", "ISSUER ?", "EDITOR ?"
        );
        usersService.createUser(user05);
    }
}
