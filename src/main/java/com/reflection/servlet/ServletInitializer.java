package com.reflection.servlet;

import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.reflections.ReflectionUtils;
import org.reflections.Reflections;
import org.reflections.scanners.MethodParameterNamesScanner;
import org.reflections.scanners.SubTypesScanner;
import org.reflections.util.ClasspathHelper;
import org.reflections.util.ConfigurationBuilder;

import com.reflection.annotations.Controller;
import com.reflection.annotations.Path;
import com.reflection.exceptions.ControllerInterfaceException;
import com.reflection.models.tomcat.controllers.IRestController;

import jakarta.servlet.ServletContainerInitializer;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletSecurityElement;
import jakarta.servlet.ServletRegistration.Dynamic;
import jakarta.servlet.annotation.HandlesTypes;

@HandlesTypes(Controller.class)
public class ServletInitializer implements ServletContainerInitializer {

    @Override
    public void onStartup(Set<Class<?>> classes, ServletContext servletContext) throws ServletException {
        
        for (Class<?> clazz: classes) {
            try {
                registerServlet(clazz, servletContext);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    private <T> void registerServlet(final Class<T> clazz, final ServletContext servletContext) throws Exception {

        Controller controller = clazz.getDeclaredAnnotation(Controller.class);
        Class<?>[] contracts = clazz.getInterfaces();
        Method[] methods = clazz.getDeclaredMethods();

        if (contracts.length > 0) {
            throw new ControllerInterfaceException("Una interface de controlador no puede extender otra interfaz");
        }
        
        String controllerValue = controller.value();

        ConfigurationBuilder configurationBuilder = new ConfigurationBuilder();
        configurationBuilder.setUrls(ClasspathHelper.forPackage(clazz.getPackage().getName()));
        Reflections reflections = new Reflections(configurationBuilder);

        // Get all classes that implement the interface
        Set<Class<? extends T>> classes = reflections.getSubTypesOf(clazz);

        if (classes.size() > 1) {
            throw new ControllerInterfaceException("Una interface de controladordebe estar asociada a una única clase");
        }

        // Register each class in servlet
        for (Class<? extends T> classImplements: classes) {
            T instance = classImplements.getConstructor().newInstance();
            RegisterServlet<T> registerServlet = new RegisterServlet<T>(instance);

            // Register servlet
            Dynamic dynamic = servletContext.addServlet(clazz.getSimpleName(), registerServlet);

            // Map methods to paths
            for (Method method: methods) {
                Path path = method.getDeclaredAnnotation(Path.class);
                String pathValue = path.value();
                String controllerAnnounceRegister = String.format("El controlador %s%s ha sido registrado", controllerValue, pathValue);
                dynamic.addMapping(controllerValue + pathValue);
            }
        }
    }
}
