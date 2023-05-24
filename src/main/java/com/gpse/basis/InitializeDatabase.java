package com.gpse.basis;

import com.gpse.basis.*;
import com.gpse.basis.domain.Building.Building;
import com.gpse.basis.domain.Building.BuildingService;
import com.gpse.basis.domain.Building.Floor.Floor;
import com.gpse.basis.domain.Building.Floor.FloorService;
import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.domain.Credentials.CredentialService;
import com.gpse.basis.domain.Room.RoomService;
import com.gpse.basis.web.RoomExistException;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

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
    public void afterPropertiesSet() throws RoomExistException {

        credentialService.createCredential(1L,"U-Example", "This credential is an example");
        credentialService.createCredential(2L,"T-Example", "This credential is another example");
        credentialService.createCredential(3L,"ExampleTraining", "This is an example training credential");
        credentialService.createCredential(4L,"U-Member", "This is an U-Member example");
        buildingService.createNewBuilding("Citec", "Musterstraße", "Mustermann");
        buildingService.createNewBuilding("Hauptgebäude", "Musterstraße", "Mustermann");
        floorService.createNewFloor(1L, buildingService.getBuildingByName("Citec").get());
        floorService.createNewFloor(2L, buildingService.getBuildingByName("Citec").get());
        floorService.createNewFloor(1L, buildingService.getBuildingByName("Hauptgebäude").get());
        floorService.createNewFloor(2L, buildingService.getBuildingByName("Hauptgebäude").get());

        roomService.createNewRoom(1L, floorService.getFloorById(1L).get());
        roomService.createNewRoom(2L, floorService.getFloorById(1L).get());
        roomService.createNewRoom(3L, floorService.getFloorById(2L).get());
        roomService.createNewRoom(4L, floorService.getFloorById(2L).get());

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
    }
}
