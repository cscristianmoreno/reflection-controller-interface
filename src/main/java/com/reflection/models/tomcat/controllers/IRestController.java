package com.reflection.models.tomcat.controllers;

import com.reflection.annotations.Controller;
import com.reflection.annotations.Path;
import com.reflection.response.ResponseEntity;
import com.reflection.utils.HttpMethod;

@Controller("/api")
public interface IRestController {
    @Path(value = "/rest", contentType = "application/json", method = HttpMethod.GET)
    <T> ResponseEntity<T> hello();

    @Path(value = "/test", contentType = "text/plain", method = HttpMethod.GET)
    <T> ResponseEntity<T> test();
}
