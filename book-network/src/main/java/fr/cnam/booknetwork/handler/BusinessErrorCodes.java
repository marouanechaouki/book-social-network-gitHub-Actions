package fr.cnam.booknetwork.handler;

import lombok.Getter;
import org.springframework.http.HttpStatus;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.FORBIDDEN;

public enum BusinessErrorCodes {
    NO_CODE(0, HttpStatus.NOT_IMPLEMENTED, "NO code"),
    INCORRECT_CURRENT_PASSWORD(300, BAD_REQUEST, "INCORRECT CURRENT PASSWORD"),
    NEW_PASSWORD_DOES_NOT_MATCH(301, BAD_REQUEST, "NEW PASSWORD DOES NOT MATCH"),
    ACCOUNT_LOCKED (302, FORBIDDEN, "USER ACCOUNT IS LOCKED"),
    ACCOUNT_DISABLED(303, FORBIDDEN, "USER ACCOUNT IS DISABLED"),
    BAD_CREDENTIALS(304, FORBIDDEN, "Login and / or password is incorrect"),

    ;
    @Getter
    private final int code;
    @Getter
    private final  String description;
    @Getter
    private final HttpStatus httpStatus;

    BusinessErrorCodes(int code, HttpStatus httpStatus, String description ) {
        this.code = code;
        this.description = description;
        this.httpStatus = httpStatus;
    }
}
