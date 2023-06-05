package com.gpse.basis.domain.Building;

import java.io.Serial;

public class BuildingNameNotFoundException extends Exception {
    @Serial
    static final long serialVersionUID = 45L;

    public BuildingNameNotFoundException() {}

    public BuildingNameNotFoundException(String message)
    {
        super(message);
    }

}
