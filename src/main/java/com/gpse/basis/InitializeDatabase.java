package com.gpse.basis;

import com.gpse.basis.*;
import com.gpse.basis.domain.CredentialScheme.CredentialSchemeAttribute;
import com.gpse.basis.domain.CredentialScheme.CredentialSchemeAttributeService;
import com.gpse.basis.domain.CredentialScheme.CredentialSchemeService;
import com.gpse.basis.domain.Credentials.Credential;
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

    private final CredentialSchemeAttributeService credentialSchemeAttributeService;

    private final UsersService usersService;

    @Autowired
    public InitializeDatabase(final CredentialService credentialService, final CredentialSchemeService credentialSchemeService,
                              final CredentialSchemeAttributeService credentialSchemeAttributeService, final UsersService usersService) {
        this.credentialService = credentialService;
        this.credentialSchemeService = credentialSchemeService;
        this.credentialSchemeAttributeService = credentialSchemeAttributeService;
        this.usersService = usersService;
    }

    @Override
    public void afterPropertiesSet() {
        ArrayList<String> attributes = new ArrayList<>();
        attributes.add("Vorname");
        attributes.add("Nachname");
        ArrayList<String> knownAttributes = new ArrayList<>();
        knownAttributes.add("Training: Brandschutz");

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

        credentialSchemeService.createCredentialScheme(1,"T-MEMBER",attributes, credentialSchemeAttributes);
        credentialSchemeService.createCredentialScheme(34,"T-TRAINING",attributes, credentialSchemeAttributes2);
        credentialService.createCredential(Long.valueOf(1),"U-Example", "This credential is an example", attributes, null);
        credentialService.createCredential(Long.valueOf(2),"T-Example", "This credential is another example",attributes,null);
        credentialService.createCredential(Long.valueOf(3),"ExampleTraining", "This is an example training credential", attributes,knownAttributes);
        credentialService.createCredential(Long.valueOf(4),"U-Member", "This is an U-Member example",attributes,null);

        try{
            usersService.loadUserByUsername("user");
        } catch (UsernameNotFoundException ex){
            final Users user = usersService.createUser("user",
                    "Max",
                    "Mustermann",
                    123456789,
                    "password",
                    "example@gmail.com",
                    12345,
                    true,
                    true,
                    true,
                    "Admin"
                    );

            usersService.createUser(user);
        }

    }
}
