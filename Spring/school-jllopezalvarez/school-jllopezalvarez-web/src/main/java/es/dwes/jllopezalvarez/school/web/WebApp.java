package es.dwes.jllopezalvarez.school.web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(
        scanBasePackages = {
                "es.dwes.jllopezalvarez.school.web",
                "es.dwes.jllopezalvarez.school.common"
        }
)
public class WebApp {

    public static void main(String[] args) {
        SpringApplication.run(WebApp.class, args);
    }

}
