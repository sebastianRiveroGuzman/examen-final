package cl.patrones.examen.descuentos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class CalculadoraDescuentos {

    private final List<DescuentoStrategy> descuentos;

    public CalculadoraDescuentos(List<DescuentoStrategy> descuentos) {
        this.descuentos = descuentos;
    }

    public BigDecimal obtenerMayorDescuento(
            String categoria,
            boolean esEmpleado,
            LocalDate fecha) {

        return descuentos.stream()
                .map(descuento ->
                        descuento.calcular(
                                categoria,
                                esEmpleado,
                                fecha
                        ))
                .max(BigDecimal::compareTo)
                .orElse(BigDecimal.ZERO);
    }
}