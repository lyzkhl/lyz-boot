package com.boot;

import org.apache.catalina.*;
import org.apache.catalina.connector.Connector;
import org.apache.catalina.core.StandardContext;
import org.apache.catalina.core.StandardEngine;
import org.apache.catalina.core.StandardHost;
import org.apache.catalina.startup.Tomcat;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import java.util.Map;

public class LyzSpringApplication {




    public static void run(Class<?> configClazz){
        // 创建spring容器
        AnnotationConfigWebApplicationContext applicationContext = new AnnotationConfigWebApplicationContext();
        applicationContext.register(configClazz);
        applicationContext.refresh();

        // 启动tomcat,jetty,或者 undertow
        //startTomcat(applicationContext);//写死了，只能启动tomcat
        WebServer webServer = getWebServer(applicationContext);
        webServer.start();

    }

    // 方法1 ； 推荐
    // 启动tomcat 或者 undertow;活的，推荐
    private static WebServer getWebServer(WebApplicationContext applicationContext) {
        Map<String,WebServer> webServers = applicationContext.getBeansOfType(WebServer.class);
        if(webServers.isEmpty()){
            throw new NullPointerException("没有依赖");
        }
        if(webServers.size() > 1){
            throw new IllegalArgumentException("依赖大于1个");
        }
        // 返回唯一一个
        return webServers.values().stream().findFirst().get();
    }

    // 方法2 ； 不推荐
    // 如果启动jetty，tomcat需要关闭
    // 启动tomcat;写死了，不推荐
    /*
//    private static void startTomcat(WebApplicationContext applicationContext) {
//        Tomcat tomcat = new Tomcat();
//        Server server = tomcat.getServer();
//        Service service = server.findService("Tomcat");
//        Connector connector = new Connector();
//        connector.setPort(8081);
//        Engine engine = new StandardEngine();
//        engine.setDefaultHost("localhost");
//        Host host = new StandardHost();
//        host.setName("localhost");
//        String contextPath = "";
//        Context context = new StandardContext();
//        context.setPath(contextPath);
//        context.addLifecycleListener(new Tomcat.FixContextListener());
//        host.addChild(context);
//        engine.addChild(host);
//        service.setContainer(engine);
//        service.addConnector(connector);
//
//
//        // 以上是利用tomcat接收请求；下面两行代码是利用dispatcher处理请求；spring mvc的组件
//        tomcat.addServlet(contextPath,"dispatcher",new DispatcherServlet(applicationContext));
//        context.addServletMappingDecoded("/*","dispatcher");
//
//        try {
//            tomcat.start(); // 启动tomcat
//        } catch (LifecycleException e) {
//            e.printStackTrace();
//        }
//
//
//    }


     */
}
