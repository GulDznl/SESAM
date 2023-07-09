package com.gpse.basis.domain.door;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Exception, wenn eine Tür bereits in der Datenbank existiert.
 */
@ResponseStatus(HttpStatus.BAD_REQUEST)
public class DoorExistException extends RuntimeException  {
    private static final long serialVersionUID = 44L;
}
