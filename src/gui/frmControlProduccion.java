package gui;

import clases.DetallePedido;
import clases.Empleado;
import clases.Pedido;
import gestion.GestionPedido;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class frmControlProduccion extends javax.swing.JFrame {

private GestionPedido gestionPedido;
    private Empleado empleadoActual;
    private DefaultTableModel modDetalles;

public frmControlProduccion(GestionPedido gestionPedido, Empleado empleadoActual) {
        this.gestionPedido = gestionPedido;
        this.empleadoActual = empleadoActual;
        initComponents();
        modDetalles = new DefaultTableModel(new String[]{"Modelo", "Color", "Talla", "Cantidad", "Defectuosas", "Repuestas"}, 0);
        tbDetalles.setModel(modDetalles);
        boolean esVentas = empleadoActual.getRol().equalsIgnoreCase("Ejecutivo de Ventas");
        boolean esProd = empleadoActual.getRol().equalsIgnoreCase("Jefe de Produccion");
        btnConfirmar.setEnabled(esVentas);
        btnCorte.setEnabled(esProd);
        btnConfeccion.setEnabled(esProd);
        btnAcabado.setEnabled(esProd);
        btnAprobar.setEnabled(esProd);
        btnDefecto.setEnabled(esProd);
        cargarPedidos();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlTop = new javax.swing.JPanel();
        lblPed = new javax.swing.JLabel();
        cboPedidos = new javax.swing.JComboBox<>();
        lblEstadoActual = new javax.swing.JLabel();
        pnlCentro = new javax.swing.JPanel();
        spDet = new javax.swing.JScrollPane();
        tbDetalles = new javax.swing.JTable();
        spHist = new javax.swing.JScrollPane();
        txtHistorial = new javax.swing.JTextArea();
        pnlAcciones = new javax.swing.JPanel();
        pnlFila1 = new javax.swing.JPanel();
        btnConfirmar = new javax.swing.JButton();
        btnCorte = new javax.swing.JButton();
        btnConfeccion = new javax.swing.JButton();
        btnAcabado = new javax.swing.JButton();
        btnAprobar = new javax.swing.JButton();
        pnlFila2 = new javax.swing.JPanel();
        lblDef = new javax.swing.JLabel();
        txtDefectuosas = new javax.swing.JTextField();
        btnDefecto = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle(".: Control de Produccion y Estados del Pedido (RF06) :.");
        setPreferredSize(new java.awt.Dimension(880, 560));
        getContentPane().setLayout(new java.awt.BorderLayout(10, 10));

        pnlTop.setBorder(javax.swing.BorderFactory.createTitledBorder("Seleccionar Pedido"));
        pnlTop.setLayout(new java.awt.FlowLayout(0, 10, 8));
        lblPed.setText("Pedido:");
        pnlTop.add(lblPed);
        cboPedidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboPedidosActionPerformed(evt);
            }
        });
        pnlTop.add(cboPedidos);
        lblEstadoActual.setText("Estado: -");
        pnlTop.add(lblEstadoActual);
        getContentPane().add(pnlTop, java.awt.BorderLayout.NORTH);

        pnlCentro.setLayout(new java.awt.GridLayout(2, 1, 8, 8));
        spDet.setBorder(javax.swing.BorderFactory.createTitledBorder("Detalle de Prendas (seleccione fila para registrar defectos)"));
        spDet.setViewportView(tbDetalles);
        pnlCentro.add(spDet);
        spHist.setBorder(javax.swing.BorderFactory.createTitledBorder("Historial de Cambios del Pedido"));
        txtHistorial.setEditable(false);
        spHist.setViewportView(txtHistorial);
        pnlCentro.add(spHist);
        getContentPane().add(pnlCentro, java.awt.BorderLayout.CENTER);

        pnlAcciones.setLayout(new java.awt.GridLayout(2, 1, 5, 5));
        pnlFila1.setLayout(new java.awt.FlowLayout(1, 8, 5));
        btnConfirmar.setText("1. Confirmar (Adelanto 50%)");
        btnConfirmar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmarActionPerformed(evt);
            }
        });
        pnlFila1.add(btnConfirmar);
        btnCorte.setText("2. Iniciar Corte (-Stock)");
        btnCorte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCorteActionPerformed(evt);
            }
        });
        pnlFila1.add(btnCorte);
        btnConfeccion.setText("3. En Confeccion");
        btnConfeccion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfeccionActionPerformed(evt);
            }
        });
        pnlFila1.add(btnConfeccion);
        btnAcabado.setText("4. En Acabado");
        btnAcabado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAcabadoActionPerformed(evt);
            }
        });
        pnlFila1.add(btnAcabado);
        btnAprobar.setText("5. Aprobar Calidad (Listo)");
        btnAprobar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAprobarActionPerformed(evt);
            }
        });
        pnlFila1.add(btnAprobar);
        pnlAcciones.add(pnlFila1);
        pnlFila2.setLayout(new java.awt.FlowLayout(1, 8, 5));
        lblDef.setText("Cant. Defectuosas:");
        pnlFila2.add(lblDef);
        txtDefectuosas.setText("2");
        txtDefectuosas.setColumns(4);
        pnlFila2.add(txtDefectuosas);
        btnDefecto.setText("Registrar Defecto por Talla");
        btnDefecto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDefectoActionPerformed(evt);
            }
        });
        pnlFila2.add(btnDefecto);
        btnCancelar.setText("Cancelar Pedido");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        pnlFila2.add(btnCancelar);
        pnlAcciones.add(pnlFila2);
        getContentPane().add(pnlAcciones, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

private void cboPedidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboPedidosActionPerformed
        mostrarPedidoSeleccionado();
    }//GEN-LAST:event_cboPedidosActionPerformed

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed
        ejecutarAccion("CONFIRMAR");
    }//GEN-LAST:event_btnConfirmarActionPerformed

    private void btnCorteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCorteActionPerformed
        ejecutarAccion("CORTE");
    }//GEN-LAST:event_btnCorteActionPerformed

    private void btnConfeccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfeccionActionPerformed
        ejecutarAccion("CONFECCION");
    }//GEN-LAST:event_btnConfeccionActionPerformed

    private void btnAcabadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAcabadoActionPerformed
        ejecutarAccion("ACABADO");
    }//GEN-LAST:event_btnAcabadoActionPerformed

    private void btnAprobarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAprobarActionPerformed
        ejecutarAccion("APROBAR");
    }//GEN-LAST:event_btnAprobarActionPerformed

    private void btnDefectoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDefectoActionPerformed
        if (cboPedidos.getSelectedItem() == null) return;
        int fila = tbDetalles.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione una fila de la tabla de prendas.");
            return;
        }
        try {
            int cant = Integer.parseInt(txtDefectuosas.getText().trim());
            String res = gestionPedido.registrarDefecto(cboPedidos.getSelectedItem().toString(), fila, cant);
            if (res.equals("OK")) {
                mostrarPedidoSeleccionado();
                JOptionPane.showMessageDialog(this, "Prendas defectuosas registradas para reposicion.");
            } else {
                JOptionPane.showMessageDialog(this, res);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un numero entero valido.");
        }
    }//GEN-LAST:event_btnDefectoActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        ejecutarAccion("CANCELAR");
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void cargarPedidos() {
        cboPedidos.removeAllItems();
        for (int i = 0; i < gestionPedido.obtenerTotalPedidos(); i++) {
            cboPedidos.addItem(gestionPedido.obtenerPedidos()[i].getNumeroPedido());
        }
        mostrarPedidoSeleccionado();
    }

    private void mostrarPedidoSeleccionado() {
        if (cboPedidos.getSelectedItem() == null) return;
        Pedido p = gestionPedido.buscarPorNumero(cboPedidos.getSelectedItem().toString());
        if (p != null) {
            lblEstadoActual.setText("Estado: " + p.getEstado() + " | Cliente: " + p.getCliente().getNombreRazonSocial()
                    + " | Entrega: " + p.getFechaEntrega().toString());
            modDetalles.setRowCount(0);
            for (int i = 0; i < p.getTotalDetalles(); i++) {
                DetallePedido d = p.getDetalles()[i];
                modDetalles.addRow(new Object[]{d.getPrenda().getNombre(), d.getColor(), d.getTalla(),
                    d.getCantidad(), d.getPrendasDefectuosas(), d.getPrendasRepuestas()});
            }
            txtHistorial.setText(p.getHistorialTexto());
        }
    }

    private void ejecutarAccion(String accion) {
        if (cboPedidos.getSelectedItem() == null) return;
        String num = cboPedidos.getSelectedItem().toString();
        String res = "";
        if (accion.equals("CONFIRMAR")) res = gestionPedido.confirmarPedido(num);
        else if (accion.equals("CORTE")) res = gestionPedido.iniciarCorte(num, empleadoActual);
        else if (accion.equals("CONFECCION")) res = gestionPedido.pasarAConfeccion(num);
        else if (accion.equals("ACABADO")) res = gestionPedido.pasarAAcabado(num);
        else if (accion.equals("APROBAR")) res = gestionPedido.aprobarCalidad(num);
        else if (accion.equals("CANCELAR")) res = gestionPedido.cancelarPedido(num);
        if (res.equals("OK")) {
            mostrarPedidoSeleccionado();
            JOptionPane.showMessageDialog(this, "Estado actualizado correctamente.");
        } else {
            JOptionPane.showMessageDialog(this, res, "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel pnlTop;
    private javax.swing.JLabel lblPed;
    private javax.swing.JComboBox<String> cboPedidos;
    private javax.swing.JLabel lblEstadoActual;
    private javax.swing.JPanel pnlCentro;
    private javax.swing.JScrollPane spDet;
    private javax.swing.JTable tbDetalles;
    private javax.swing.JScrollPane spHist;
    private javax.swing.JTextArea txtHistorial;
    private javax.swing.JPanel pnlAcciones;
    private javax.swing.JPanel pnlFila1;
    private javax.swing.JButton btnConfirmar;
    private javax.swing.JButton btnCorte;
    private javax.swing.JButton btnConfeccion;
    private javax.swing.JButton btnAcabado;
    private javax.swing.JButton btnAprobar;
    private javax.swing.JPanel pnlFila2;
    private javax.swing.JLabel lblDef;
    private javax.swing.JTextField txtDefectuosas;
    private javax.swing.JButton btnDefecto;
    private javax.swing.JButton btnCancelar;
    // End of variables declaration//GEN-END:variables
}
