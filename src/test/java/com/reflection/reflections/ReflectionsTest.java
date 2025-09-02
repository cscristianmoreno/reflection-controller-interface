package com.reflection.reflections;

import java.lang.reflect.Method;
import java.util.Map;
import java.util.Set;

import org.junit.Test;
import org.reflections.Reflections;
import org.reflections.Store;
import org.reflections.scanners.Scanners;
import org.reflections.scanners.SubTypesScanner;
import org.reflections.scanners.TypeAnnotationsScanner;
import org.reflections.util.ClasspathHelper;
import org.reflections.util.ConfigurationBuilder;
import org.reflections.util.QueryFunction;

import com.reflection.annotations.Path;
import com.reflection.controllers.RestController;
import com.reflection.models.tomcat.controllers.IRestController;

import static org.reflections.scanners.Scanners.*;

public class ReflectionsTest {
    
    @Test
    public void getAllClasses() {
        Reflections reflections = new Reflections(SubTypes.of(IRestController.class));
        Set<Class<? extends IRestController>> classes = reflections.getSubTypesOf(IRestController.class);
        System.out.println(classes);
    }
}
