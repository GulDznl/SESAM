package com.gpse.basis.domain.Building;

import java.io.Serial;

/**
 * Exception wenn ein Gebäudename nicht gefunden wurde.
 */
public class BuildingNameNotFoundException extends Exception {
    @Serial
    static final long serialVersionUID = 45L;

    public BuildingNameNotFoundException() { }

    public BuildingNameNotFoundException(String message) {
        super(message);
    }

}

