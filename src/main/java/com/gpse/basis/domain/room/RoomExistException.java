package com.gpse.basis.domain.room;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class RoomExistException extends RuntimeException  {
    private static final long serialVersionUID = 43L;
}
