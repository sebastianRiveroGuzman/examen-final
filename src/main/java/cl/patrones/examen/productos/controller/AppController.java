package cl.patrones.examen.productos.controller;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.stream.Collectors;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import cl.patrones.examen.descuentos.CalculadoraDescuentos;
import cl.patrones.examen.productos.dto.ProductoConDescuento;
import cl.patrones.examen.productos.service.ProductoService;

@Controller
public class AppController {

	private final ProductoService productoService;
	private final CalculadoraDescuentos calculadoraDescuentos;

	public AppController(
			ProductoService productoService,
			CalculadoraDescuentos calculadoraDescuentos) {

		this.productoService = productoService;
		this.calculadoraDescuentos = calculadoraDescuentos;
	}

	@GetMapping("/")
	String inicio(Model model, Authentication authentication) {

		var productos = productoService.getProductos();

		boolean esEmpleado = authentication != null
				&& authentication.getAuthorities()
				.stream()
				.anyMatch(a -> a.getAuthority().equals("ROLE_EMPLEADO"));

		LocalDate fechaActual = LocalDate.now();

		var productosConDescuento = productos.stream().map(p -> {

			BigDecimal descuento = calculadoraDescuentos.obtenerMayorDescuento(
					p.getNombre(),
					esEmpleado,
					fechaActual
			);

			Long precioLista = p.getPrecioLista();

			Long precioFinal = BigDecimal.valueOf(precioLista)
					.subtract(BigDecimal.valueOf(precioLista).multiply(descuento))
					.longValue();

			return new ProductoConDescuento(
					p.getSku(),
					p.getNombre(),
					p.getImagen(),
					precioLista,
					precioFinal
			);

		}).collect(Collectors.toList());

		model.addAttribute("productos", productosConDescuento);

		return "inicio";
	}
}