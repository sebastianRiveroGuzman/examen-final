package cl.patrones.examen;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import cl.patrones.examen.descuentos.CalculadoraDescuentos;
import cl.patrones.examen.descuentos.DescuentoCompresorLunes;
import cl.patrones.examen.descuentos.DescuentoEmpleado;
import cl.patrones.examen.descuentos.DescuentoEsmerilMartes;
import cl.patrones.examen.descuentos.DescuentoTaladroMiercoles;

@SpringBootTest
class PatronesExamenApplicationTests {

	private CalculadoraDescuentos calculadora;

	@BeforeEach
	void setUp() {

		calculadora = new CalculadoraDescuentos(List.of(
				new DescuentoEmpleado(),
				new DescuentoCompresorLunes(),
				new DescuentoEsmerilMartes(),
				new DescuentoTaladroMiercoles()
		));
	}

	@Test
	void debeAplicarSeisPorcientoACompresorElLunes() {

		BigDecimal resultado = calculadora.obtenerMayorDescuento(
				"Compresor",
				false,
				LocalDate.of(2026, 5, 11)
		);

		assertEquals(new BigDecimal("0.06"), resultado);
	}

	@Test
	void debeAplicarOchoPorcientoAEsmerilElMartes() {

		BigDecimal resultado = calculadora.obtenerMayorDescuento(
				"Esmeril",
				false,
				LocalDate.of(2026, 5, 12)
		);

		assertEquals(new BigDecimal("0.08"), resultado);
	}

	@Test
	void debeAplicarDiezPorcientoATaladroElMiercoles() {

		BigDecimal resultado = calculadora.obtenerMayorDescuento(
				"Taladro",
				false,
				LocalDate.of(2026, 5, 13)
		);

		assertEquals(new BigDecimal("0.10"), resultado);
	}

	@Test
	void debeAplicarCincoPorcientoAEmpleado() {

		BigDecimal resultado = calculadora.obtenerMayorDescuento(
				"Compresor",
				true,
				LocalDate.of(2026, 5, 15)
		);

		assertEquals(new BigDecimal("0.05"), resultado);
	}

	@Test
	void debeRetornarCeroCuandoNoExisteDescuento() {

		BigDecimal resultado = calculadora.obtenerMayorDescuento(
				"Producto",
				false,
				LocalDate.of(2026, 5, 15)
		);

		assertEquals(BigDecimal.ZERO, resultado);
	}

	@Test
	void debeAplicarMayorDescuentoCuandoEmpleadoTienePromocionMayor() {

		BigDecimal resultado = calculadora.obtenerMayorDescuento(
				"Taladro",
				true,
				LocalDate.of(2026, 5, 13)
		);

		assertEquals(new BigDecimal("0.10"), resultado);
	}
}