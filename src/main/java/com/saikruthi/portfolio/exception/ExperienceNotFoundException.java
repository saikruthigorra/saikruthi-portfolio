package com.saikruthi.portfolio.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ExperienceNotFoundException extends RuntimeException {

    public ExperienceNotFoundException(Long id) {
        super("Experience not found with id: " + id);
    }
}
