package clases;

import utilitario.Fecha;

/**
 * Integrante 2 (registro y calculo) e Integrante 3 (flujo de estados e historial)
 * RF05, RF06, RF07, RF08 y RF10
 */
public class Pedido implements IConstantes {

    private static int contadorPedidos = 0;

    private String numeroPedido;
    private Cliente cliente;
    private Empleado ejecutivoVentas;
    private Empleado jefeProduccion;
    private Fecha fechaRegistro;
    private Fecha fechaEntrega;
    private Fecha fechaEntregaReal;
    private boolean esUniformeConLogo;
    private String estado;
    private double adelantoPagado;
    private boolean adelantoDevuelto;

    private DetallePedido[] detalles;
    private int totalDetalles;

    private ServicioAcabado[] servicios;
    private int totalServicios;

    private PaquetePromocional[] paquetes;
    private int totalPaquetes;

    private String[] historial;
    private int totalHistorial;

    public Pedido(Cliente cliente, Empleado ejecutivoVentas, Fecha fechaRegistro,
            Fecha fechaEntrega, boolean esUniformeConLogo) {
        contadorPedidos++;
        this.numeroPedido = String.format("PED-%03d", contadorPedidos);
        this.cliente = cliente;
        this.ejecutivoVentas = ejecutivoVentas;
        this.jefeProduccion = null;
        this.fechaRegistro = fechaRegistro;
        this.fechaEntrega = fechaEntrega;
        this.fechaEntregaReal = null;
        this.esUniformeConLogo = esUniformeConLogo;
        this.estado = "Registrado";
        this.adelantoPagado = 0.0;
        this.adelantoDevuelto = false;

        this.detalles = new DetallePedido[20];
        this.totalDetalles = 0;
        this.servicios = new ServicioAcabado[10];
        this.totalServicios = 0;
        this.paquetes = new PaquetePromocional[10];
        this.totalPaquetes = 0;
        this.historial = new String[30];
        this.totalHistorial = 0;

        agregarHistorial("Registrado el " + fechaRegistro.toString() + " por " + ejecutivoVentas.getNombreCompleto());
    }

    public void agregarDetalle(DetallePedido det) {
        if (totalDetalles < detalles.length) {
            detalles[totalDetalles] = det;
            totalDetalles++;
        }
    }

    public void agregarServicio(ServicioAcabado srv) {
        if (totalServicios < servicios.length) {
            servicios[totalServicios] = srv;
            totalServicios++;
        }
    }

    public void agregarPaquete(PaquetePromocional paq) {
        if (totalPaquetes < paquetes.length) {
            paquetes[totalPaquetes] = paq;
            totalPaquetes++;
        }
    }

    public void agregarHistorial(String evento) {
        if (totalHistorial < historial.length) {
            historial[totalHistorial] = evento;
            totalHistorial++;
        }
    }

    public int getTotalPrendas() {
        int suma = 0;
        for (int i = 0; i < totalDetalles; i++) {
            suma += detalles[i].getCantidad();
        }
        return suma;
    }

    public int getTotalDefectuosas() {
        int suma = 0;
        for (int i = 0; i < totalDetalles; i++) {
            suma += detalles[i].getPrendasDefectuosas();
        }
        return suma;
    }

    public int getTotalRepuestas() {
        int suma = 0;
        for (int i = 0; i < totalDetalles; i++) {
            suma += detalles[i].getPrendasRepuestas();
        }
        return suma;
    }

    public double calcularTelaNetaTotal() {
        double suma = 0;
        for (int i = 0; i < totalDetalles; i++) {
            suma += detalles[i].calcularTelaNeta();
        }
        return suma;
    }

    public double calcularMermaTotal() {
        double suma = 0;
        for (int i = 0; i < totalDetalles; i++) {
            suma += detalles[i].calcularMermaTela();
        }
        return suma;
    }

    public double calcularSubtotalPrendas() {
        double suma = 0;
        for (int i = 0; i < totalDetalles; i++) {
            suma += detalles[i].calcularSubtotalVenta();
        }
        return suma;
    }

    public double calcularDescuentoCliente() {
        return cliente.calcularDescuento(getTotalPrendas(), calcularSubtotalPrendas(), esUniformeConLogo);
    }

    public double calcularTotalServicios() {
        int totalP = getTotalPrendas();
        double suma = 0;
        for (int i = 0; i < totalServicios; i++) {
            suma += servicios[i].getPrecioPorPrenda() * totalP;
        }
        return suma;
    }

    public double calcularTotalPaquetes() {
        double suma = 0;
        for (int i = 0; i < totalPaquetes; i++) {
            suma += paquetes[i].getPrecioPromocional();
        }
        return suma;
    }

    public double calcularBaseImponible() {
        return (calcularSubtotalPrendas() - calcularDescuentoCliente())
                + calcularTotalServicios() + calcularTotalPaquetes();
    }

    public double calcularIGV() {
        return calcularBaseImponible() * IGV;
    }

    public double calcularTotalConIGV() {
        return calcularBaseImponible() + calcularIGV();
    }

    public double calcularAdelantoRequerido() {
        return calcularTotalConIGV() * PORCENTAJE_ADELANTO;
    }

    public double calcularCostoTotalProduccion() {
        double costo = 0;
        for (int i = 0; i < totalDetalles; i++) {
            costo += detalles[i].calcularCostoProduccionLinea();
        }
        for (int i = 0; i < totalPaquetes; i++) {
            costo += paquetes[i].calcularCostoEstimado();
        }
        return costo;
    }

    public boolean estaCerrado() {
        return estado.equals("Entregado") || estado.equals("Cancelado");
    }

    public boolean fueEntregadoATiempo() {
        if (!estado.equals("Entregado") || fechaEntregaReal == null) {
            return false;
        }
        return fechaEntregaReal.aDiasTotales() <= fechaEntrega.aDiasTotales();
    }

    public String getHistorialTexto() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < totalHistorial; i++) {
            sb.append((i + 1)).append(". ").append(historial[i]).append("\n");
        }
        return sb.toString();
    }

    // Getters y Setters
    public String getNumeroPedido() {
        return numeroPedido;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Empleado getEjecutivoVentas() {
        return ejecutivoVentas;
    }

    public Empleado getJefeProduccion() {
        return jefeProduccion;
    }

    public void setJefeProduccion(Empleado jefeProduccion) {
        this.jefeProduccion = jefeProduccion;
    }

    public Fecha getFechaRegistro() {
        return fechaRegistro;
    }

    public Fecha getFechaEntrega() {
        return fechaEntrega;
    }

    public Fecha getFechaEntregaReal() {
        return fechaEntregaReal;
    }

    public void setFechaEntregaReal(Fecha fechaEntregaReal) {
        this.fechaEntregaReal = fechaEntregaReal;
    }

    public boolean isEsUniformeConLogo() {
        return esUniformeConLogo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getAdelantoPagado() {
        return adelantoPagado;
    }

    public void setAdelantoPagado(double adelantoPagado) {
        this.adelantoPagado = adelantoPagado;
    }

    public boolean isAdelantoDevuelto() {
        return adelantoDevuelto;
    }

    public void setAdelantoDevuelto(boolean adelantoDevuelto) {
        this.adelantoDevuelto = adelantoDevuelto;
    }

    public DetallePedido[] getDetalles() {
        return detalles;
    }

    public int getTotalDetalles() {
        return totalDetalles;
    }

    public ServicioAcabado[] getServicios() {
        return servicios;
    }

    public int getTotalServicios() {
        return totalServicios;
    }

    public PaquetePromocional[] getPaquetes() {
        return paquetes;
    }

    public int getTotalPaquetes() {
        return totalPaquetes;
    }
}
