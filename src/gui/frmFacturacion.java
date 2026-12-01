package gui;

import clases.Comprobante;
import clases.Pedido;
import gestion.GestionComprobante;
import gestion.GestionPedido;
import javax.swing.JOptionPane;
import utilitario.Fecha;

public class frmFacturacion extends javax.swing.JFrame {

private GestionPedido gestionPedido;
    private GestionComprobante gestionComprobante;

public frmFacturacion(GestionPedido gestionPedido, GestionComprobante gestionComprobante) {
        this.gestionPedido = gestionPedido;
        this.gestionComprobante = gestionComprobante;
        initComponents();
        cargarPedidosListos();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlForm = new javax.swing.JPanel();
        lblPed = new javax.swing.JLabel();
        cboPedidosListos = new javax.swing.JComboBox<>();
        lblTipo = new javax.swing.JLabel();
        cboTipoComp = new javax.swing.JComboBox<>();
        lblRuc = new javax.swing.JLabel();
        txtRuc = new javax.swing.JTextField();
        lblRazon = new javax.swing.JLabel();
        txtRazonSocial = new javax.swing.JTextField();
        lblFecha = new javax.swing.JLabel();
        txtFechaEmision = new javax.swing.JTextField();
        lblAcc = new javax.swing.JLabel();
        btnEmitir = new javax.swing.JButton();
        spComp = new javax.swing.JScrollPane();
        txtComprobante = new javax.swing.JTextArea();
        pnlSur = new javax.swing.JPanel();
        btnRefrescar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle(".: Facturacion Automatica y Despacho (RF07) :.");
        setPreferredSize(new java.awt.Dimension(740, 540));
        getContentPane().setLayout(new java.awt.BorderLayout(10, 10));

        pnlForm.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del Comprobante"));
        pnlForm.setLayout(new java.awt.GridLayout(3, 4, 6, 6));

        lblPed.setText("Pedido Listo para Despacho:");
        pnlForm.add(lblPed);

        cboPedidosListos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboPedidosListosActionPerformed(evt);
            }
        });
        pnlForm.add(cboPedidosListos);

        lblTipo.setText("Tipo Comprobante:");
        pnlForm.add(lblTipo);

        cboTipoComp.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Boleta", "Factura" }));
        pnlForm.add(cboTipoComp);

        lblRuc.setText("DNI / RUC:");
        pnlForm.add(lblRuc);
        pnlForm.add(txtRuc);

        lblRazon.setText("Nombre / Razon Social:");
        pnlForm.add(lblRazon);
        pnlForm.add(txtRazonSocial);

        lblFecha.setText("Fecha Emision (dd/MM/yyyy):");
        pnlForm.add(lblFecha);

        txtFechaEmision.setText("27/11/2026");
        pnlForm.add(txtFechaEmision);

        lblAcc.setText("Accion:");
        pnlForm.add(lblAcc);

        btnEmitir.setText("Emitir y Despachar");
        btnEmitir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEmitirActionPerformed(evt);
            }
        });
        pnlForm.add(btnEmitir);

        getContentPane().add(pnlForm, java.awt.BorderLayout.NORTH);

        txtComprobante.setEditable(false);
        txtComprobante.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        spComp.setViewportView(txtComprobante);

        getContentPane().add(spComp, java.awt.BorderLayout.CENTER);

        pnlSur.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 10, 5));

        btnRefrescar.setText("Actualizar Lista");
        btnRefrescar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefrescarActionPerformed(evt);
            }
        });
        pnlSur.add(btnRefrescar);

        getContentPane().add(pnlSur, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

private void cboPedidosListosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboPedidosListosActionPerformed
        autocompletarDatosCliente();
    }//GEN-LAST:event_cboPedidosListosActionPerformed

    private void btnEmitirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEmitirActionPerformed
        if (cboPedidosListos.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "No hay pedidos en estado Listo para Despacho.");
            return;
        }
        String num = cboPedidosListos.getSelectedItem().toString();
        Pedido p = gestionPedido.buscarPorNumero(num);
        String tipo = cboTipoComp.getSelectedItem().toString();
        String doc = txtRuc.getText().trim();
        String razon = txtRazonSocial.getText().trim();
        Fecha fecha = Fecha.parsear(txtFechaEmision.getText().trim());
        if (fecha == null) {
            JOptionPane.showMessageDialog(this, "Fecha invalida (use dd/MM/yyyy).");
            return;
        }
        if (tipo.equals("Factura")) {
            if (doc.length() != 11 || razon.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Para emitir Factura es obligatorio ingresar un RUC de 11 digitos y la Razon Social.");
                return;
            }
        } else if (doc.isEmpty() || razon.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese documento y nombre del cliente.");
            return;
        }
        String resEntrega = gestionPedido.entregarPedido(num, fecha);
        if (!resEntrega.equals("OK")) {
            JOptionPane.showMessageDialog(this, resEntrega);
            return;
        }
        Comprobante comp = gestionComprobante.emitirComprobante(tipo, p, fecha, doc, razon);
        if (comp != null) {
            txtComprobante.setText(comp.generarDetalleTexto());
            cargarPedidosListos();
            JOptionPane.showMessageDialog(this, "Comprobante " + comp.getNumeroComprobante() + " emitido y pedido marcado como Entregado.");
        }
    }//GEN-LAST:event_btnEmitirActionPerformed

    private void btnRefrescarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefrescarActionPerformed
        cargarPedidosListos();
    }//GEN-LAST:event_btnRefrescarActionPerformed

    private void cargarPedidosListos() {
        cboPedidosListos.removeAllItems();
        for (int i = 0; i < gestionPedido.obtenerTotalPedidos(); i++) {
            Pedido p = gestionPedido.obtenerPedidos()[i];
            if (p.getEstado().equals("Listo para Despacho")) {
                cboPedidosListos.addItem(p.getNumeroPedido());
            }
        }
        autocompletarDatosCliente();
    }

    private void autocompletarDatosCliente() {
        if (cboPedidosListos.getSelectedItem() == null) return;
        Pedido p = gestionPedido.buscarPorNumero(cboPedidosListos.getSelectedItem().toString());
        if (p != null) {
            txtRuc.setText(p.getCliente().getDocumento());
            txtRazonSocial.setText(p.getCliente().getNombreRazonSocial());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEmitir;
    private javax.swing.JButton btnRefrescar;
    private javax.swing.JComboBox<String> cboPedidosListos;
    private javax.swing.JComboBox<String> cboTipoComp;
    private javax.swing.JLabel lblAcc;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblPed;
    private javax.swing.JLabel lblRazon;
    private javax.swing.JLabel lblRuc;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JPanel pnlForm;
    private javax.swing.JPanel pnlSur;
    private javax.swing.JScrollPane spComp;
    private javax.swing.JTextArea txtComprobante;
    private javax.swing.JTextField txtFechaEmision;
    private javax.swing.JTextField txtRazonSocial;
    private javax.swing.JTextField txtRuc;
    // End of variables declaration//GEN-END:variables
}
