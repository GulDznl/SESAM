package com.gpse.basis;

import com.gpse.basis.domain.Building.BuildingNameNotFoundException;
import com.gpse.basis.domain.Building.BuildingService;
import com.gpse.basis.domain.Building.floor.FloorService;
import com.gpse.basis.domain.credentialMapping.CredentialMapping;
import com.gpse.basis.domain.credentialMapping.CredentialMappingService;

import com.gpse.basis.domain.credentialScheme.CredentialScheme;
import com.gpse.basis.domain.credentialScheme.CredentialSchemeAttribute;
import com.gpse.basis.domain.credentialScheme.CredentialSchemeAttributeService;
import com.gpse.basis.domain.credentialScheme.CredentialSchemeService;
import com.gpse.basis.domain.credentials.Credential;
import com.gpse.basis.domain.credentials.CredentialAttribute;
import com.gpse.basis.domain.credentials.CredentialAttributeService;
import com.gpse.basis.domain.credentials.CredentialService;
import com.gpse.basis.domain.door.DoorService;
import com.gpse.basis.domain.room.RoomService;
import com.gpse.basis.domain.roomGroup.RoomGroupService;
import com.gpse.basis.domain.todoItem.TodoItemService;
import com.gpse.basis.domain.corporate_design.CorporateDesignService;
import com.gpse.basis.domain.users.Users;
import com.gpse.basis.domain.users.UsersService;
import com.gpse.basis.domain.room.RoomExistException;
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

    private final CorporateDesignService corporateDesignService;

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
                              final CorporateDesignService corporateDesignService,
                              final TodoItemService todoService,
                              final RoomGroupService roomGroupService) {

        this.credentialService = credentialService;
        this.roomService = roomService;
        this.buildingService = buildingService;
        this.floorService = floorService;
        this.corporateDesignService = corporateDesignService;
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
        try {
            credentialService.getCredentialById(1L);
        } catch (CredentialNotFoundException e) {
            //Erstellt Schemaattribute
            List<CredentialSchemeAttribute> credentialSchemeAttributesUMember = new ArrayList<>();
            List<CredentialSchemeAttribute> credentialSchemeAttributesTMember = new ArrayList<>();


            credentialSchemeAttributesUMember.add(credentialSchemeAttributeService.create("id", "String", "ID"));
            credentialSchemeAttributesUMember.add(credentialSchemeAttributeService.create("first_name", "String", "Vorname"));
            credentialSchemeAttributesUMember.add(credentialSchemeAttributeService.create("last_name", "String", "Nachname"));
            credentialSchemeAttributesUMember.add(credentialSchemeAttributeService.create("birth_date", "LocalDate", "Geburtsdatum"));
            credentialSchemeAttributesUMember.add(credentialSchemeAttributeService.create("expiration_date", "LocalDate", "Ablaufdatum"));
            credentialSchemeAttributesTMember.add(credentialSchemeAttributeService.create("id", "String", "ID"));
            credentialSchemeAttributesTMember.add(credentialSchemeAttributeService.create("first_name", "String", "Vorname"));
            credentialSchemeAttributesTMember.add(credentialSchemeAttributeService.create("last_name", "String", "Nachname"));
            credentialSchemeAttributesTMember.add(credentialSchemeAttributeService.create("birth_date", "LocalDate", "Geburtsdatum"));
            credentialSchemeAttributesTMember.add(credentialSchemeAttributeService.create("expiration_date", "LocalDate", "Ablaufdatum"));

            List<CredentialSchemeAttribute> credentialSchemeAttributesUTraining = new ArrayList<>();
            List<CredentialSchemeAttribute> credentialSchemeAttributesTTraining = new ArrayList<>();

            credentialSchemeAttributesUTraining.add(credentialSchemeAttributeService.create("first_name", "String", "Vorname"));
            credentialSchemeAttributesUTraining.add(credentialSchemeAttributeService.create("last_name", "String", "Nachname"));
            credentialSchemeAttributesUTraining.add(credentialSchemeAttributeService.create("type", "String", "Trainingstyp"));
            credentialSchemeAttributesUTraining.add(credentialSchemeAttributeService.create("expiration_date", "LocalDate", "Ablaufdatum"));
            credentialSchemeAttributesTTraining.add(credentialSchemeAttributeService.create("first_name", "String", "Vorname"));
            credentialSchemeAttributesTTraining.add(credentialSchemeAttributeService.create("last_name", "String", "Nachname"));
            credentialSchemeAttributesTTraining.add(credentialSchemeAttributeService.create("type", "String", "Trainingstyp"));
            credentialSchemeAttributesTTraining.add(credentialSchemeAttributeService.create("expiration_date", "LocalDate", "Ablaufdatum"));


            //Erstellt Credentialattribute
            ArrayList<CredentialAttribute> credentialAttributesUMember = new ArrayList<>();
            ArrayList<CredentialAttribute> credentialAttributesTMember = new ArrayList<>();
            ArrayList<CredentialAttribute> credentialAttributesUErsteHilfe = new ArrayList<>();
            ArrayList<CredentialAttribute> credentialAttributesTErsteHilfe = new ArrayList<>();
            ArrayList<CredentialAttribute> credentialAttributesTHazard = new ArrayList<>();
//
//
            for (CredentialSchemeAttribute att : credentialSchemeAttributesUMember) {
                credentialAttributesTMember.add(this.credentialAttributeService.create(att.getName(), null, att.getDataType(), att.getClientRepresentation()));
                credentialAttributesUMember.add(this.credentialAttributeService.create(att.getName(), null, att.getDataType(), att.getClientRepresentation()));
            }


            for (CredentialSchemeAttribute att : credentialSchemeAttributesTTraining) {
                if (Objects.equals(att.getName(), "type")) {
                    credentialAttributesUErsteHilfe.add(this.credentialAttributeService.create(att.getName(), "Erste Hilfe", att.getDataType(), att.getClientRepresentation()));
                    credentialAttributesTErsteHilfe.add(this.credentialAttributeService.create(att.getName(), "Erste Hilfe", att.getDataType(), att.getClientRepresentation()));
                    credentialAttributesTHazard.add(this.credentialAttributeService.create(att.getName(), "Gefahrgut Training", att.getDataType(), att.getClientRepresentation()));

                } else {
                    credentialAttributesUErsteHilfe.add(this.credentialAttributeService.create(att.getName(), null, att.getDataType(), att.getClientRepresentation()));
                    credentialAttributesTErsteHilfe.add(this.credentialAttributeService.create(att.getName(), null, att.getDataType(), att.getClientRepresentation()));
                    credentialAttributesTHazard.add(this.credentialAttributeService.create(att.getName(), null, att.getDataType(), att.getClientRepresentation()));
                }
            }

            //Erstellt Credential Requirements
            List<String> requErsteHilfe = new ArrayList<>();
            requErsteHilfe.add("Nachweis eines erfolgreich abgeschlossenen Erste-Hilfe Kurses");
            List<String> requMember = new ArrayList<>();
            requMember.add("Nachweis der Identität");
            requMember.add("Eintragung im Personalverzeichnis");
            List<String> requHazard = new ArrayList<>();
            requHazard.add("Nachweis eines abgeschlossenen Trainings mit Gefahrgütern");





            //Für die Endpräsentationen:

            //Für TLab Version:
            CredentialScheme tmember = credentialSchemeService.createCredentialScheme("T-MEMBER", credentialSchemeAttributesTMember, true);
            CredentialScheme ttraining = credentialSchemeService.createCredentialScheme("T-TRAINING", credentialSchemeAttributesTTraining, true);

            CredentialScheme umember = credentialSchemeService.createCredentialScheme("U-MEMBER", credentialSchemeAttributesUMember, false);
            CredentialScheme utraining = credentialSchemeService.createCredentialScheme("U-TRAINING", credentialSchemeAttributesUTraining, false);

            credentialService.createNewCredential("T-Member", "Sie müssen ein Mitarbeiter der Telekom sein", credentialAttributesTMember, tmember, requMember, true);
            Credential tErsteHilfe = credentialService.createNewCredential("T-Erste-Hilfe", "Sie müssen einen Erste-Hilfe Kurs absolviert haben", credentialAttributesTErsteHilfe, ttraining, requErsteHilfe, true);

            credentialService.createNewCredential("U-Member", "Sie müssen ein Mitarbeiter der Universität Bielefeld sein", credentialAttributesUMember, umember, requMember, false);
            Credential uErsteHilfe = credentialService.createNewCredential("U-Erste-Hilfe", "Sie müssen einen Erste-Hilfe Kurs absolviert haben", credentialAttributesUErsteHilfe, utraining, requErsteHilfe, false);

            credentialService.createNewCredential("T-Gefahrguttraining", "Sie müssen ein Training mit Bezug auf Umgang mit Gefahrenstoffen absolviert haben", credentialAttributesTHazard, ttraining, requHazard, true);

            //Für UBI Version:
//        CredentialScheme tmember = credentialSchemeService.createCredentialScheme(1, "T-MEMBER", null, credentialSchemeAttributesMember, false);
//        CredentialScheme ttraining = credentialSchemeService.createCredentialScheme(2, "T-TRAINING", null, credentialSchemeAttributesTraining, false);
//
//        CredentialScheme umember = credentialSchemeService.createCredentialScheme(1, "U-MEMBER", null, credentialSchemeAttributesMember, true);
//        CredentialScheme utraining = credentialSchemeService.createCredentialScheme(2, "U-TRAINING", null, credentialSchemeAttributesTraining, true);
//
//        credentialService.createNewCredential("T-Member", "Sie müssen ein Mitarbeiter der Telekom sein", credentialAttributesTMember, tmember, requMember, false);
//        Credential tErsteHilfe =credentialService.createNewCredential("T-Erste-Hilfe", "Sie müssen einen Erste-Hilfe Kurs absolviert haben", credentialAttributesTErsteHilfe, ttraining, requErsteHilfe, false);
//
//        credentialService.createNewCredential("U-Member", "Sie müssen ein Mitarbeiter der Universität Bielefeld sein", credentialAttributesUMember, umember, requMember, true);
//        Credential uErsteHilfe =credentialService.createNewCredential("U-Erste-Hilfe", "Sie müssen einen Erste-Hilfe Kurs absolviert haben", credentialAttributesUErsteHilfe, utraining, requErsteHilfe, true);
//

            CredentialMapping mapping = credentialMappingService.createCredentialMap("Erste Hilfe");
            List<Credential> inMapping = new ArrayList<>();
            inMapping.add(tErsteHilfe);
            inMapping.add(uErsteHilfe);
            credentialMappingService.changeCredentials(Integer.toString(mapping.getId()), inMapping);
        }


        try {
            usersService.loadUserByUsername("user1");
        } catch (UsernameNotFoundException e) {
            final Users user1 = usersService.createUser("user1",
                    "Max",
                    "Mustermann",
                    123456789,
                    "password",
                    "example@gmail.com",
                    12345L,
                    true,
                    true,
                    true,
                    "ADMIN", "ISSUER", "EDITOR"
            );
        }

        try {
            usersService.loadUserByUsername("user2");
        } catch (UsernameNotFoundException e) {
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
        }


        try {
            usersService.loadUserByUsername("user3");
        } catch (UsernameNotFoundException e) {


            final Users user3 = usersService.createUser("user3",
                    "Dieter",
                    "Meier",
                    92929,
                    "password",
                    "dm@gmail.com",
                    (long) 22222,
                    false,
                    false,
                    true,
                    "ADMIN"
            );
        }


        try {
            usersService.loadUserByUsername("user4");
        } catch (UsernameNotFoundException e) {
            final Users user4 = usersService.createUser("user4",
                    "Anna",
                    "Berger",
                    123456789,
                    "password",
                    "example@gmail.com",
                    12345L,
                    true,
                    false,
                    false,
                    "ADMIN"
            );
        }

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
                    "ISSUER", "EDITOR", "ADMIN");

//                usersService.addCredential(user, tErsteHilfe);
//                credentialService.addIssuer(tErsteHilfe, user);
        }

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

            roomGroupService.createNewGroup("Labore", buildingService.getBuildingByName("Citec").get());

            corporateDesignService.createDesign("GP-SE Gruppe 4.1 GmbH",
                    "Universitätsstraße",
                    "Bielefeld",
                    25,
                    33615,
                    "info@companyname.com",
                    12345L,
                    "SESAM",
                    "#f0c7d7",
                    "#f0518e",
                    "#000000",
                    "src/main/resources/logo/telekomLogo.png");
        }
    }
}
