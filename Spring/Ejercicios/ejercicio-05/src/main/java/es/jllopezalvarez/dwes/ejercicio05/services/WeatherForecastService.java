package es.jllopezalvarez.dwes.ejercicio05.services;

import es.jllopezalvarez.dwes.ejercicio05.entities.WeatherForecast;

import java.util.List;

public interface WeatherForecastService {
    List<WeatherForecast> getNextSevenDays();
}
