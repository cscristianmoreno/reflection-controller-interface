package com.reflection.servlet;

import static org.mockito.Mockito.mock;
import static org.mockito.BDDMockito.*;

import java.io.PrintWriter;
import java.lang.reflect.Method;
import org.junit.Test;

import com.reflection.controllers.RestController;
import com.reflection.exceptions.ControllerInterfaceException;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegisterServletTest {
    @Test
    public void testExecuteServlet() throws Exception {

        HttpServletRequest httpServletRequest = mock(HttpServletRequest.class);
        HttpServletResponse httpServletResponse = mock(HttpServletResponse.class);

        PrintWriter printWriter = mock(PrintWriter.class);

        given(httpServletRequest.getRequestURI()).willReturn("/rest");
        given(httpServletRequest.getContentType()).willReturn("application/json");
        given(httpServletRequest.getMethod()).willReturn("GET");
        given(httpServletResponse.getWriter()).willReturn(printWriter);

        given(httpServletResponse.getStatus()).willReturn(200);

        RestController restController = new RestController();
        RegisterServlet<RestController> registerServlet = new RegisterServlet<RestController>(restController);

        registerServlet.executeServlet(httpServletRequest, httpServletResponse);
    }
}
