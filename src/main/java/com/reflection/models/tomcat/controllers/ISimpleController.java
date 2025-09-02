package com.reflection.models.tomcat.controllers;

import com.reflection.annotations.Controller;
import com.reflection.annotations.Path;
import com.reflection.utils.HttpMethod;

@Controller("/simple")
public interface ISimpleController {
    @Path(value = "/hello", contentType = "application/json", method = HttpMethod.GET)
    String hello();    
}
