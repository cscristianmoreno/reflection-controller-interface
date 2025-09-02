package com.reflection.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Optional;

import javax.sound.sampled.Control;

import com.reflection.annotations.Path;
import com.reflection.exceptions.ControllerInterfaceException;
import com.reflection.utils.HttpMethod;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegisterServlet<T> extends HttpServlet {

    private final T instance;
    
    public RegisterServlet(final T instance) {
        this.instance = instance;
    }

    @Override
    public void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            executeServlet(req, res);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void executeServlet(final HttpServletRequest request, HttpServletResponse response) throws Exception {
        Class<?> clazz = instance.getClass();

        Class<?> clazzInterface = clazz.getInterfaces()[0];
        Method[] classMethods = clazz.getDeclaredMethods();
        Method[] interfaceMethods = clazzInterface.getDeclaredMethods();
        List<Method> interfaceMethodList = List.of(interfaceMethods);
        String requestUri = request.getRequestURI();

        Optional<Method> methodOptional = interfaceMethodList.stream().filter((m) -> {
            Path path = m.getDeclaredAnnotation(Path.class);
            String pathValue = path.value();
            return requestUri.contains(pathValue);
        }).findFirst();

        if (!methodOptional.isPresent()) {
            response.getWriter().println("Este controlador no está implementado");
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        }

        Method method = methodOptional.get();
        String requestContentType = request.getContentType();
        Path path = method.getDeclaredAnnotation(Path.class);
        String contentType = path.contentType();
        PrintWriter printWriter = response.getWriter();

        if (requestContentType != null && requestContentType != contentType) {
            response.getWriter().println("El content type no es valido");
            response.setStatus(HttpServletResponse.SC_UNSUPPORTED_MEDIA_TYPE);
            return;
        }

        HttpMethod pathMethod = path.method();
        T result = (T) method.invoke(instance);

        printWriter.print(result);
        response.setContentType("application/json");
        response.setStatus(HttpServletResponse.SC_OK);
        printWriter.flush();
        printWriter.close();
    }
}
