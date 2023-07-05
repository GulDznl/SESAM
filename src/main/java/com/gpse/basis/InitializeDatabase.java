package com.gpse.basis;

import com.gpse.basis.domain.Building.BuildingNameNotFoundException;
import com.gpse.basis.domain.Building.BuildingService;
import com.gpse.basis.domain.Building.Floor.FloorService;
import com.gpse.basis.domain.CredentialMapping.CredentialMappingNotFoundException;
import com.gpse.basis.domain.CredentialMapping.CredentialMappingService;

import com.gpse.basis.domain.CredentialScheme.CredentialScheme;
import com.gpse.basis.domain.CredentialScheme.CredentialSchemeAttribute;
import com.gpse.basis.domain.CredentialScheme.CredentialSchemeAttributeService;
import com.gpse.basis.domain.CredentialScheme.CredentialSchemeService;
import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.domain.Credentials.CredentialAttribute;
import com.gpse.basis.domain.Credentials.CredentialAttributeService;
import com.gpse.basis.domain.Credentials.CredentialService;
import com.gpse.basis.domain.Door.DoorService;
import com.gpse.basis.domain.Room.RoomService;
import com.gpse.basis.domain.RoomGroup.RoomGroupService;
import com.gpse.basis.domain.TodoItem.TodoItemService;
import com.gpse.basis.domain.Users.Users;
import com.gpse.basis.domain.Users.UsersService;
import com.gpse.basis.web.RoomExistException;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import javax.security.auth.login.CredentialNotFoundException;
import java.util.*;

/**
 * Initialisiert die Datenbank mit Standardwerten.
 */
@Service
public class InitializeDatabase implements InitializingBean {

    private final CredentialService credentialService;
    private final RoomService roomService;

    private final BuildingService buildingService;

    private final FloorService floorService;

    private final DoorService doorService;

    private final CredentialSchemeService credentialSchemeService;
    private final CredentialMappingService credentialMappingService;

    private final CredentialAttributeService credentialAttributeService;

    private final CredentialSchemeAttributeService credentialSchemeAttributeService;

    private final UsersService usersService;

    private final TodoItemService todoService;

    private final RoomGroupService roomGroupService;


    @Autowired
    public InitializeDatabase(final CredentialService credentialService,
                              final CredentialSchemeService credentialSchemeService,
                              final CredentialSchemeAttributeService credentialSchemeAttributeService,
                              final CredentialMappingService credentialMappingService,
                              final UsersService usersService,
                              final CredentialAttributeService credentialAttributeService,
                              final RoomService roomService,
                              final BuildingService buildingService,
                              final FloorService floorService,
                              final DoorService doorService,
                              final TodoItemService todoService,
                              final RoomGroupService roomGroupService) {

        this.credentialService = credentialService;
        this.roomService = roomService;
        this.buildingService = buildingService;
        this.floorService = floorService;
this.roomGroupService = roomGroupService;
        this.doorService = doorService;

        this.credentialSchemeService = credentialSchemeService;

        this.credentialSchemeAttributeService = credentialSchemeAttributeService;

        this.usersService = usersService;
        this.credentialMappingService = credentialMappingService;

        this.credentialAttributeService = credentialAttributeService;
        this.todoService = todoService;

    }

    @Override
    public void afterPropertiesSet() throws RoomExistException, BuildingNameNotFoundException,
            CredentialNotFoundException {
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

        List<CredentialSchemeAttribute> credentialSchemeAttributes3 = new ArrayList<>();

        credentialSchemeAttributes3.add(credentialSchemeAttributeService.create("id", "String", "ID"));

        credentialSchemeAttributes3.add(credentialSchemeAttributeService.create("first_name", "String", "Vorname"));

        credentialSchemeAttributes3.add(credentialSchemeAttributeService.create("last_name", "String", "Nachname"));

        credentialSchemeAttributes3.add(credentialSchemeAttributeService.create("birth_date", "LocalDate", "Geburtsdatum"));

        credentialSchemeAttributes3.add(credentialSchemeAttributeService.create("expiration_date", "LocalDate", "Ablaufdatum"));

        List<CredentialSchemeAttribute> credentialSchemeAttributes4 = new ArrayList<>();

        credentialSchemeAttributes4.add(credentialSchemeAttributeService.create("first_name", "String", "Vorname"));

        credentialSchemeAttributes4.add(credentialSchemeAttributeService.create("last_name", "String", "Nachname"));

        credentialSchemeAttributes4.add(credentialSchemeAttributeService.create("type_of_training", "String", "Trainingstyp"));

        credentialSchemeAttributes4.add(credentialSchemeAttributeService.create("expiration_date", "LocalDate", "Ablaufdatum"));

        CredentialScheme tMemberScheme = credentialSchemeService.createCredentialScheme(1, "T-MEMBER", null, credentialSchemeAttributes);
        CredentialScheme tTrainingScheme = credentialSchemeService.createCredentialScheme(2, "T-TRAINING", null, credentialSchemeAttributes2);
        CredentialScheme uMemberScheme = credentialSchemeService.createCredentialScheme(3, "U-MEMBER", null, credentialSchemeAttributes3);
        CredentialScheme uTrainingScheme = credentialSchemeService.createCredentialScheme(4, "U-TRAINING", null, credentialSchemeAttributes4);

        ArrayList<CredentialAttribute> credentialAttributes1 = new ArrayList<>();
        ArrayList<CredentialAttribute> credentialAttributes2 = new ArrayList<>();
        ArrayList<CredentialAttribute> credentialAttributes3 = new ArrayList<>();
        ArrayList<CredentialAttribute> credentialAttributes4 = new ArrayList<>();
        ArrayList<CredentialAttribute> credentialAttributes5 = new ArrayList<>();

        for (CredentialSchemeAttribute att : credentialSchemeAttributes) {
            credentialAttributes1.add(this.credentialAttributeService.create(att.getName(), null, att.getDataType(), att.getClientRepresentation()));
        }

        for (CredentialSchemeAttribute att : credentialSchemeAttributes) {
            credentialAttributes2.add(this.credentialAttributeService.create(att.getName(), null, att.getDataType(), att.getClientRepresentation()));
        }

        for (CredentialSchemeAttribute att : credentialSchemeAttributes2) {
            if (Objects.equals(att.getName(), "type_of_training")) {
                credentialAttributes3.add(this.credentialAttributeService.create(att.getName(), "Erste Hilfe", att.getDataType(), att.getClientRepresentation()));
                credentialAttributes4.add(this.credentialAttributeService.create(att.getName(), "Hazard Handling", att.getDataType(), att.getClientRepresentation()));
                credentialAttributes5.add(this.credentialAttributeService.create(att.getName(), "Hazard Handling", att.getDataType(), att.getClientRepresentation()));

            } else {
                credentialAttributes3.add(this.credentialAttributeService.create(att.getName(), null, att.getDataType(), att.getClientRepresentation()));
                credentialAttributes4.add(this.credentialAttributeService.create(att.getName(), null, att.getDataType(), att.getClientRepresentation()));
                credentialAttributes5.add(this.credentialAttributeService.create(att.getName(), null, att.getDataType(), att.getClientRepresentation()));
        }
    }

        try {
            credentialMappingService.getMappingListById(1L);
            credentialMappingService.getMappingListById(2L);

        } catch (CredentialMappingNotFoundException e) {
            credentialMappingService.createCredentialMap("Brandschutz");
            credentialMappingService.createCredentialMap("Erste Hilfe");
        }



        final Users user2 = usersService.createUser("user2",

                "Thomas",

                "Müller",

                28382726,

                "password",

                "thm@gmail.com",

                (long) 38991,

                true,

                false,

                false,

                "ADMIN"

        );

        final Users user3 = usersService.createUser("user3",

                "Dieter",

                "Meier",

                92929,

                "hallo1",

                "dm@gmail.com",

                (long) 22222,

                false,

                false,

                true,

                "ADMIN"

        );

        usersService.createUser(user3);
        final Users user01 = usersService.createUser("user01",
                "Max01",
                "Mustermann",
                123456789,
                "$2a$10$WoG5Z4YN9Z37EWyNCkltyeFr6PtrSXSLMeFWOeDUwcanht5CIJgPa",
                "example@gmail.com",
                12345L,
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
                12345L,
                true,
                false,
                false,
                "ADMIN ?"
        );
        usersService.createUser(user02);

        try {
            credentialService.getCredentialById(1L);
        final Users user03 = usersService.createUser("user03",
                "Max03",
                "Mustermann",
                123456789,
                "$2a$10$WoG5Z4YN9Z37EWyNCkltyeFr6PtrSXSLMeFWOeDUwcanht5CIJgPa",
                "example@gmail.com",
                12345L,
                true,
                false,
                true,
                "ADMIN ?", "EDITOR ?"
        );
        usersService.createUser(user03);


        } catch (CredentialNotFoundException e) {
            List<String> requ = new ArrayList<>();
            requ.add("Req1");
            requ.add("Req2");
            credentialService.createNewCredential("T-Erste-Hilfe", "Sie müssen einen Erste-Hilfe Kurs absolviert haben", credentialAttributes3, tTrainingScheme, null);
            credentialService.createNewCredential("T-Hazard-Handling", "Sie müssen ein Gefahrengut-Training absolviert haben", credentialAttributes4, tTrainingScheme, null);
            credentialService.createNewCredential("U-Hazard-Handling", "Sie müssen ein Gefahrengut-Training absolviert haben", credentialAttributes5, uTrainingScheme, null);
            credentialService.createNewCredential("T-MEMBER", "Sie müssen ein Mitarbeiter der Telekom sein", credentialAttributes1, tMemberScheme, requ);
            Credential uMember = credentialService.createNewCredential("U-MEMBER", "Sie müssen ein Mitarbeiter der Universität Bielefeld sein", credentialAttributes2, uMemberScheme, requ);
            credentialService.addRequirement(uMember,"Sie müssen ein Mitarbeiter der Universität Bielefeld sein");
            try {
                usersService.loadUserByUsername("jana");
            } catch (UsernameNotFoundException exception) {
                final Users user = usersService.createUserWithLocation("jana",
                        "Jana",
                        "Mustermann",
                        123456789,
                        "password",
                        "jana@gmail.com",
                        12345L,
                        true,
                        true,
                        true,
                        "Hauptgebäude",
                        "1",
                        "V-233",
                        "ISSUER", "EDITOR","ADMIN");

               usersService.addCredential(user, uMember);
                credentialService.addIssuer(uMember, user);
            }
        }




        //credentialService.createCredential(1L,"U-Example", "This credential is an example");
        //credentialService.createCredential(2L,"T-Example", "This credential is another example");
        //credentialService.createCredential(3L,"ExampleTraining", "This is an example training credential");
        //credentialService.createCredential(4L,"U-Member", "This is an U-Member example");

        try {
            buildingService.getBuildingByName("Citec");
        } catch (Exception e) {
            buildingService.createNewBuilding("Citec", "Musterstraße", "Mustermann");
            buildingService.createNewBuilding("Hauptgebäude", "Musterstraße", "Mustermann");

            floorService.createNewFloor(1L, buildingService.getBuildingByName("Citec").get());
            floorService.createNewFloor(2L, buildingService.getBuildingByName("Citec").get());
            floorService.createNewFloor(1L, buildingService.getBuildingByName("Hauptgebäude").get());
            floorService.createNewFloor(2L, buildingService.getBuildingByName("Hauptgebäude").get());

            roomService.createNewRoom("0.001", floorService.getFloorById(1L).get());
            roomService.createNewRoom("0.002", floorService.getFloorById(1L).get());
            roomService.createNewRoom("0.003", floorService.getFloorById(1L).get());
            roomService.createNewRoom("0.004", floorService.getFloorById(1L).get());


            roomService.createNewRoom("H1", floorService.getFloorById(3L).get());
            roomService.createNewRoom("H2", floorService.getFloorById(3L).get());
            roomService.createNewRoom("H3", floorService.getFloorById(3L).get());
            roomService.createNewRoom("H4", floorService.getFloorById(3L).get());


            roomService.createNewRoom("0.005", floorService.getFloorById(2L).get());
            roomService.createNewRoom("0.006", floorService.getFloorById(2L).get());
            roomService.createNewRoom("0.007", floorService.getFloorById(2L).get());
            roomService.createNewRoom("0.008", floorService.getFloorById(2L).get());

            roomService.createNewRoom("H5", floorService.getFloorById(4L).get());
            roomService.createNewRoom("H6", floorService.getFloorById(4L).get());
            roomService.createNewRoom("H7", floorService.getFloorById(4L).get());
            roomService.createNewRoom("H8", floorService.getFloorById(4L).get());

            List<Credential> list = Arrays.asList(credentialService.getCredentialById(2L).get());

            doorService.createNewDoor("T.100", list);

            roomGroupService.createNewGroup("Labore",buildingService.getBuildingByName("Citec").get());
        }
        final Users user04 = usersService.createUser("user04",
                "Max04",
                "Mustermann",
                123456789,
                "$2a$10$WoG5Z4YN9Z37EWyNCkltyeFr6PtrSXSLMeFWOeDUwcanht5CIJgPa",
                "example@gmail.com",
                12345L,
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
                12345L,
                true,
                true,
                true,
                "ADMIN ?", "ISSUER ?", "EDITOR ?"
        );
        usersService.createUser(user05);
    }
}
