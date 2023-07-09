package com.gpse.basis.domain.corporate_design;

import java.io.Serial;

public class CorporateDesignNotFoundException extends Exception {

    @Serial
    private static final long serialVersionUID = 464L;

    public CorporateDesignNotFoundException(String message) {
        super(message);
    }
}
