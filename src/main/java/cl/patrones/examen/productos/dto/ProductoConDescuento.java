package cl.patrones.examen.productos.dto;

public class ProductoConDescuento {

    private String sku;
    private String nombre;
    private String imagen;
    private Long precioLista;
    private Long precioFinal;

    public ProductoConDescuento(String sku, String nombre, String imagen, Long precioLista, Long precioFinal) {
        this.sku = sku;
        this.nombre = nombre;
        this.imagen = imagen;
        this.precioLista = precioLista;
        this.precioFinal = precioFinal;
    }

    public String getSku() {
        return sku;
    }

    public String getNombre() {
        return nombre;
    }

    public String getImagen() {
        return imagen;
    }

    public Long getPrecioLista() {
        return precioLista;
    }

    public Long getPrecioFinal() {
        return precioFinal;
    }
}