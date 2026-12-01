package clases;

/**
 * Integrante 3 - RF04
 * Paquete promocional compuesto por prendas y servicios existentes con precio cerrado.
 */
public class PaquetePromocional {

    private String codigo;
    private String nombre;
    private Prenda[] prendas;
    private int totalPrendas;
    private ServicioAcabado[] servicios;
    private int totalServicios;
    private double precioPromocional;

    public PaquetePromocional(String codigo, String nombre, double precioPromocional) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioPromocional = precioPromocional;
        this.prendas = new Prenda[10];
        this.totalPrendas = 0;
        this.servicios = new ServicioAcabado[10];
        this.totalServicios = 0;
    }

    public boolean agregarPrenda(Prenda prenda) {
        if (totalPrendas < prendas.length && prenda != null) {
            prendas[totalPrendas] = prenda;
            totalPrendas++;
            return true;
        }
        return false;
    }

    public boolean agregarServicio(ServicioAcabado servicio) {
        if (totalServicios < servicios.length && servicio != null) {
            servicios[totalServicios] = servicio;
            totalServicios++;
            return true;
        }
        return false;
    }

    public String getResumenContenido() {
        String texto = "Prendas: ";
        for (int i = 0; i < totalPrendas; i++) {
            texto += prendas[i].getNombre();
            if (i < totalPrendas - 1) {
                texto += ", ";
            }
        }
        texto += " | Servicios: ";
        for (int i = 0; i < totalServicios; i++) {
            texto += servicios[i].getNombre();
            if (i < totalServicios - 1) {
                texto += ", ";
            }
        }
        return texto;
    }

    public double calcularCostoEstimado() {
        double costo = 0;
        for (int i = 0; i < totalPrendas; i++) {
            costo += prendas[i].calcularCostoProduccion();
        }
        return costo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Prenda[] getPrendas() {
        return prendas;
    }

    public int getTotalPrendas() {
        return totalPrendas;
    }

    public ServicioAcabado[] getServicios() {
        return servicios;
    }

    public int getTotalServicios() {
        return totalServicios;
    }

    public double getPrecioPromocional() {
        return precioPromocional;
    }

    public void setPrecioPromocional(double precioPromocional) {
        this.precioPromocional = precioPromocional;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " (S/ " + precioPromocional + ")";
    }
}
