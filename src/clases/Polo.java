package clases;


public class Polo extends Prenda {

    public Polo(String codigo, String nombre, String telaPrincipal,
            double consumoS, double consumoM, double consumoL, double consumoXL,
            double costoMetroTela, double costoCostura, double tiempoConfeccion,
            double precioVenta, String estado) {
        super(codigo, nombre, "Polo", telaPrincipal, consumoS, consumoM, consumoL, consumoXL,
                costoMetroTela, costoCostura, tiempoConfeccion, precioVenta, estado);
    }

    @Override
    public double calcularCostoProduccion() {
        double costoTela = consumoM * costoMetroTela;
        return costoTela + costoCostura;
    }
}
