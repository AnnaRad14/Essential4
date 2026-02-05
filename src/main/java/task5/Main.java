package task5;

public class Main {
    public static void main(String[] args) {

        ConverterTemperature converter = new ConverterTemperature();

        double celsius = 25;

        System.out.println("Кельвіни: " + converter.convertToKelvin(celsius));
        System.out.println("Фаренгейти: " + converter.convertToFahrenheit(celsius));
    }
}

