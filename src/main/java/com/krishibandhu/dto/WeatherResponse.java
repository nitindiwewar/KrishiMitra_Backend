package com.krishibandhu.dto;

import java.util.List;

public class WeatherResponse {

    private String city;
    private Double temperature;
    private Integer humidity;
    private String condition;
    private String advisory;

    private Double windSpeed;
    private Integer rainChance;
    private String pressure;
    private Integer uvIndex;

    private List<ForecastDay> weeklyForecast;

    public WeatherResponse() {
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Double getTemperature() {
        return temperature;
    }

    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }

    public Integer getHumidity() {
        return humidity;
    }

    public void setHumidity(Integer humidity) {
        this.humidity = humidity;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public String getAdvisory() {
        return advisory;
    }

    public void setAdvisory(String advisory) {
        this.advisory = advisory;
    }

    public Double getWindSpeed() {
        return windSpeed;
    }

    public void setWindSpeed(Double windSpeed) {
        this.windSpeed = windSpeed;
    }

    public Integer getRainChance() {
        return rainChance;
    }

    public void setRainChance(Integer rainChance) {
        this.rainChance = rainChance;
    }

    public String getPressure() {
        return pressure;
    }

    public void setPressure(String pressure) {
        this.pressure = pressure;
    }

    public Integer getUvIndex() {
        return uvIndex;
    }

    public void setUvIndex(Integer uvIndex) {
        this.uvIndex = uvIndex;
    }

    public List<ForecastDay> getWeeklyForecast() {
        return weeklyForecast;
    }

    public void setWeeklyForecast(
            List<ForecastDay> weeklyForecast) {

        this.weeklyForecast = weeklyForecast;
    }
}