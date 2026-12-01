
package clases;


public class Jean extends Prenda {

    private double costoLavado;

    public Jean(String codigo, String nombre, String telaPrincipal,
            double consumoS, double consumoM, double consumoL, double consumoXL,
            double costoMetroTela, double costoCostura, double costoLavado,
            double tiempoConfeccion, double precioVenta, String estado) {
        super(codigo, nombre, "Jean", telaPrincipal, consumoS, consumoM, consumoL, consumoXL,
                costoMetroTela, costoCostura, tiempoConfeccion, precioVenta, estado);
        this.costoLavado = costoLavado;
    }

    public double getCostoLavado() {
        return costoLavado;
    }

    public void setCostoLavado(double costoLavado) {
        this.costoLavado = costoLavado;
    }

    @Override
    public double calcularCostoProduccion() {
        double costoTela = consumoM * costoMetroTela;
        return costoTela + costoCostura + costoLavado;
    }
}

