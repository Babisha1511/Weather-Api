package com.weather.api.service;

import com.weather.api.entity.WeatherData;
import com.weather.api.dto.MonthlyStatsDTO;

import java.time.LocalDate;
import java.util.List;

public interface WeatherService {

    void loadCSV(String filePath);

    List<WeatherData> getByDate(LocalDate date);

    List<WeatherData> getByMonth(int year, int month);

    List<MonthlyStatsDTO> getMonthlyStats(int year);
}