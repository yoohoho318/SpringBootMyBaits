package kopo.poly.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class WeatherDTO {

    private String lat;

    private String lon;
    private double currentTemp;

    private List<WeatherDailyDTO> deilyList;
}
