package gestion;

import clases.DetallePedido;
import clases.Empleado;
import clases.IConstantes;
import clases.Insumo;
import clases.Pedido;
import clases.Prenda;
import clases.Tela;
import utilitario.Fecha;

/**
 * Integrante 2 (validacion y registro RF05) e Integrante 3 (flujo operativo RF06)
 * Gestiona el arreglo de pedidos de produccion.
 */
public class GestionPedido implements IConstantes {

    private Pedido[] pedidos;
    private int totalPedidos;
    private GestionInventario gestionInventario;

    public GestionPedido(GestionInventario gestionInventario, GestionCliente gestionCliente,
            GestionEmpleado gestionEmpleado, GestionPrenda gestionPrenda,
            GestionServicioPaquete gestionServicioPaquete) {
        this.pedidos = new Pedido[100];
        this.totalPedidos = 0;
        this.gestionInventario = gestionInventario;

        // Precargar 2 pedidos de ejemplo para demostrar tablero y reportes desde el inicio
        if (gestionCliente.obtenerTotalClientes() >= 2 && gestionEmpleado.obtenerTotalEmpleados() >= 3
                && gestionPrenda.obtenerTotalPrendas() >= 2) {
            Pedido p1 = new Pedido(gestionCliente.obtenerClientes()[1], gestionEmpleado.obtenerEmpleados()[1],
                    new Fecha(10, 11, 2026), new Fecha(25, 11, 2026), false);
            p1.agregarDetalle(new DetallePedido(gestionPrenda.obtenerPrendas()[0], "Negro", "M", 100));
            if (gestionServicioPaquete.obtenerTotalServicios() > 0) {
                p1.agregarServicio(gestionServicioPaquete.obtenerServicios()[0]);
            }
            pedidos[totalPedidos++] = p1;
            confirmarPedido(p1.getNumeroPedido());
            iniciarCorte(p1.getNumeroPedido(), gestionEmpleado.obtenerEmpleados()[2]);
            pasarAConfeccion(p1.getNumeroPedido());
            pasarAAcabado(p1.getNumeroPedido());
            aprobarCalidad(p1.getNumeroPedido());

            Pedido p2 = new Pedido(gestionCliente.obtenerClientes()[2], gestionEmpleado.obtenerEmpleados()[1],
                    new Fecha(18, 11, 2026), new Fecha(30, 11, 2026), true);
            p2.agregarDetalle(new DetallePedido(gestionPrenda.obtenerPrendas()[1], "Azul", "L", 80));
            if (gestionServicioPaquete.obtenerTotalPaquetes() > 0) {
                p2.agregarPaquete(gestionServicioPaquete.obtenerPaquetes()[0]);
            }
            pedidos[totalPedidos++] = p2;
            confirmarPedido(p2.getNumeroPedido());
        }
    }

    public Pedido buscarPorNumero(String numero) {
        for (int i = 0; i < totalPedidos; i++) {
            if (pedidos[i].getNumeroPedido().equalsIgnoreCase(numero)) {
                return pedidos[i];
            }
        }
        return null;
    }

    // Integrante 2 - RF05: Validaciones completas antes de registrar
    public String validarYRegistrarPedido(Pedido pedido) {
        if (totalPedidos == pedidos.length) {
            return "No se pueden registrar mas pedidos (arreglo lleno).";
        }
        if (pedido.getTotalDetalles() == 0) {
            return "Debe agregar al menos una linea de prenda al pedido.";
        }

        // Verificar que ningun modelo este Descontinuado (RF02)
        for (int i = 0; i < pedido.getTotalDetalles(); i++) {
            Prenda pr = pedido.getDetalles()[i].getPrenda();
            if (!pr.estaActivo()) {
                return "El modelo " + pr.getNombre() + " esta Descontinuado y no puede incluirse en nuevos pedidos.";
            }
        }

        // Validacion (d): minimo 50 prendas y plazo minimo de 7 dias
        int totalPrendas = pedido.getTotalPrendas();
        if (totalPrendas < MINIMO_PRENDAS_PEDIDO) {
            return "El pedido tiene " + totalPrendas + " prendas. El minimo permitido es " + MINIMO_PRENDAS_PEDIDO + " prendas.";
        }
        int diasPlazo = pedido.getFechaRegistro().diasHasta(pedido.getFechaEntrega());
        if (diasPlazo < MINIMO_DIAS_ENTREGA) {
            return "La fecha de entrega debe ser de al menos " + MINIMO_DIAS_ENTREGA + " dias desde la fecha de registro.";
        }

        // Validacion (a): tela suficiente (consumo por talla * cantidad + 5% de merma)
        for (int i = 0; i < pedido.getTotalDetalles(); i++) {
            DetallePedido det = pedido.getDetalles()[i];
            String tipoTela = det.getPrenda().getTelaPrincipal();
            String color = det.getColor();
            double requerido = det.calcularTelaTotalConMerma();

            Tela tela = gestionInventario.buscarTelaPorTipoYColor(tipoTela, color);
            if (tela == null) {
                return "No existe stock registrado de " + tipoTela + " color " + color + ".";
            }
            if (tela.getMetrosStock() < requerido) {
                double faltante = requerido - tela.getMetrosStock();
                return String.format("Faltan %.1f m de %s color %s", faltante, tipoTela, color);
            }
        }

        // Validacion (b): stock suficiente de insumos requeridos
        String errorInsumos = validarInsumos(pedido);
        if (!errorInsumos.equals("OK")) {
            return errorInsumos;
        }

        // Validacion (c): capacidad de planta (prendas/dia * dias habiles - pedidos comprometidos)
        int diasHabiles = pedido.getFechaRegistro().diasHabilesHasta(pedido.getFechaEntrega());
        int capacidadTotal = CAPACIDAD_DIARIA_PLANTA * diasHabiles;
        int comprometidas = calcularPrendasComprometidasHasta(pedido.getFechaEntrega());
        int disponible = capacidadTotal - comprometidas;
        if (totalPrendas > disponible) {
            return "Capacidad de planta insuficiente para la fecha solicitada. Disponible: "
                    + Math.max(0, disponible) + " prendas, solicitado: " + totalPrendas + " prendas.";
        }

        // Si pasa todas las validaciones, se registra
        pedidos[totalPedidos] = pedido;
        totalPedidos++;
        return "OK";
    }

    private String validarInsumos(Pedido pedido) {
        int totalPrendas = pedido.getTotalPrendas();
        int cierresNecesarios = 0;
        int botonesNecesarios = 0;

        for (int i = 0; i < pedido.getTotalDetalles(); i++) {
            DetallePedido det = pedido.getDetalles()[i];
            String tipo = det.getPrenda().getTipo();
            if (tipo.equalsIgnoreCase("Jean")) {
                cierresNecesarios += det.getCantidad();
                botonesNecesarios += det.getCantidad();
            } else if (tipo.equalsIgnoreCase("Casaca")) {
                cierresNecesarios += det.getCantidad();
                botonesNecesarios += det.getCantidad() * 2;
            }
        }

        Insumo etiquetas = gestionInventario.buscarInsumoPorNombreContiene("Etiqueta");
        if (etiquetas != null && etiquetas.getStock() < totalPrendas) {
            return "Faltan " + (totalPrendas - etiquetas.getStock()) + " unidades de " + etiquetas.getNombre();
        }
        Insumo hilos = gestionInventario.buscarInsumoPorNombreContiene("Hilo");
        if (hilos != null && hilos.getStock() < totalPrendas) {
            return "Faltan " + (totalPrendas - hilos.getStock()) + " unidades de " + hilos.getNombre();
        }
        if (cierresNecesarios > 0) {
            Insumo cierres = gestionInventario.buscarInsumoPorNombreContiene("Cierre");
            if (cierres != null && cierres.getStock() < cierresNecesarios) {
                return "Faltan " + (cierresNecesarios - cierres.getStock()) + " unidades de " + cierres.getNombre();
            }
        }
        if (botonesNecesarios > 0) {
            Insumo botones = gestionInventario.buscarInsumoPorNombreContiene("Botones");
            if (botones != null && botones.getStock() < botonesNecesarios) {
                return "Faltan " + (botonesNecesarios - botones.getStock()) + " unidades de " + botones.getNombre();
            }
        }
        return "OK";
    }

    private int calcularPrendasComprometidasHasta(Fecha fechaLimite) {
        int suma = 0;
        for (int i = 0; i < totalPedidos; i++) {
            Pedido p = pedidos[i];
            if (!p.estaCerrado() && p.getFechaEntrega().aDiasTotales() <= fechaLimite.aDiasTotales()) {
                suma += p.getTotalPrendas();
            }
        }
        return suma;
    }

    // Integrante 3 - RF06: Flujo operativo del pedido
    public String confirmarPedido(String numero) {
        Pedido p = buscarPorNumero(numero);
        if (p == null) return "Pedido no encontrado.";
        if (p.estaCerrado()) return "Un pedido Entregado o Cancelado no puede modificarse.";
        if (!p.getEstado().equals("Registrado")) return "Solo se puede confirmar un pedido en estado Registrado.";

        double adelanto = p.calcularAdelantoRequerido();
        p.setAdelantoPagado(adelanto);
        p.setEstado("Confirmado");
        p.agregarHistorial(String.format("Confirmado: adelanto del 50%% pagado (S/ %.2f)", adelanto));
        return "OK";
    }

    public String iniciarCorte(String numero, Empleado jefeProduccion) {
        Pedido p = buscarPorNumero(numero);
        if (p == null) return "Pedido no encontrado.";
        if (p.estaCerrado()) return "Un pedido Entregado o Cancelado no puede modificarse.";
        if (!p.getEstado().equals("Confirmado")) return "El pedido debe estar Confirmado para iniciar el corte.";

        // Verificar y descontar tela e insumos del inventario
        for (int i = 0; i < p.getTotalDetalles(); i++) {
            DetallePedido det = p.getDetalles()[i];
            Tela tela = gestionInventario.buscarTelaPorTipoYColor(det.getPrenda().getTelaPrincipal(), det.getColor());
            double metros = det.calcularTelaTotalConMerma();
            if (tela == null || !tela.descontarMetros(metros)) {
                return "Stock insuficiente de tela al momento de iniciar el corte.";
            }
        }

        // Descontar insumos basicos
        int totalP = p.getTotalPrendas();
        Insumo et = gestionInventario.buscarInsumoPorNombreContiene("Etiqueta");
        if (et != null) et.descontarStock(totalP);
        Insumo hi = gestionInventario.buscarInsumoPorNombreContiene("Hilo");
        if (hi != null) hi.descontarStock(totalP);

        p.setJefeProduccion(jefeProduccion);
        p.setEstado("En Corte");
        p.agregarHistorial("En Corte: inventario de tela (+5% merma) e insumos descontado por "
                + (jefeProduccion != null ? jefeProduccion.getNombreCompleto() : "Jefe de Produccion"));
        return "OK";
    }

    public String pasarAConfeccion(String numero) {
        Pedido p = buscarPorNumero(numero);
        if (p == null) return "Pedido no encontrado.";
        if (p.estaCerrado()) return "Un pedido Entregado o Cancelado no puede modificarse.";
        if (!p.getEstado().equals("En Corte")) return "El pedido debe estar En Corte para pasar a Confeccion.";

        p.setEstado("En Confeccion");
        p.agregarHistorial("En Confeccion: prendas enviadas a linea de costura.");
        return "OK";
    }

    public String pasarAAcabado(String numero) {
        Pedido p = buscarPorNumero(numero);
        if (p == null) return "Pedido no encontrado.";
        if (p.estaCerrado()) return "Un pedido Entregado o Cancelado no puede modificarse.";
        if (!p.getEstado().equals("En Confeccion")) return "El pedido debe estar En Confeccion.";

        if (p.getTotalServicios() > 0) {
            p.setEstado("En Acabado");
            p.agregarHistorial("En Acabado: aplicando servicios de estampado/bordado/empaque.");
        } else {
            p.setEstado("Control de Calidad");
            p.agregarHistorial("Control de Calidad: sin servicios de acabado, pasa directo a revision.");
        }
        return "OK";
    }

    public String registrarDefecto(String numero, int indiceDetalle, int cantidadDefectuosa) {
        Pedido p = buscarPorNumero(numero);
        if (p == null) return "Pedido no encontrado.";
        if (p.estaCerrado()) return "Un pedido Entregado o Cancelado no puede modificarse.";
        if (!p.getEstado().equals("En Confeccion") && !p.getEstado().equals("En Acabado")
                && !p.getEstado().equals("Control de Calidad")) {
            return "El control de defectos se registra desde Confeccion, Acabado o Control de Calidad.";
        }
        if (indiceDetalle < 0 || indiceDetalle >= p.getTotalDetalles()) {
            return "Seleccione una linea de detalle valida.";
        }
        DetallePedido det = p.getDetalles()[indiceDetalle];
        if (cantidadDefectuosa <= 0 || cantidadDefectuosa > det.getCantidad()) {
            return "Cantidad defectuosa invalida.";
        }
        det.setPrendasDefectuosas(det.getPrendasDefectuosas() + cantidadDefectuosa);
        p.setEstado("Control de Calidad");
        p.agregarHistorial("Control de Calidad: registradas " + cantidadDefectuosa + " prendas defectuosas en "
                + det.getPrenda().getNombre() + " talla " + det.getTalla() + " (pendiente reposicion).");
        return "OK";
    }

    public String aprobarCalidad(String numero) {
        Pedido p = buscarPorNumero(numero);
        if (p == null) return "Pedido no encontrado.";
        if (p.estaCerrado()) return "Un pedido Entregado o Cancelado no puede modificarse.";
        if (!p.getEstado().equals("En Confeccion") && !p.getEstado().equals("En Acabado")
                && !p.getEstado().equals("Control de Calidad")) {
            return "El pedido aun no llega a etapa de aprobacion de calidad.";
        }
        for (int i = 0; i < p.getTotalDetalles(); i++) {
            DetallePedido det = p.getDetalles()[i];
            if (det.getPrendasDefectuosas() > det.getPrendasRepuestas()) {
                det.setPrendasRepuestas(det.getPrendasDefectuosas());
            }
        }
        p.setEstado("Listo para Despacho");
        p.agregarHistorial("Listo para Despacho: todas las prendas (incluyendo reposiciones) fueron aprobadas.");
        return "OK";
    }

    public String entregarPedido(String numero, Fecha fechaReal) {
        Pedido p = buscarPorNumero(numero);
        if (p == null) return "Pedido no encontrado.";
        if (p.estaCerrado()) return "El pedido ya se encuentra cerrado.";
        if (!p.getEstado().equals("Listo para Despacho")) {
            return "Solo se puede despachar un pedido en estado Listo para Despacho.";
        }
        p.setFechaEntregaReal(fechaReal);
        p.setEstado("Entregado");
        p.agregarHistorial("Entregado el " + fechaReal.toString() + " y comprobante emitido.");
        return "OK";
    }

    public String cancelarPedido(String numero) {
        Pedido p = buscarPorNumero(numero);
        if (p == null) return "Pedido no encontrado.";
        if (p.estaCerrado()) return "Un pedido Entregado o Cancelado no puede modificarse.";

        boolean antesDelCorte = p.getEstado().equals("Registrado") || p.getEstado().equals("Confirmado");
        if (antesDelCorte) {
            p.setAdelantoDevuelto(true);
            p.setEstado("Cancelado");
            p.agregarHistorial("Cancelado antes del corte: se devuelve el adelanto pagado.");
        } else {
            p.setAdelantoDevuelto(false);
            p.setEstado("Cancelado");
            p.agregarHistorial("Cancelado despues del corte: el adelanto queda retenido por la empresa.");
        }
        return "OK";
    }

    public Pedido[] obtenerPedidos() {
        return pedidos;
    }

    public int obtenerTotalPedidos() {
        return totalPedidos;
    }
}
