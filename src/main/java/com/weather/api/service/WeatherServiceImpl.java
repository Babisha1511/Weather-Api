package com.weather.api.service;

import com.weather.api.entity.WeatherData;
import com.weather.api.repository.WeatherRepository;
import com.weather.api.dto.MonthlyStatsDTO;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Month;
import java.util.*;
import java.util.stream.Collectors;

import com.weather.api.util.CSVUtil;

@Service
public class WeatherServiceImpl implements WeatherService {

    private final WeatherRepository repository;

    public WeatherServiceImpl(WeatherRepository repository) {
        this.repository = repository;
    }

    @Override
    public void loadCSV(String filePath) {

        System.out.println("===== LOAD CSV STARTED =====");
        System.out.println("File path: " + filePath);

        List<WeatherData> weatherList = CSVUtil.readWeatherCSV(filePath);

        System.out.println("Records read from CSV: " + weatherList.size());

        if (weatherList.isEmpty()) {
            System.out.println("CSV LIST IS EMPTY ❌");
            return;
        }

        repository.saveAll(weatherList);

        System.out.println("Saved records: " + weatherList.size());
        System.out.println("===== LOAD CSV FINISHED =====");
    }
    @Override
    public List<WeatherData> getByDate(LocalDate date) {
        return repository.findByDate(date);
    }

    @Override
    public List<WeatherData> getByMonth(int year, int month) {

        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.withDayOfMonth(start.lengthOfMonth());

        return repository.findByDateBetween(start, end);
    }

    @Override
    public List<MonthlyStatsDTO> getMonthlyStats(int year) {

        List<MonthlyStatsDTO> result = new ArrayList<>();

        for (int m = 1; m <= 12; m++) {

            List<WeatherData> monthlyData = getByMonth(year, m);

            if (monthlyData.isEmpty()) continue;

            List<Double> temps = monthlyData.stream()
                    .map(WeatherData::getTemperature)
                    .sorted()
                    .collect(Collectors.toList());

            Double min = temps.get(0);
            Double max = temps.get(temps.size() - 1);

            Double median;
            int size = temps.size();
            if (size % 2 == 0)
                median = (temps.get(size/2 -1) + temps.get(size/2)) / 2;
            else
                median = temps.get(size/2);

            result.add(new MonthlyStatsDTO(
                    Month.of(m).name(),
                    min,
                    median,
                    max
            ));
        }

        return result;
    }
}