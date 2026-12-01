package es.dwes.jllopezalvarez.school.web.controllers;
import es.dwes.jllopezalvarez.school.common.services.TestService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Controller
public class HomeController {

    private static final Logger log = LoggerFactory.getLogger(HomeController.class);

    private final TestService testService;

    public HomeController(TestService testService) {
        this.testService = testService;
    }

    @GetMapping("/")
    public String home(){
        log.info("Estoy en el método home, y son las {}", LocalDateTime.now());
        testService.doConsoleOut();
        return "home";
    }
}
