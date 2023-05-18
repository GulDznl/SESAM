package com.gpse.basis.domain.Building.Floor;

import com.gpse.basis.domain.Building.Building;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class FloorServiceImpl implements FloorService{

    private final FloorRepository floorRepository;

    @Autowired
    public FloorServiceImpl(final FloorRepository floorRepository) {
        this.floorRepository = floorRepository;
    }

    @Override
    public List<Floor> getFloors() {
        final List<Floor> floors = new ArrayList<>();

        floorRepository.findAll().forEach(floors::add);

        return floors;
    }

    @Override
    public Optional<Floor> getFloorById(Long id) {
        return floorRepository.findById(id);
    }

    @Override
    public Optional<Floor> getFloorByNumber(Long number) {
        return floorRepository.findByNumber(number);
    }

    @Override
    public Floor createNewFloor(Long number, Building building) {
        final Floor floor = new Floor(number, building);

        return floorRepository.save(floor);
    }
}
