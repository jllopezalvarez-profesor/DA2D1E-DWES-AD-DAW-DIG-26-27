package es.jllopezalvarez.dwes.ejercicio05.controllers;

import es.jllopezalvarez.dwes.ejercicio05.services.WeatherForecastService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("weather")

public class WeatherController {

    private final WeatherForecastService weatherForecastService;

    public WeatherController(WeatherForecastService weatherForecastService) {
        this.weatherForecastService = weatherForecastService;
    }

    @GetMapping("forecast")
    public ModelAndView forecast(){
        ModelAndView modelAndView = new ModelAndView("weather/forecast");
        modelAndView.addObject("forecast", weatherForecastService.getNextSevenDays() );

        return modelAndView;
    }

}
