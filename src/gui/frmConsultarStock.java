package gui;

import clases.Tela;
import gestion.GestionInventario;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class frmConsultarStock extends javax.swing.JFrame {

private GestionInventario gestionInventario;
    private DefaultTableModel modelo;

public frmConsultarStock(GestionInventario gestionInventario) {
        this.gestionInventario = gestionInventario;
        initComponents();
        modelo = new DefaultTableModel(new String[]{"Codigo", "Tipo de Tela", "Color", "Stock Actual (m)", "Stock Minimo (m)", "Estado"}, 0);
        tbStock.setModel(modelo);
        buscar("", "");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFiltro = new javax.swing.JPanel();
        lblTipo = new javax.swing.JLabel();
        txtTipo = new javax.swing.JTextField();
        lblColor = new javax.swing.JLabel();
        txtColor = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        btnTodos = new javax.swing.JButton();
        spStock = new javax.swing.JScrollPane();
        tbStock = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle(".: Consulta de Stock de Telas por Tipo y Color (RF10) :.");
        getContentPane().setLayout(new java.awt.BorderLayout(10, 10));

        pnlFiltro.setBorder(javax.swing.BorderFactory.createTitledBorder("Criterio de busqueda"));
        pnlFiltro.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 10));

        lblTipo.setText("Tipo de Tela:");
        pnlFiltro.add(lblTipo);

        txtTipo.setColumns(15);
        pnlFiltro.add(txtTipo);

        lblColor.setText("Color:");
        pnlFiltro.add(lblColor);

        txtColor.setColumns(10);
        pnlFiltro.add(txtColor);

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        pnlFiltro.add(btnBuscar);

        btnTodos.setText("Ver Todos");
        btnTodos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTodosActionPerformed(evt);
            }
        });
        pnlFiltro.add(btnTodos);

        getContentPane().add(pnlFiltro, java.awt.BorderLayout.NORTH);

        spStock.setViewportView(tbStock);

        getContentPane().add(spStock, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        buscar(txtTipo.getText().trim(), txtColor.getText().trim());
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnTodosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTodosActionPerformed
        txtTipo.setText("");
        txtColor.setText("");
        buscar("", "");
    }//GEN-LAST:event_btnTodosActionPerformed

    private void buscar(String tipo, String color) {
        modelo.setRowCount(0);
        int encontrados = 0;
        for (int i = 0; i < gestionInventario.obtenerTotalTelas(); i++) {
            Tela t = gestionInventario.obtenerTelas()[i];
            boolean okTipo = tipo.isEmpty() || t.getTipo().toLowerCase().contains(tipo.toLowerCase());
            boolean okColor = color.isEmpty() || t.getColor().toLowerCase().contains(color.toLowerCase());
            if (okTipo && okColor) {
                modelo.addRow(new Object[]{
                    t.getCodigo(), t.getTipo(), t.getColor(),
                    String.format("%.1f m", t.getMetrosStock()),
                    String.format("%.1f m", t.getStockMinimo()),
                    t.estaBajoMinimo() ? "ALERTA: BAJO MINIMO" : "DISPONIBLE"
                });
                encontrados++;
            }
        }
        if (encontrados == 0 && (!tipo.isEmpty() || !color.isEmpty())) {
            JOptionPane.showMessageDialog(this, "La busqueda no encontro telas con ese tipo y color.");
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnTodos;
    private javax.swing.JLabel lblColor;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JPanel pnlFiltro;
    private javax.swing.JScrollPane spStock;
    private javax.swing.JTable tbStock;
    private javax.swing.JTextField txtColor;
    private javax.swing.JTextField txtTipo;
    // End of variables declaration//GEN-END:variables
}
