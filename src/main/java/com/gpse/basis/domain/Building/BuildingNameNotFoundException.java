package com.gpse.basis.domain.Building;

public class BuildingNameNotFoundException extends Exception {
    static final long serialVersionUID = 45L;

    public BuildingNameNotFoundException() {}

    public BuildingNameNotFoundException(String message)
    {
        super(message);
    }

}
