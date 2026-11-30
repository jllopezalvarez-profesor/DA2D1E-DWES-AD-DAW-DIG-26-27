package es.jllopezalvarez.dwes.ejercicio05.services;

import es.jllopezalvarez.dwes.ejercicio05.entities.WeatherForecast;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class WatherForecastServiceImpl implements WeatherForecastService {

    private static Random random = new Random();

    @Override
    public List<WeatherForecast> getNextSevenDays() {
        List<WeatherForecast> forecast = new ArrayList<>();
        LocalDate today = LocalDate.now();
        for (int i = 0; i < 7; i++) {
            LocalDate currentDate = today.plusDays(i);
            int rainProbability = random.nextInt(100 + 1);
            int minTemp = random.nextInt(10 + 1);
            int maxTemp = random.nextInt(10, 20 + 1);
            int uvLevel = random.nextInt(5 + 1);

            forecast.add(WeatherForecast.builder()
                    .date(currentDate)
                    .rainProbability(rainProbability)
                    .minTemp(minTemp)
                    .maxTemp(maxTemp)
                    .uvLevel(uvLevel)
                    .build());
        }

        return forecast;
    }
}
