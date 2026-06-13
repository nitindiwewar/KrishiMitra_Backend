package com.krishibandhu.dto;

public class ForecastDay {

    private String day;
    private Double temp;
    private String condition;
    private Integer rainChance;

    public ForecastDay() {
    }

    public ForecastDay(
            String day,
            Double temp,
            String condition,
            Integer rainChance) {

        this.day = day;
        this.temp = temp;
        this.condition = condition;
        this.rainChance = rainChance;
    }

    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public Double getTemp() {
        return temp;
    }

    public void setTemp(Double temp) {
        this.temp = temp;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public Integer getRainChance() {
        return rainChance;
    }

    public void setRainChance(Integer rainChance) {
        this.rainChance = rainChance;
    }
}