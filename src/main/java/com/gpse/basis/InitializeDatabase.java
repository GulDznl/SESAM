package com.gpse.basis;

import com.gpse.basis.*;
import com.gpse.basis.domain.Building.Building;
import com.gpse.basis.domain.Building.BuildingService;
import com.gpse.basis.domain.Building.Floor.Floor;
import com.gpse.basis.domain.Building.Floor.FloorService;
import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.domain.Credentials.CredentialService;
import com.gpse.basis.domain.Room.RoomService;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class InitializeDatabase implements InitializingBean {

    private final CredentialService credentialService;
    private final RoomService roomService;

    private final BuildingService buildingService;

    private final FloorService floorService;

    @Autowired
    public InitializeDatabase(final CredentialService credentialService, final RoomService roomService,
                              final BuildingService buildingService, final FloorService floorService) {
        this.credentialService = credentialService;
        this.roomService = roomService;
        this.buildingService = buildingService;
        this.floorService = floorService;
    }

    @Override
    public void afterPropertiesSet() {

        credentialService.createCredential(Long.valueOf(1),"U-Example", "This credential is an example");
        credentialService.createCredential(Long.valueOf(2),"T-Example", "This credential is another example");
        credentialService.createCredential(Long.valueOf(3),"ExampleTraining", "This is an example training credential");
        credentialService.createCredential(Long.valueOf(4),"U-Member", "This is an U-Member example");
        buildingService.createNewBuilding("Citec", "Musterstraße", "Mustermann");
        ///floorService.createNewFloor(2, "Citec")
        //Building building = new Building(("Citec"),"musterstraße", "Mustermann");
        //Floor floor = new Floor(Long.valueOf(1), building);
        //roomService.createNewRoom(Long.valueOf(1), floor);
    }
}
