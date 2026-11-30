package es.jllopezalvarez.dwes.ejercicio05.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
@Builder
public class WeatherForecast {
    private final LocalDate date;
    private final int rainProbability;
    private final int minTemp;
    private final int maxTemp;
    private final int uvLevel;
}
