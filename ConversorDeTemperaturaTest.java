import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ConversorDeTemperaturaTest {

    @Test
    public void deveConverterCelsiusParaFahrenheitCorretamente() {
        ConversorDeTemperatura conversor = new ConversorDeTemperatura();
        double resultado = conversor.celsiusParaFahrenheit(0.0);
        assertEquals(32.0, resultado, 0.01);
    }

    @Test
    public void deveConverterFahrenheitParaCelsiusCorretamente() {
        ConversorDeTemperatura conversor = new ConversorDeTemperatura();
        double resultado = conversor.fahrenheitParaCelsius(32.0);
        assertEquals(0.0, resultado, 0.01);
    }
}