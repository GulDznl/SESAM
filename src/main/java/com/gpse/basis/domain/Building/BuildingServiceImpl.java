package com.gpse.basis.domain.Building;

import com.gpse.basis.domain.Building.Floor.Floor;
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
}

