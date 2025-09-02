package com.reflection.controllers;

import java.util.List;

import com.reflection.models.tomcat.controllers.IRestController;
import com.reflection.response.ResponseEntity;

import jakarta.servlet.http.HttpServletResponse;

public class RestController implements IRestController {

    @Override
    public ResponseEntity<List<Number>> hello() {
        return new ResponseEntity<List<Number>>(HttpServletResponse.SC_OK, List.of(1,2,3,4,5));
    }

    @Override
    public ResponseEntity<String> test() {
        return new ResponseEntity<String>(HttpServletResponse.SC_OK, "Mensajeee");
    }
}
