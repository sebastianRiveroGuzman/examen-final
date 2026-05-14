package cl.patrones.examen.descuentos;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface DescuentoStrategy {

    BigDecimal calcular(String categoria, boolean esEmpleado, LocalDate fecha);
}