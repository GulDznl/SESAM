package com.gpse.basis.domain.Canvas;

import com.gpse.basis.domain.Building.Building;
import com.gpse.basis.domain.Building.Floor.Floor;
import com.gpse.basis.domain.Building.Floor.FloorService;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

@Service
public class CanvasServiceImpl implements CanvasService {

    private final CanvasRepository repository;
    private  final FloorService floorService;

    @Autowired
    public CanvasServiceImpl(CanvasRepository repository, FloorService floorService) {

        this.repository = repository;
        this.floorService = floorService;
    }

    @Override
    public Canvas createCanvas(Canvas canvas) {

       return repository.save(canvas);
    }

    @Override
    public Canvas getCanvasByFloorId(Long floorId) {
        Optional<Canvas> result = this.repository.findByFloor(floorId);

        if(result.isEmpty()) {
            return new Canvas(null, this.floorService.getFloorById(floorId).get());
        }

        return result.get();
    }

}
