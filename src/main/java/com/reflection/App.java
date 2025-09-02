package com.reflection;

import java.util.ServiceLoader;

import org.apache.catalina.LifecycleException;

import com.reflection.servlet.ServletInitializer;
import com.reflection.tomcat.TomcatInitializer;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws LifecycleException
    {
        TomcatInitializer tomcatInitializer = new TomcatInitializer();
        tomcatInitializer.initializer(8080);
    }
}
