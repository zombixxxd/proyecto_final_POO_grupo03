package gui;

import clases.Pedido;
import gestion.GestionPedido;
import javax.swing.table.DefaultTableModel;

public class frmTableroPedidos extends javax.swing.JFrame {

private GestionPedido gestionPedido;
    private DefaultTableModel modelo;

public frmTableroPedidos(GestionPedido gestionPedido) {
        this.gestionPedido = gestionPedido;
        initComponents();
        modelo = new DefaultTableModel(new String[]{"Nro. Pedido", "Etapa Actual", "Cliente", "Prendas", "Fecha Entrega", "Adelanto"}, 0);
        tbTablero.setModel(modelo);
        cargarTablero("Todas las Etapas Activas");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlTop = new javax.swing.JPanel();
        lblEtapa = new javax.swing.JLabel();
        cboEtapa = new javax.swing.JComboBox<>();
        btnFiltrar = new javax.swing.JButton();
        spTablero = new javax.swing.JScrollPane();
        tbTablero = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle(".: Tablero de Pedidos Activos por Etapa (RF10) :.");
        setPreferredSize(new java.awt.Dimension(820, 420));
        getContentPane().setLayout(new java.awt.BorderLayout(10, 10));

        pnlTop.setBorder(javax.swing.BorderFactory.createTitledBorder("Filtrar por Etapa de Produccion"));
        pnlTop.setLayout(new java.awt.FlowLayout(0, 10, 8));
        lblEtapa.setText("Etapa:");
        pnlTop.add(lblEtapa);
        cboEtapa.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todas las Etapas Activas", "Registrado", "Confirmado", "En Corte", "En Confeccion", "En Acabado", "Control de Calidad", "Listo para Despacho" }));
        pnlTop.add(cboEtapa);
        btnFiltrar.setText("Actualizar Tablero");
        btnFiltrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFiltrarActionPerformed(evt);
            }
        });
        pnlTop.add(btnFiltrar);
        getContentPane().add(pnlTop, java.awt.BorderLayout.NORTH);

        spTablero.setViewportView(tbTablero);
        getContentPane().add(spTablero, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

private void btnFiltrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarActionPerformed
        cargarTablero(cboEtapa.getSelectedItem().toString());
    }//GEN-LAST:event_btnFiltrarActionPerformed

    private void cargarTablero(String filtroEtapa) {
        modelo.setRowCount(0);
        String[] ordenEtapas = {"Registrado", "Confirmado", "En Corte", "En Confeccion",
            "En Acabado", "Control de Calidad", "Listo para Despacho"};
        for (int e = 0; e < ordenEtapas.length; e++) {
            String etapa = ordenEtapas[e];
            if (!filtroEtapa.equals("Todas las Etapas Activas") && !filtroEtapa.equals(etapa)) continue;
            for (int i = 0; i < gestionPedido.obtenerTotalPedidos(); i++) {
                Pedido p = gestionPedido.obtenerPedidos()[i];
                if (!p.estaCerrado() && p.getEstado().equals(etapa)) {
                    modelo.addRow(new Object[]{
                        p.getNumeroPedido(), p.getEstado(), p.getCliente().getNombreRazonSocial(),
                        p.getTotalPrendas(), p.getFechaEntrega().toString(),
                        String.format("S/ %.2f", p.getAdelantoPagado())
                    });
                }
            }
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel pnlTop;
    private javax.swing.JLabel lblEtapa;
    private javax.swing.JComboBox<String> cboEtapa;
    private javax.swing.JButton btnFiltrar;
    private javax.swing.JScrollPane spTablero;
    private javax.swing.JTable tbTablero;
    // End of variables declaration//GEN-END:variables
}
