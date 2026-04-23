package com.demo.ex5;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BtvnSs14Ex5Application {

    public static void main(String[] args) {
        SpringApplication.run(BtvnSs14Ex5Application.class, args);

        MenuConsole menu = new MenuConsole();
        menu.start();
    }

}
