package com.boot;

public class JettyWebServer implements WebServer{



    @Override
    public void start() {
        System.out.println("启动Jetty");
    }
}
