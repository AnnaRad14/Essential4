package task5;

public class ConverterTemperature {

    public double convertToKelvin(double celsius) {
        return celsius + 273.15;
    }

    public double convertToFahrenheit(double celsius) {
        return celsius * 9 / 5 + 32;
    }
}

