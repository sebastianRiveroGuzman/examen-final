package cl.patrones.examen.descuentos;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;

import org.springframework.stereotype.Component;

@Component
public class DescuentoEsmerilMartes implements DescuentoStrategy {

    @Override
    public BigDecimal calcular(String categoria, boolean esEmpleado, LocalDate fecha) {
        if (fecha.getDayOfWeek() == DayOfWeek.TUESDAY
                && categoria.equalsIgnoreCase("esmeril")) {
            return new BigDecimal("0.08");
        }

        return BigDecimal.ZERO;
    }
}