
package clases;

public class Casaca extends Prenda {

    private double costoForro;
    private double costoAvios;

    public Casaca(String codigo, String nombre, String telaPrincipal,
            double consumoS, double consumoM, double consumoL, double consumoXL,
            double costoMetroTela, double costoCostura, double costoForro, double costoAvios,
            double tiempoConfeccion, double precioVenta, String estado) {
        super(codigo, nombre, "Casaca", telaPrincipal, consumoS, consumoM, consumoL, consumoXL,
                costoMetroTela, costoCostura, tiempoConfeccion, precioVenta, estado);
        this.costoForro = costoForro;
        this.costoAvios = costoAvios;
    }

    public double getCostoForro() {
        return costoForro;
    }

    public void setCostoForro(double costoForro) {
        this.costoForro = costoForro;
    }

    public double getCostoAvios() {
        return costoAvios;
    }

    public void setCostoAvios(double costoAvios) {
        this.costoAvios = costoAvios;
    }

    @Override
    public double calcularCostoProduccion() {
        double costoTela = consumoM * costoMetroTela;
        return costoTela + costoCostura + costoForro + costoAvios;
    }
}

