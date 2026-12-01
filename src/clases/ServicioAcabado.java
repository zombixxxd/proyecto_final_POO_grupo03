package clases;

/**
 * Integrante 3 - RF04
 * Servicio adicional de acabado (estampado, bordado de logo, empaque personalizado).
 */
public class ServicioAcabado {

    private String codigo;
    private String nombre;
    private String descripcion;
    private double precioPorPrenda;

    public ServicioAcabado(String codigo, String nombre, String descripcion, double precioPorPrenda) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precioPorPrenda = precioPorPrenda;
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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecioPorPrenda() {
        return precioPorPrenda;
    }

    public void setPrecioPorPrenda(double precioPorPrenda) {
        this.precioPorPrenda = precioPorPrenda;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " (S/ " + precioPorPrenda + "/prenda)";
    }
}
