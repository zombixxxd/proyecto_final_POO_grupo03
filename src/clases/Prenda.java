
package clases;

public abstract class Prenda implements ICalculable {

    protected String codigo;
    protected String nombre;
    protected String tipo; // Polo, Jean, Casaca
    protected String telaPrincipal;
    protected double consumoS;
    protected double consumoM;
    protected double consumoL;
    protected double consumoXL;
    protected double costoMetroTela;
    protected double costoCostura;
    protected double tiempoConfeccion; // en minutos
    protected double precioVenta;
    protected String estado; // Activo, Descontinuado

    public Prenda(String codigo, String nombre, String tipo, String telaPrincipal,
            double consumoS, double consumoM, double consumoL, double consumoXL,
            double costoMetroTela, double costoCostura, double tiempoConfeccion,
            double precioVenta, String estado) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.tipo = tipo;
        this.telaPrincipal = telaPrincipal;
        this.consumoS = consumoS;
        this.consumoM = consumoM;
        this.consumoL = consumoL;
        this.consumoXL = consumoXL;
        this.costoMetroTela = costoMetroTela;
        this.costoCostura = costoCostura;
        this.tiempoConfeccion = tiempoConfeccion;
        this.precioVenta = precioVenta;
        this.estado = estado;
    }

    public double getConsumoPorTalla(String talla) {
        if (talla.equalsIgnoreCase("S")) {
            return consumoS;
        } else if (talla.equalsIgnoreCase("M")) {
            return consumoM;
        } else if (talla.equalsIgnoreCase("L")) {
            return consumoL;
        } else {
            return consumoXL;
        }
    }

    // Metodo abstracto obligatorio implementado por cada subclase (Polimorfismo)
    @Override
    public abstract double calcularCostoProduccion();

    // Sobrecarga de metodo para calcular costo segun una talla especifica (Semana 07)
    public double calcularCostoProduccion(String talla) {
        double diferenciaTela = (getConsumoPorTalla(talla) - consumoM) * costoMetroTela;
        return calcularCostoProduccion() + diferenciaTela;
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

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getTelaPrincipal() {
        return telaPrincipal;
    }

    public void setTelaPrincipal(String telaPrincipal) {
        this.telaPrincipal = telaPrincipal;
    }

    public double getConsumoS() {
        return consumoS;
    }

    public void setConsumoS(double consumoS) {
        this.consumoS = consumoS;
    }

    public double getConsumoM() {
        return consumoM;
    }

    public void setConsumoM(double consumoM) {
        this.consumoM = consumoM;
    }

    public double getConsumoL() {
        return consumoL;
    }

    public void setConsumoL(double consumoL) {
        this.consumoL = consumoL;
    }

    public double getConsumoXL() {
        return consumoXL;
    }

    public void setConsumoXL(double consumoXL) {
        this.consumoXL = consumoXL;
    }

    public double getCostoMetroTela() {
        return costoMetroTela;
    }

    public void setCostoMetroTela(double costoMetroTela) {
        this.costoMetroTela = costoMetroTela;
    }

    public double getCostoCostura() {
        return costoCostura;
    }

    public void setCostoCostura(double costoCostura) {
        this.costoCostura = costoCostura;
    }

    public double getTiempoConfeccion() {
        return tiempoConfeccion;
    }

    public void setTiempoConfeccion(double tiempoConfeccion) {
        this.tiempoConfeccion = tiempoConfeccion;
    }

    public double getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(double precioVenta) {
        this.precioVenta = precioVenta;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public boolean estaActivo() {
        return estado.equalsIgnoreCase("Activo");
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " (" + tipo + ")";
    }
}

