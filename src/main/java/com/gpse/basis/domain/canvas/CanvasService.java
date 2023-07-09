package com.gpse.basis.domain.canvas;

public interface CanvasService {

    public Canvas createCanvas(Canvas canvas);

    Canvas getCanvasByFloorId(Long floorId);
}
