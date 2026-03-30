package com.boot;

import org.springframework.context.annotation.Condition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.core.type.AnnotatedTypeMetadata;
import org.springframework.util.MultiValueMap;

import java.util.Map;

public class LyzOnClassCondition implements Condition {



    @Override
    public boolean matches(ConditionContext context, AnnotatedTypeMetadata metadata) {
        // 判断
//        String className = "org.apache.catalina.startup.Tomcat";
        Map<String, Object> annotationAttributes = metadata.getAnnotationAttributes(LyzConditionalOnClass.class.getName());
        String className = (String)  annotationAttributes.get("value");
        try {
            Class.forName(className);
            return true;
        } catch (Exception e) {
           return false;
        }

    }
}
