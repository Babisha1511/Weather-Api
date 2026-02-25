package com.weather.api.controller;

import com.weather.api.entity.WeatherData;
import com.weather.api.dto.MonthlyStatsDTO;
import com.weather.api.service.WeatherService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    private final WeatherService service;

    public WeatherController(WeatherService service) {
        this.service = service;
    }

    @PostMapping("/load")
    public String loadData() {
        service.loadCSV("testset.csv");
        return "Data Loaded Successfully";
    }

    @GetMapping("/date")
    public List<WeatherData> getByDate(@RequestParam String date) {
        return service.getByDate(LocalDate.parse(date));
    }

    @GetMapping("/month")
    public List<WeatherData> getByMonth(
            @RequestParam int year,
            @RequestParam int month) {

        return service.getByMonth(year, month);
    }

    @GetMapping("/stats")
    public List<MonthlyStatsDTO> getStats(@RequestParam int year) {
        return service.getMonthlyStats(year);
    }
}