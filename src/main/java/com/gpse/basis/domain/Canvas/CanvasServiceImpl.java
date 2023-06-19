package com.gpse.basis.domain.Canvas;

import com.gpse.basis.domain.Building.Building;
import com.gpse.basis.domain.Building.Floor.Floor;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class CanvasServiceImpl implements CanvasService {

    private final CanvasRepository repository;

    @Autowired
    public CanvasServiceImpl(CanvasRepository repository) {
        this.repository = repository;
    }

    @Override
    public Canvas createCanvas(String jsonState, Floor floor) {
        Canvas canvas = new Canvas(jsonState, floor);
        return repository.save(canvas);
    }
}
