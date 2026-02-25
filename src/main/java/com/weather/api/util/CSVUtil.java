package com.weather.api.util;

import com.weather.api.entity.WeatherData;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class CSVUtil {

    public static List<WeatherData> readWeatherCSV(String fileName) {

        List<WeatherData> weatherList = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");

        try {

            // 🔥 Load file from resources folder
            InputStream inputStream = CSVUtil.class
                    .getClassLoader()
                    .getResourceAsStream(fileName);

            if (inputStream == null) {
                System.out.println("❌ CSV file not found in resources");
                return weatherList;
            }

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(inputStream)
            );

            String line;

            // Skip header row
            br.readLine();

            while ((line = br.readLine()) != null) {

                // 🔥 Split using comma (CSV format)
                String[] data = line.split(",");

                if (data.length < 12) {
                    continue; // skip invalid rows
                }

                WeatherData wd = new WeatherData();

                // 🔥 Extract only date part from "yyyyMMdd-HH:mm"
                String dateTime = data[0].trim();
                String dateOnly = dateTime.split("-")[0];

                wd.setDate(LocalDate.parse(dateOnly, formatter));
                wd.setWeatherCondition(data[1].trim());
                wd.setHumidity(parseDouble(data[6].trim()));
                wd.setPressure(parseDouble(data[8].trim()));
                wd.setTemperature(parseDouble(data[11].trim()));
                wd.setHeatIndex(parseDouble(data[5].trim()));

                weatherList.add(wd);
            }

            br.close();

            System.out.println("✅ Records parsed: " + weatherList.size());

        } catch (Exception e) {
            e.printStackTrace();
        }

        return weatherList;
    }

    private static Double parseDouble(String value) {
        try {
            if (value.equals("-9999")) return null;
            return Double.parseDouble(value);
        } catch (Exception e) {
            return null;
        }
    }
}