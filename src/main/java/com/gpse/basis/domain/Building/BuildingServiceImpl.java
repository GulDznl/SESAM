package com.gpse.basis.domain.Building;

import com.gpse.basis.domain.Building.floor.Floor;
import com.gpse.basis.domain.room.Room;
import com.gpse.basis.domain.room_group.RoomGroup;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Implementiert die Methoden von BuildingService.
 */
@Service
public class BuildingServiceImpl implements BuildingService {
    private final BuildingRepository buildingRepository;

    @Autowired
    public BuildingServiceImpl(final BuildingRepository buildingRepository) {
        this.buildingRepository = buildingRepository; }
    @Override
    public List<Floor> getFloors() {
        return Collections.emptyList();
    }

    @Override
    public Optional<Building> getBuildingById(Long id) {
        return buildingRepository.findById(id);
    }

    @Override
    public Optional<Building> getBuildingByName(String name) {
        return Optional.ofNullable(buildingRepository.findByName(name).orElseThrow(
                () -> new UsernameNotFoundException("ExampleUser name " + name + " not found.")));
    }

    @Override
    public Building createNewBuilding(String name, String address, String owner) {
        final Building building = new Building(name, address, owner);
        return buildingRepository.save(building);
    }

    @Override
    public List<Building> getBuildingList() {
        final List<Building> buildings = new ArrayList<>();
        buildingRepository.findAll().forEach(buildings::add);
        return buildings;
    }

    @Override
    public Optional<List<Room>> getRoomsInBuilding(Long id) {
        System.out.println("getRoomBuildingController");
        final Optional<List<Room>> rooms = Optional.of(new ArrayList<>());
        Optional<Building> building = getBuildingById(id);

        if(building.isPresent()) {
            final List<Floor> floorList = building.get().getFloorList();
            for (Floor floor : floorList) {
                rooms.ifPresent(list -> {
                    list.addAll(floor.getRoomList());
                });
            }

        }
        return rooms;

    }

    @Override
    public Optional<List<RoomGroup>> getGroupsInBuilding(Long id) {
        Optional<Building> building = getBuildingById(id);

        return building.map(Building::getGroupList);
    }

    @Override
    public void addGroupToBuilding(Long id, RoomGroup group) {
        Optional<Building> building = getBuildingById(id);

        building.ifPresent(value -> value.addGroup(group));
    }
}

