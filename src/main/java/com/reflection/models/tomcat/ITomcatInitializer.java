package com.reflection.models.tomcat;

import org.apache.catalina.LifecycleException;

public interface ITomcatInitializer {
    void initializer(int port) throws LifecycleException;
}
