package com.lyz;


import com.boot.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;


@LyzSpringBootApplication
public class MyApplication {

    public static void main(String[] args) {
        LyzSpringApplication.run(MyApplication.class);
    }

}
