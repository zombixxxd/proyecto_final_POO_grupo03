package gui;

import clases.DetallePedido;
import clases.Empleado;
import clases.Insumo;
import clases.Pedido;
import clases.Tela;
import gestion.GestionComprobante;
import gestion.GestionEmpleado;
import gestion.GestionInventario;
import gestion.GestionPedido;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import utilitario.Fecha;

public class frmReportes extends javax.swing.JFrame {

private GestionInventario gestionInventario;
    private GestionPedido gestionPedido;
    private GestionComprobante gestionComprobante;
    private GestionEmpleado gestionEmpleado;
    private DefaultTableModel modAlertas, modIngresos, modProduccion, modMerma, modProductividad;

public frmReportes(GestionInventario gestionInventario, GestionPedido gestionPedido,
            GestionComprobante gestionComprobante, GestionEmpleado gestionEmpleado) {
        this.gestionInventario = gestionInventario;
        this.gestionPedido = gestionPedido;
        this.gestionComprobante = gestionComprobante;
        this.gestionEmpleado = gestionEmpleado;
        initComponents();
        modAlertas = new DefaultTableModel(new String[]{"Categoria", "Codigo", "Descripcion", "Stock Actual", "Stock Minimo", "Faltante"}, 0);
        tbAlertas.setModel(modAlertas);
        modIngresos = new DefaultTableModel(new String[]{"Concepto / Tipo", "Ingresos Venta (S/)", "Costo Produccion (S/)", "Margen Estimado (S/)"}, 0);
        tbIngresos.setModel(modIngresos);
        modProduccion = new DefaultTableModel(new String[]{"Pedido", "Fecha", "Modelo", "Color", "Talla", "Cantidad"}, 0);
        tbProduccion.setModel(modProduccion);
        modMerma = new DefaultTableModel(new String[]{"Pedido", "Estado", "Tela Neta (m)", "Merma 5% (m)", "Defectuosas", "Repuestas"}, 0);
        tbMerma.setModel(modMerma);
        modProductividad = new DefaultTableModel(new String[]{"Empleado", "Rol", "Pedidos Vendidos", "Entregados a Tiempo"}, 0);
        tbProductividad.setModel(modProductividad);
        generarTodosLosReportes();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFechas = new javax.swing.JPanel();
        lblDesde = new javax.swing.JLabel();
        txtFechaInicio = new javax.swing.JTextField();
        lblHasta = new javax.swing.JLabel();
        txtFechaFin = new javax.swing.JTextField();
        btnGenerar = new javax.swing.JButton();
        tabsReportes = new javax.swing.JTabbedPane();
        spAlertas = new javax.swing.JScrollPane();
        tbAlertas = new javax.swing.JTable();
        spIngresos = new javax.swing.JScrollPane();
        tbIngresos = new javax.swing.JTable();
        spProduccion = new javax.swing.JScrollPane();
        tbProduccion = new javax.swing.JTable();
        spMerma = new javax.swing.JScrollPane();
        tbMerma = new javax.swing.JTable();
        spProductividad = new javax.swing.JScrollPane();
        tbProductividad = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle(".: Reportes Gerenciales (RF08) :.");
        setPreferredSize(new java.awt.Dimension(920, 520));
        getContentPane().setLayout(new java.awt.BorderLayout(10, 10));

        pnlFechas.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 8));

        lblDesde.setText("Desde (dd/MM/yyyy):");
        pnlFechas.add(lblDesde);

        txtFechaInicio.setText("01/11/2026");
        txtFechaInicio.setColumns(9);
        pnlFechas.add(txtFechaInicio);

        lblHasta.setText("Hasta (dd/MM/yyyy):");
        pnlFechas.add(lblHasta);

        txtFechaFin.setText("31/12/2026");
        txtFechaFin.setColumns(9);
        pnlFechas.add(txtFechaFin);

        btnGenerar.setText("Actualizar Reportes");
        btnGenerar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarActionPerformed(evt);
            }
        });
        pnlFechas.add(btnGenerar);

        getContentPane().add(pnlFechas, java.awt.BorderLayout.NORTH);

        spAlertas.setViewportView(tbAlertas);

        tabsReportes.addTab("1. Alertas Stock Minimo (Int. 1)", spAlertas);

        spIngresos.setViewportView(tbIngresos);

        tabsReportes.addTab("2. Ingresos y Margen (Int. 2)", spIngresos);

        spProduccion.setViewportView(tbProduccion);

        tabsReportes.addTab("3. Produccion (Int. 3)", spProduccion);

        spMerma.setViewportView(tbMerma);

        tabsReportes.addTab("4. Tela, Merma y Defectos (Int. 3)", spMerma);

        spProductividad.setViewportView(tbProductividad);

        tabsReportes.addTab("5. Productividad Personal (Int. 3)", spProductividad);

        getContentPane().add(tabsReportes, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

private void btnGenerarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarActionPerformed
        generarTodosLosReportes();
    }//GEN-LAST:event_btnGenerarActionPerformed

    private void generarTodosLosReportes() {
        Fecha fIni = Fecha.parsear(txtFechaInicio.getText().trim());
        Fecha fFin = Fecha.parsear(txtFechaFin.getText().trim());
        if (fIni == null || fFin == null) {
            JOptionPane.showMessageDialog(this, "Formato de fecha invalido (use dd/MM/yyyy).");
            return;
        }
        cargarAlertasStock();
        cargarIngresosMargen(fIni, fFin);
        cargarProduccion(fIni, fFin);
        cargarMermaYDefectos();
        cargarProductividad();
    }

    private void cargarAlertasStock() {
        modAlertas.setRowCount(0);
        int totalAlertas = 0;
        for (int i = 0; i < gestionInventario.obtenerTotalTelas(); i++) {
            Tela t = gestionInventario.obtenerTelas()[i];
            if (t.estaBajoMinimo()) {
                modAlertas.addRow(new Object[]{"Tela", t.getCodigo(), t.getTipo() + " " + t.getColor(),
                    String.format("%.1f m", t.getMetrosStock()), String.format("%.1f m", t.getStockMinimo()),
                    String.format("%.1f m", t.getStockMinimo() - t.getMetrosStock())});
                totalAlertas++;
            }
        }
        for (int i = 0; i < gestionInventario.obtenerTotalInsumos(); i++) {
            Insumo ins = gestionInventario.obtenerInsumos()[i];
            if (ins.estaBajoMinimo()) {
                modAlertas.addRow(new Object[]{"Insumo", ins.getCodigo(), ins.getNombre(),
                    ins.getStock() + " und", ins.getStockMinimo() + " und", (ins.getStockMinimo() - ins.getStock()) + " und"});
                totalAlertas++;
            }
        }
        modAlertas.addRow(new Object[]{"TOTAL ALERTAS", "-", totalAlertas + " items bajo minimo", "-", "-", "-"});
    }

    private void cargarIngresosMargen(Fecha fIni, Fecha fFin) {
        modIngresos.setRowCount(0);
        double ingPolo = 0, costPolo = 0, ingJean = 0, costJean = 0, ingCasaca = 0, costCasaca = 0;
        double ingServicios = 0, ingPaquetes = 0, costPaquetes = 0;
        for (int i = 0; i < gestionPedido.obtenerTotalPedidos(); i++) {
            Pedido p = gestionPedido.obtenerPedidos()[i];
            if (p.getEstado().equals("Cancelado") || !p.getFechaRegistro().estaEnRango(fIni, fFin)) continue;
            for (int j = 0; j < p.getTotalDetalles(); j++) {
                DetallePedido d = p.getDetalles()[j];
                String tipo = d.getPrenda().getTipo();
                if (tipo.equalsIgnoreCase("Polo")) { ingPolo += d.calcularSubtotalVenta(); costPolo += d.calcularCostoProduccionLinea(); }
                else if (tipo.equalsIgnoreCase("Jean")) { ingJean += d.calcularSubtotalVenta(); costJean += d.calcularCostoProduccionLinea(); }
                else { ingCasaca += d.calcularSubtotalVenta(); costCasaca += d.calcularCostoProduccionLinea(); }
            }
            ingServicios += p.calcularTotalServicios();
            ingPaquetes += p.calcularTotalPaquetes();
            for (int k = 0; k < p.getTotalPaquetes(); k++) costPaquetes += p.getPaquetes()[k].calcularCostoEstimado();
        }
        agregarFilaIngreso("Prendas - Polo", ingPolo, costPolo);
        agregarFilaIngreso("Prendas - Jean", ingJean, costJean);
        agregarFilaIngreso("Prendas - Casaca", ingCasaca, costCasaca);
        agregarFilaIngreso("Servicios de Acabado", ingServicios, ingServicios * 0.40);
        agregarFilaIngreso("Paquetes Promocionales", ingPaquetes, costPaquetes);
        double totIng = ingPolo + ingJean + ingCasaca + ingServicios + ingPaquetes;
        double totCost = costPolo + costJean + costCasaca + (ingServicios * 0.40) + costPaquetes;
        agregarFilaIngreso("TOTAL GENERAL", totIng, totCost);
    }

    private void agregarFilaIngreso(String concepto, double ing, double cost) {
        modIngresos.addRow(new Object[]{concepto, String.format("S/ %.2f", ing), String.format("S/ %.2f", cost), String.format("S/ %.2f", ing - cost)});
    }

    private void cargarProduccion(Fecha fIni, Fecha fFin) {
        modProduccion.setRowCount(0);
        int totalPrendas = 0;
        for (int i = 0; i < gestionPedido.obtenerTotalPedidos(); i++) {
            Pedido p = gestionPedido.obtenerPedidos()[i];
            if (p.getEstado().equals("Cancelado") || !p.getFechaRegistro().estaEnRango(fIni, fFin)) continue;
            for (int j = 0; j < p.getTotalDetalles(); j++) {
                DetallePedido d = p.getDetalles()[j];
                modProduccion.addRow(new Object[]{p.getNumeroPedido(), p.getFechaRegistro().toString(), d.getPrenda().getNombre(), d.getColor(), d.getTalla(), d.getCantidad()});
                totalPrendas += d.getCantidad();
            }
        }
        modProduccion.addRow(new Object[]{"TOTAL", "-", "-", "-", "-", totalPrendas});
    }

    private void cargarMermaYDefectos() {
        modMerma.setRowCount(0);
        double totTela = 0, totMerma = 0;
        int totDef = 0, totRep = 0;
        for (int i = 0; i < gestionPedido.obtenerTotalPedidos(); i++) {
            Pedido p = gestionPedido.obtenerPedidos()[i];
            double tn = p.calcularTelaNetaTotal();
            double tm = p.calcularMermaTotal();
            int def = p.getTotalDefectuosas();
            int rep = p.getTotalRepuestas();
            modMerma.addRow(new Object[]{p.getNumeroPedido(), p.getEstado(), String.format("%.2f", tn), String.format("%.2f", tm), def, rep});
            totTela += tn; totMerma += tm; totDef += def; totRep += rep;
        }
        modMerma.addRow(new Object[]{"TOTAL", "-", String.format("%.2f", totTela), String.format("%.2f", totMerma), totDef, totRep});
    }

    private void cargarProductividad() {
        modProductividad.setRowCount(0);
        int totVendidos = 0, totATiempo = 0;
        for (int i = 0; i < gestionEmpleado.obtenerTotalEmpleados(); i++) {
            Empleado emp = gestionEmpleado.obtenerEmpleados()[i];
            int vendidos = 0, aTiempo = 0;
            for (int j = 0; j < gestionPedido.obtenerTotalPedidos(); j++) {
                Pedido p = gestionPedido.obtenerPedidos()[j];
                if (p.getEjecutivoVentas() != null && p.getEjecutivoVentas().getDni().equals(emp.getDni())) vendidos++;
                if (p.getJefeProduccion() != null && p.getJefeProduccion().getDni().equals(emp.getDni()) && p.fueEntregadoATiempo()) aTiempo++;
            }
            if (emp.getRol().equalsIgnoreCase("Ejecutivo de Ventas") || emp.getRol().equalsIgnoreCase("Jefe de Produccion")) {
                modProductividad.addRow(new Object[]{emp.getNombreCompleto(), emp.getRol(), vendidos, aTiempo});
                totVendidos += vendidos; totATiempo += aTiempo;
            }
        }
        modProductividad.addRow(new Object[]{"TOTAL", "-", totVendidos, totATiempo});
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGenerar;
    private javax.swing.JLabel lblDesde;
    private javax.swing.JLabel lblHasta;
    private javax.swing.JPanel pnlFechas;
    private javax.swing.JScrollPane spAlertas;
    private javax.swing.JScrollPane spIngresos;
    private javax.swing.JScrollPane spMerma;
    private javax.swing.JScrollPane spProduccion;
    private javax.swing.JScrollPane spProductividad;
    private javax.swing.JTabbedPane tabsReportes;
    private javax.swing.JTable tbAlertas;
    private javax.swing.JTable tbIngresos;
    private javax.swing.JTable tbMerma;
    private javax.swing.JTable tbProduccion;
    private javax.swing.JTable tbProductividad;
    private javax.swing.JTextField txtFechaFin;
    private javax.swing.JTextField txtFechaInicio;
    // End of variables declaration//GEN-END:variables
}
