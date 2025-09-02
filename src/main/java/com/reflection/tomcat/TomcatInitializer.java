package com.reflection.tomcat;

import java.io.File;

import org.apache.catalina.LifecycleException;
import org.apache.catalina.Server;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.Server;
import org.apache.catalina.connector.Connector;
import org.apache.catalina.core.StandardService;
import org.apache.catalina.startup.Tomcat;

import com.reflection.models.tomcat.ITomcatInitializer;
import com.reflection.servlet.ServletInitializer;

public class TomcatInitializer implements ITomcatInitializer {

    @Override
    public void initializer(int port) throws LifecycleException {
        Tomcat tomcat = new Tomcat();
        tomcat.setPort(port);
        tomcat.getHost().setAppBase(".");

        String property = System.getProperty("user.dir");
        File file = new File(property);

        tomcat.addWebapp("", file.getAbsolutePath());

        tomcat.getConnector();

        tomcat.start();
        Server server = tomcat.getServer();
        // server.await();
    }
    
}
