public class ConversorDeTemperatura {

    public double celsiusParaFahrenheit(double celsius) {
        if (celsius < -273.15) {
            throw new IllegalArgumentException("Temperatura abaixo do zero absoluto.");
        }
        return (celsius * 1.8) + 32;
    }

    public double fahrenheitParaCelsius(double fahrenheit) {
        if (fahrenheit < -459.67) {
            throw new IllegalArgumentException("Temperatura abaixo do zero absoluto.");
        }
        return (fahrenheit - 32) / 1.8;
    }
}