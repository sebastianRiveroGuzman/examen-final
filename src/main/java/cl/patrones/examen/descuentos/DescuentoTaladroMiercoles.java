package cl.patrones.examen.descuentos;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;

import org.springframework.stereotype.Component;

@Component
public class DescuentoTaladroMiercoles implements DescuentoStrategy {

    @Override
    public BigDecimal calcular(String categoria, boolean esEmpleado, LocalDate fecha) {
        if (fecha.getDayOfWeek() == DayOfWeek.WEDNESDAY
                && categoria.equalsIgnoreCase("taladro")) {
            return new BigDecimal("0.10");
        }

        return BigDecimal.ZERO;
    }
}
