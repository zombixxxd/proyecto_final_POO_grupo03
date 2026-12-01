package clases;

import utilitario.Fecha;

public class Comprobante implements IConstantes {

    private static int contadorBoletas = 0;
    private static int contadorFacturas = 0;

    private String numeroComprobante;
    private String tipoComprobante; // Boleta o Factura
    private Pedido pedido;
    private Fecha fechaEmision;
    private String documentoFiscal;
    private String razonSocial;
    private double subtotalPrendas;
    private double descuentoCliente;
    private double totalServicios;
    private double totalPaquetes;
    private double baseImponible;
    private double igv;
    private double total;
    private double adelantoDescontado;
    private double saldoAPagar;

    public Comprobante(String tipoComprobante, Pedido pedido, Fecha fechaEmision,
            String documentoFiscal, String razonSocial) {
        this.tipoComprobante = tipoComprobante;
        if (tipoComprobante.equalsIgnoreCase("Factura")) {
            contadorFacturas++;
            this.numeroComprobante = String.format("FAC-%03d", contadorFacturas);
        } else {
            contadorBoletas++;
            this.numeroComprobante = String.format("BOL-%03d", contadorBoletas);
        }
        this.pedido = pedido;
        this.fechaEmision = fechaEmision;
        this.documentoFiscal = documentoFiscal;
        this.razonSocial = razonSocial;

        this.subtotalPrendas = pedido.calcularSubtotalPrendas();
        this.descuentoCliente = pedido.calcularDescuentoCliente();
        this.totalServicios = pedido.calcularTotalServicios();
        this.totalPaquetes = pedido.calcularTotalPaquetes();
        this.baseImponible = pedido.calcularBaseImponible();
        this.igv = pedido.calcularIGV();
        this.total = pedido.calcularTotalConIGV();
        this.adelantoDescontado = pedido.getAdelantoPagado();
        this.saldoAPagar = this.total - this.adelantoDescontado;
        if (this.saldoAPagar < 0) {
            this.saldoAPagar = 0;
        }
    }

    public String generarDetalleTexto() {
        StringBuilder sb = new StringBuilder();
        sb.append("================================================\n");
        sb.append("        CONFECCIONES TEXTIL GAMARRA S.A.C.      \n");
        sb.append("             La Victoria, Lima - Peru           \n");
        sb.append("================================================\n");
        sb.append("COMPROBANTE : ").append(tipoComprobante.toUpperCase()).append(" Nro. ").append(numeroComprobante).append("\n");
        sb.append("PEDIDO      : ").append(pedido.getNumeroPedido()).append("\n");
        sb.append("FECHA       : ").append(fechaEmision.toString()).append("\n");
        sb.append("CLIENTE     : ").append(razonSocial).append("\n");
        sb.append("DNI / RUC   : ").append(documentoFiscal).append("\n");
        sb.append("TIPO CLIENTE: ").append(pedido.getCliente().getTipoCliente()).append("\n");
        sb.append("------------------------------------------------\n");
        sb.append("DETALLE DE PRENDAS:\n");
        for (int i = 0; i < pedido.getTotalDetalles(); i++) {
            DetallePedido d = pedido.getDetalles()[i];
            sb.append(String.format(" - %s (%s, Talla %s) x %d = S/ %.2f\n",
                    d.getPrenda().getNombre(), d.getColor(), d.getTalla(),
                    d.getCantidad(), d.calcularSubtotalVenta()));
        }
        if (pedido.getTotalServicios() > 0) {
            sb.append("SERVICIOS DE ACABADO:\n");
            for (int i = 0; i < pedido.getTotalServicios(); i++) {
                ServicioAcabado s = pedido.getServicios()[i];
                sb.append(String.format(" - %s (S/ %.2f x %d) = S/ %.2f\n",
                        s.getNombre(), s.getPrecioPorPrenda(), pedido.getTotalPrendas(),
                        s.getPrecioPorPrenda() * pedido.getTotalPrendas()));
            }
        }
        if (pedido.getTotalPaquetes() > 0) {
            sb.append("PAQUETES PROMOCIONALES:\n");
            for (int i = 0; i < pedido.getTotalPaquetes(); i++) {
                PaquetePromocional p = pedido.getPaquetes()[i];
                sb.append(String.format(" - %s = S/ %.2f\n", p.getNombre(), p.getPrecioPromocional()));
            }
        }
        sb.append("------------------------------------------------\n");
        sb.append(String.format("Subtotal Prendas      : S/ %10.2f\n", subtotalPrendas));
        sb.append(String.format("Descuento Cliente     : S/ %10.2f\n", -descuentoCliente));
        sb.append(String.format("Servicios de Acabado  : S/ %10.2f\n", totalServicios));
        sb.append(String.format("Paquetes Promocionales: S/ %10.2f\n", totalPaquetes));
        sb.append(String.format("Base Imponible        : S/ %10.2f\n", baseImponible));
        sb.append(String.format("IGV (18%%)             : S/ %10.2f\n", igv));
        sb.append(String.format("TOTAL COMPROBANTE     : S/ %10.2f\n", total));
        sb.append(String.format("Adelanto Descontado   : S/ %10.2f\n", -adelantoDescontado));
        sb.append("================================================\n");
        sb.append(String.format("SALDO A PAGAR         : S/ %10.2f\n", saldoAPagar));
        sb.append("================================================\n");
        return sb.toString();
    }

    public String getNumeroComprobante() {
        return numeroComprobante;
    }

    public String getTipoComprobante() {
        return tipoComprobante;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public Fecha getFechaEmision() {
        return fechaEmision;
    }

    public String getDocumentoFiscal() {
        return documentoFiscal;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public double getBaseImponible() {
        return baseImponible;
    }

    public double getIgv() {
        return igv;
    }

    public double getTotal() {
        return total;
    }

    public double getAdelantoDescontado() {
        return adelantoDescontado;
    }

    public double getSaldoAPagar() {
        return saldoAPagar;
    }
}
