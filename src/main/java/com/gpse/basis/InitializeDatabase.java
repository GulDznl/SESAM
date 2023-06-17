package com.gpse.basis;

import com.gpse.basis.domain.Building.BuildingService;
import com.gpse.basis.domain.Building.Floor.FloorService;
import com.gpse.basis.domain.CredentialMapping.CredentialMappingService;
import com.gpse.basis.domain.CredentialScheme.CredentialSchemeAttribute;
import com.gpse.basis.domain.CredentialScheme.CredentialSchemeAttributeService;
import com.gpse.basis.domain.CredentialScheme.CredentialSchemeService;
import com.gpse.basis.domain.Credentials.CredentialAttribute;
import com.gpse.basis.domain.Credentials.CredentialAttributeService;
import com.gpse.basis.domain.Credentials.CredentialService;
import com.gpse.basis.domain.Room.RoomService;
import com.gpse.basis.domain.RoomGroup.RoomGroupService;
import com.gpse.basis.domain.Users.Users;
import com.gpse.basis.domain.Users.UsersService;
import com.gpse.basis.web.RoomExistException;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class InitializeDatabase implements InitializingBean {

    private final CredentialService credentialService;
    private final RoomService roomService;

    private final BuildingService buildingService;

    private final FloorService floorService;

    private final RoomGroupService roomGroupService;

    private final CredentialSchemeService credentialSchemeService;
    private final CredentialMappingService credentialMappingService;

    private final CredentialAttributeService credentialAttributeService;

    private final CredentialSchemeAttributeService credentialSchemeAttributeService;

    private final UsersService usersService;


    @Autowired
    public InitializeDatabase(final CredentialService credentialService,final CredentialSchemeService credentialSchemeService,
                              final CredentialSchemeAttributeService credentialSchemeAttributeService, final CredentialMappingService credentialMappingService,
                              final UsersService usersService, final CredentialAttributeService credentialAttributeService, final RoomService roomService,
                              final BuildingService buildingService, final FloorService floorService, final RoomGroupService roomGroupService) {

        this.credentialService = credentialService;
        this.roomService = roomService;
        this.buildingService = buildingService;
        this.floorService = floorService;

        this.credentialSchemeService = credentialSchemeService;

        this.credentialSchemeAttributeService = credentialSchemeAttributeService;

        this.usersService = usersService;
        this.credentialMappingService = credentialMappingService;

        this.credentialAttributeService = credentialAttributeService;
        this.roomGroupService = roomGroupService;
    }

    @Override
    public void afterPropertiesSet() throws RoomExistException {


        try {
            usersService.loadUserByUsername("user");
        } catch (UsernameNotFoundException exception) {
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
                    "Admin",
                    "Issuer",
                    "Editor");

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

            credentialSchemeService.createCredentialScheme(1, "T-MEMBER", null, credentialSchemeAttributes);
            credentialSchemeService.createCredentialScheme(2, "T-TRAINING", null, credentialSchemeAttributes2);

            ArrayList<CredentialAttribute> credentialAttributes = new ArrayList<>();

            credentialAttributes.add(this.credentialAttributeService.create("id", null, "String", "ID"));

            credentialAttributes.add(this.credentialAttributeService.create("first_name", null, "String", "Vorname"));

            credentialAttributes.add(this.credentialAttributeService.create("last_name", null, "String", "Nachname"));

            credentialAttributes.add(this.credentialAttributeService.create("birth_date", null, "LocalDate", "Geburtsdatum"));

            credentialAttributes.add(this.credentialAttributeService.create("expiration_date", null, "LocalDate", "Ablaufdatum"));

            ArrayList<CredentialAttribute> credentialAttributes2 = new ArrayList<>();

            credentialAttributes2.add(this.credentialAttributeService.create("first_name", null, "String", "Vorname"));

            credentialAttributes2.add(this.credentialAttributeService.create("last_name", null, "String", "Nachname"));

            credentialAttributes2.add(this.credentialAttributeService.create("type_of_training", "Erste Hilfe", "String", "Trainingstyp"));

            credentialAttributes2.add(this.credentialAttributeService.create("expiration_date", null, "LocalDate", "Ablaufdatum"));

            credentialService.createNewCredential("T-TRAINING", "Sie müssen ein bestimmtes Training absolviert haben", credentialAttributes2);
            credentialService.createNewCredential("T-MEMBER", "Sie müssen ein Mitarbeiter der Telekom sein", credentialAttributes);

            credentialMappingService.createCredentialMap("Brandschutz");
            credentialMappingService.createCredentialMap("Erste Hilfe");

            buildingService.createNewBuilding("Citec", "Musterstraße", "Mustermann");
            buildingService.createNewBuilding("Hauptgebäude", "Musterstraße", "Mustermann");

            floorService.createNewFloor(1L, buildingService.getBuildingByName("Citec").get());
            floorService.createNewFloor(2L, buildingService.getBuildingByName("Citec").get());
            floorService.createNewFloor(1L, buildingService.getBuildingByName("Hauptgebäude").get());
            floorService.createNewFloor(2L, buildingService.getBuildingByName("Hauptgebäude").get());

            roomService.createNewRoom(1L, floorService.getFloorById(1L).get());
            roomService.createNewRoom(3L, floorService.getFloorById(1L).get());
            roomService.createNewRoom(2L, floorService.getFloorById(3L).get());
            roomService.createNewRoom(4L, floorService.getFloorById(4L).get());

            roomGroupService.createNewGroup("Labore",buildingService.getBuildingById(1L).get());

        }





        //credentialService.createCredential(1L,"U-Example", "This credential is an example");
        //credentialService.createCredential(2L,"T-Example", "This credential is another example");
        //credentialService.createCredential(3L,"ExampleTraining", "This is an example training credential");
        //credentialService.createCredential(4L,"U-Member", "This is an U-Member example");



/**
        roomService.createNewRoom(5L, floorService.getFloorById(3L).get());
        roomService.createNewRoom(6L, floorService.getFloorById(3L).get());
        roomService.createNewRoom(7L, floorService.getFloorById(4L).get());
        roomService.createNewRoom(8L, floorService.getFloorById(4L).get());

        roomService.createNewRoom(9L, floorService.getFloorById(1L).get());
        roomService.createNewRoom(10L, floorService.getFloorById(1L).get());
        roomService.createNewRoom(11L, floorService.getFloorById(2L).get());
        roomService.createNewRoom(12L, floorService.getFloorById(2L).get());

        roomService.createNewRoom(13L, floorService.getFloorById(3L).get());
        roomService.createNewRoom(14L, floorService.getFloorById(3L).get());
        roomService.createNewRoom(15L, floorService.getFloorById(4L).get());
        roomService.createNewRoom(16L, floorService.getFloorById(4L).get());

         */
    }
}
