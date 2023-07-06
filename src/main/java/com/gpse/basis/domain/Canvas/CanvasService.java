package com.gpse.basis.domain.Canvas;

import com.gpse.basis.domain.Building.Building;
import com.gpse.basis.domain.Building.Floor.Floor;

public interface CanvasService {

    public Canvas createCanvas(Canvas canvas);

    Canvas getCanvasByFloorId(Long floorId);
}
