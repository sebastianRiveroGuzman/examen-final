package cl.patrones.examen.descuentos;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;

import org.springframework.stereotype.Component;

@Component
public class DescuentoCompresorLunes implements DescuentoStrategy {

    @Override
    public BigDecimal calcular(String categoria, boolean esEmpleado, LocalDate fecha) {
        if (fecha.getDayOfWeek() == DayOfWeek.MONDAY
                && categoria.equalsIgnoreCase("compresor")) {
            return new BigDecimal("0.06");
        }

        return BigDecimal.ZERO;
    }
}