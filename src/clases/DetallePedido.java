package clases;

/**
 * Integrante 2 y 3 - RF05 y RF06
 * Linea de detalle de un pedido por modelo, color, talla y cantidad.
 */
public class DetallePedido implements IConstantes {

    private Prenda prenda;
    private String color;
    private String talla; // S, M, L, XL
    private int cantidad;
    private int prendasDefectuosas;
    private int prendasRepuestas;

    public DetallePedido(Prenda prenda, String color, String talla, int cantidad) {
        this.prenda = prenda;
        this.color = color;
        this.talla = talla;
        this.cantidad = cantidad;
        this.prendasDefectuosas = 0;
        this.prendasRepuestas = 0;
    }

    public double calcularTelaNeta() {
        return prenda.getConsumoPorTalla(talla) * cantidad;
    }

    public double calcularMermaTela() {
        return calcularTelaNeta() * PORCENTAJE_MERMA;
    }

    public double calcularTelaTotalConMerma() {
        return calcularTelaNeta() + calcularMermaTela();
    }

    public double calcularSubtotalVenta() {
        return prenda.getPrecioVenta() * cantidad;
    }

    public double calcularCostoProduccionLinea() {
        return prenda.calcularCostoProduccion(talla) * cantidad;
    }

    public Prenda getPrenda() {
        return prenda;
    }

    public String getColor() {
        return color;
    }

    public String getTalla() {
        return talla;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getPrendasDefectuosas() {
        return prendasDefectuosas;
    }

    public void setPrendasDefectuosas(int prendasDefectuosas) {
        this.prendasDefectuosas = prendasDefectuosas;
    }

    public int getPrendasRepuestas() {
        return prendasRepuestas;
    }

    public void setPrendasRepuestas(int prendasRepuestas) {
        this.prendasRepuestas = prendasRepuestas;
    }
}
