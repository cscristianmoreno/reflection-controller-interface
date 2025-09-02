package com.reflection.controllers;

import com.reflection.models.tomcat.controllers.ISimpleController;

public class SimpleController implements ISimpleController {

    @Override
    public String hello() {
        return "Hi!";
    }
    
}
