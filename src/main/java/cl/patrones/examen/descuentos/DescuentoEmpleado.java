package cl.patrones.examen.descuentos;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.stereotype.Component;

@Component
public class DescuentoEmpleado implements DescuentoStrategy {

    @Override
    public BigDecimal calcular(String categoria, boolean esEmpleado, LocalDate fecha) {
        if (esEmpleado) {
            return new BigDecimal("0.05");
        }

        return BigDecimal.ZERO;
    }
}