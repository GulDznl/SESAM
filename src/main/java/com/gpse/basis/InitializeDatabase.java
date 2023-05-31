package com.gpse.basis;

import com.gpse.basis.*;
import com.gpse.basis.domain.CredentialMapping.CredentialMappingService;

import com.gpse.basis.domain.CredentialScheme.CredentialSchemeAttribute;
import com.gpse.basis.domain.CredentialScheme.CredentialSchemeAttributeService;
import com.gpse.basis.domain.CredentialScheme.CredentialSchemeService;
import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.domain.Credentials.CredentialAttribute;
import com.gpse.basis.domain.Credentials.CredentialAttributeService;
import com.gpse.basis.domain.Credentials.CredentialService;
import com.gpse.basis.domain.TodoItem.TodoItemService;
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

    private final CredentialAttributeService credentialAttributeService;

    private final CredentialSchemeAttributeService credentialSchemeAttributeService;

    private final UsersService usersService;

    private final TodoItemService todoService;


    @Autowired
    public InitializeDatabase(final CredentialService credentialService,final CredentialSchemeService credentialSchemeService,
                              final CredentialSchemeAttributeService credentialSchemeAttributeService, final CredentialMappingService credentialMappingService,
                              final UsersService usersService, final CredentialAttributeService credentialAttributeService, final TodoItemService todoService) {

        this.credentialService = credentialService;

        this.credentialSchemeService = credentialSchemeService;

        this.credentialSchemeAttributeService = credentialSchemeAttributeService;

        this.usersService = usersService;
        this.credentialMappingService = credentialMappingService;

        this.credentialAttributeService = credentialAttributeService;

        this.todoService = todoService;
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

        ArrayList<CredentialAttribute> credentialAttributes = new ArrayList<>();

        credentialAttributes.add(this.credentialAttributeService.create("id", null,"String", "ID"));

        credentialAttributes.add(this.credentialAttributeService.create("first_name", null,"String", "Vorname"));

        credentialAttributes.add(this.credentialAttributeService.create("last_name", null, "String", "Nachname"));

        credentialAttributes.add(this.credentialAttributeService.create("birth_date", null,"LocalDate", "Geburtsdatum"));

        credentialAttributes.add(this.credentialAttributeService.create("expiration_date", null, "LocalDate", "Ablaufdatum"));

        ArrayList<CredentialAttribute> credentialAttributes2 = new ArrayList<>();

        credentialAttributes2.add(this.credentialAttributeService.create("first_name", null, "String", "Vorname"));

        credentialAttributes2.add(this.credentialAttributeService.create("last_name", null, "String", "Nachname"));

        credentialAttributes2.add(this.credentialAttributeService.create("type_of_training", "Erste Hilfe", "String", "Trainingstyp"));

        credentialAttributes2.add(this.credentialAttributeService.create("expiration_date", null, "LocalDate", "Ablaufdatum"));

        credentialService.createNewCredential("T-TRAINING", "This credential is an example", credentialAttributes2);
        credentialService.createNewCredential("T-MEMBER", "This is an U-Member example",credentialAttributes);

        credentialMappingService.createCredentialMap("Brandschutz");
        credentialMappingService.createCredentialMap("Erste Hilfe");

        long todoId = 1;
        todoService.createNewUnlockUserTodo(todoId,"user");
        todoId ++;
        todoService.createNewUnlockUserTodo(todoId ,"user2");
        todoId ++;
        todoService.createNewUnlockUserTodo(todoId ,"user3");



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

        final Users user2 = usersService.createUser("user2",
                "Thomas",
                "Müller",
                28382726,
                "password",
                "thm@gmail.com",
                38991,
                false,
                true,
                false,
                "Admin"
        );
        final Users user3 = usersService.createUser("user3",
                "Dieter",
                "Meier",
                92929,
                "hallo1",
                "dm@gmail.com",
                22222,
                false,
                false,
                true,
                "Admin"
        );
        usersService.createUser(user3);
    }
}
