package gui;

import clases.Insumo;
import clases.Tela;
import gestion.GestionInventario;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class frmMantenimientoTelasInsumos extends javax.swing.JFrame {

private GestionInventario gestionInventario;
    private DefaultTableModel modTelas;
    private DefaultTableModel modInsumos;

public frmMantenimientoTelasInsumos(GestionInventario gestionInventario) {
        this.gestionInventario = gestionInventario;
        initComponents();
        modTelas = new DefaultTableModel(new String[]{"Codigo", "Tipo", "Color", "Stock (m)", "Stock Min.", "Costo/m", "Alerta"}, 0);
        tbTelas.setModel(modTelas);
        modInsumos = new DefaultTableModel(new String[]{"Codigo", "Nombre", "Stock", "Stock Min.", "Costo Unit.", "Alerta"}, 0);
        tbInsumos.setModel(modInsumos);
        listarTelas();
        listarInsumos();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tabsInventario = new javax.swing.JTabbedPane();
        pnlTelas = new javax.swing.JPanel();
        pnlNorteTelas = new javax.swing.JPanel();
        pnlFormTelas = new javax.swing.JPanel();
        lblCodT = new javax.swing.JLabel();
        txtCodTela = new javax.swing.JTextField();
        lblTipoT = new javax.swing.JLabel();
        txtTipoTela = new javax.swing.JTextField();
        lblColT = new javax.swing.JLabel();
        txtColorTela = new javax.swing.JTextField();
        lblStkT = new javax.swing.JLabel();
        txtStockTela = new javax.swing.JTextField();
        lblMinT = new javax.swing.JLabel();
        txtMinTela = new javax.swing.JTextField();
        lblCosT = new javax.swing.JLabel();
        txtCostoTela = new javax.swing.JTextField();
        pnlBotTelas = new javax.swing.JPanel();
        btnRegTela = new javax.swing.JButton();
        btnModTela = new javax.swing.JButton();
        btnEliTela = new javax.swing.JButton();
        spTelas = new javax.swing.JScrollPane();
        tbTelas = new javax.swing.JTable();
        pnlInsumos = new javax.swing.JPanel();
        pnlNorteIns = new javax.swing.JPanel();
        pnlFormIns = new javax.swing.JPanel();
        lblCodI = new javax.swing.JLabel();
        txtCodIns = new javax.swing.JTextField();
        lblNomI = new javax.swing.JLabel();
        txtNomIns = new javax.swing.JTextField();
        lblStkI = new javax.swing.JLabel();
        txtStockIns = new javax.swing.JTextField();
        lblMinI = new javax.swing.JLabel();
        txtMinIns = new javax.swing.JTextField();
        lblCosI = new javax.swing.JLabel();
        txtCostoIns = new javax.swing.JTextField();
        pnlBotIns = new javax.swing.JPanel();
        btnRegIns = new javax.swing.JButton();
        btnModIns = new javax.swing.JButton();
        btnEliIns = new javax.swing.JButton();
        spInsumos = new javax.swing.JScrollPane();
        tbInsumos = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle(".: Gestion de Telas e Insumos (RF04) :.");
        getContentPane().setLayout(new java.awt.BorderLayout(10, 10));

        pnlTelas.setLayout(new java.awt.BorderLayout(8, 8));

        pnlNorteTelas.setLayout(new java.awt.BorderLayout(0, 5));

        pnlFormTelas.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos de la Tela"));
        pnlFormTelas.setLayout(new java.awt.GridLayout(3, 4, 6, 6));

        lblCodT.setText("Codigo:");
        pnlFormTelas.add(lblCodT);
        pnlFormTelas.add(txtCodTela);

        lblTipoT.setText("Tipo:");
        pnlFormTelas.add(lblTipoT);
        pnlFormTelas.add(txtTipoTela);

        lblColT.setText("Color:");
        pnlFormTelas.add(lblColT);
        pnlFormTelas.add(txtColorTela);

        lblStkT.setText("Metros en Stock:");
        pnlFormTelas.add(lblStkT);
        pnlFormTelas.add(txtStockTela);

        lblMinT.setText("Stock Minimo (m):");
        pnlFormTelas.add(lblMinT);
        pnlFormTelas.add(txtMinTela);

        lblCosT.setText("Costo por Metro (S/):");
        pnlFormTelas.add(lblCosT);
        pnlFormTelas.add(txtCostoTela);

        pnlNorteTelas.add(pnlFormTelas, java.awt.BorderLayout.CENTER);

        pnlBotTelas.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 5));

        btnRegTela.setText("Registrar");
        btnRegTela.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegTelaActionPerformed(evt);
            }
        });
        pnlBotTelas.add(btnRegTela);

        btnModTela.setText("Modificar");
        btnModTela.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModTelaActionPerformed(evt);
            }
        });
        pnlBotTelas.add(btnModTela);

        btnEliTela.setText("Eliminar");
        btnEliTela.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliTelaActionPerformed(evt);
            }
        });
        pnlBotTelas.add(btnEliTela);

        pnlNorteTelas.add(pnlBotTelas, java.awt.BorderLayout.SOUTH);

        pnlTelas.add(pnlNorteTelas, java.awt.BorderLayout.NORTH);

        tbTelas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbTelasMouseClicked(evt);
            }
        });
        spTelas.setViewportView(tbTelas);

        pnlTelas.add(spTelas, java.awt.BorderLayout.CENTER);

        tabsInventario.addTab("Telas", pnlTelas);

        pnlInsumos.setLayout(new java.awt.BorderLayout(8, 8));

        pnlNorteIns.setLayout(new java.awt.BorderLayout(0, 5));

        pnlFormIns.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del Insumo / Avio"));
        pnlFormIns.setLayout(new java.awt.GridLayout(3, 4, 6, 6));

        lblCodI.setText("Codigo:");
        pnlFormIns.add(lblCodI);
        pnlFormIns.add(txtCodIns);

        lblNomI.setText("Nombre:");
        pnlFormIns.add(lblNomI);
        pnlFormIns.add(txtNomIns);

        lblStkI.setText("Stock (unidades):");
        pnlFormIns.add(lblStkI);
        pnlFormIns.add(txtStockIns);

        lblMinI.setText("Stock Minimo:");
        pnlFormIns.add(lblMinI);
        pnlFormIns.add(txtMinIns);

        lblCosI.setText("Costo Unitario (S/):");
        pnlFormIns.add(lblCosI);
        pnlFormIns.add(txtCostoIns);

        pnlNorteIns.add(pnlFormIns, java.awt.BorderLayout.CENTER);

        pnlBotIns.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 5));

        btnRegIns.setText("Registrar");
        btnRegIns.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegInsActionPerformed(evt);
            }
        });
        pnlBotIns.add(btnRegIns);

        btnModIns.setText("Modificar");
        btnModIns.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModInsActionPerformed(evt);
            }
        });
        pnlBotIns.add(btnModIns);

        btnEliIns.setText("Eliminar");
        btnEliIns.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliInsActionPerformed(evt);
            }
        });
        pnlBotIns.add(btnEliIns);

        pnlNorteIns.add(pnlBotIns, java.awt.BorderLayout.SOUTH);

        pnlInsumos.add(pnlNorteIns, java.awt.BorderLayout.NORTH);

        tbInsumos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbInsumosMouseClicked(evt);
            }
        });
        spInsumos.setViewportView(tbInsumos);

        pnlInsumos.add(spInsumos, java.awt.BorderLayout.CENTER);

        tabsInventario.addTab("Insumos / Avios", pnlInsumos);

        getContentPane().add(tabsInventario, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

private void btnRegTelaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegTelaActionPerformed
        guardarTela(true);
    }//GEN-LAST:event_btnRegTelaActionPerformed

    private void btnModTelaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModTelaActionPerformed
        guardarTela(false);
    }//GEN-LAST:event_btnModTelaActionPerformed

    private void btnEliTelaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliTelaActionPerformed
        if (gestionInventario.eliminarTela(txtCodTela.getText().trim())) {
            listarTelas();
            JOptionPane.showMessageDialog(this, "Tela eliminada.");
        } else {
            JOptionPane.showMessageDialog(this, "No se encontro la tela.");
        }
    }//GEN-LAST:event_btnEliTelaActionPerformed

    private void tbTelasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbTelasMouseClicked
        int f = tbTelas.getSelectedRow();
        if (f >= 0) {
            Tela t = gestionInventario.buscarTelaPorCodigo(tbTelas.getValueAt(f, 0).toString());
            if (t != null) {
                txtCodTela.setText(t.getCodigo());
                txtTipoTela.setText(t.getTipo());
                txtColorTela.setText(t.getColor());
                txtStockTela.setText(String.valueOf(t.getMetrosStock()));
                txtMinTela.setText(String.valueOf(t.getStockMinimo()));
                txtCostoTela.setText(String.valueOf(t.getCostoPorMetro()));
            }
        }
    }//GEN-LAST:event_tbTelasMouseClicked

    private void btnRegInsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegInsActionPerformed
        guardarInsumo(true);
    }//GEN-LAST:event_btnRegInsActionPerformed

    private void btnModInsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModInsActionPerformed
        guardarInsumo(false);
    }//GEN-LAST:event_btnModInsActionPerformed

    private void btnEliInsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliInsActionPerformed
        if (gestionInventario.eliminarInsumo(txtCodIns.getText().trim())) {
            listarInsumos();
            JOptionPane.showMessageDialog(this, "Insumo eliminado.");
        } else {
            JOptionPane.showMessageDialog(this, "No se encontro el insumo.");
        }
    }//GEN-LAST:event_btnEliInsActionPerformed

    private void tbInsumosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbInsumosMouseClicked
        int f = tbInsumos.getSelectedRow();
        if (f >= 0) {
            Insumo ins = gestionInventario.buscarInsumoPorCodigo(tbInsumos.getValueAt(f, 0).toString());
            if (ins != null) {
                txtCodIns.setText(ins.getCodigo());
                txtNomIns.setText(ins.getNombre());
                txtStockIns.setText(String.valueOf(ins.getStock()));
                txtMinIns.setText(String.valueOf(ins.getStockMinimo()));
                txtCostoIns.setText(String.valueOf(ins.getCostoUnitario()));
            }
        }
    }//GEN-LAST:event_tbInsumosMouseClicked

    private void guardarTela(boolean esNuevo) {
        try {
            Tela t = new Tela(txtCodTela.getText().trim(), txtTipoTela.getText().trim(),
                    txtColorTela.getText().trim(), Double.parseDouble(txtStockTela.getText().trim()),
                    Double.parseDouble(txtMinTela.getText().trim()), Double.parseDouble(txtCostoTela.getText().trim()));
            boolean ok = esNuevo ? gestionInventario.registrarTela(t) : gestionInventario.actualizarTela(t);
            if (ok) {
                listarTelas();
                JOptionPane.showMessageDialog(this, esNuevo ? "Tela registrada." : "Tela actualizada.");
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo completar la operacion.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese numeros validos para stock y costos.");
        }
    }

    private void guardarInsumo(boolean esNuevo) {
        try {
            Insumo ins = new Insumo(txtCodIns.getText().trim(), txtNomIns.getText().trim(),
                    Integer.parseInt(txtStockIns.getText().trim()),
                    Integer.parseInt(txtMinIns.getText().trim()),
                    Double.parseDouble(txtCostoIns.getText().trim()));
            boolean ok = esNuevo ? gestionInventario.registrarInsumo(ins) : gestionInventario.actualizarInsumo(ins);
            if (ok) {
                listarInsumos();
                JOptionPane.showMessageDialog(this, esNuevo ? "Insumo registrado." : "Insumo actualizado.");
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo completar la operacion.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese numeros validos.");
        }
    }

    private void listarTelas() {
        modTelas.setRowCount(0);
        for (int i = 0; i < gestionInventario.obtenerTotalTelas(); i++) {
            Tela t = gestionInventario.obtenerTelas()[i];
            modTelas.addRow(new Object[]{
                t.getCodigo(), t.getTipo(), t.getColor(),
                String.format("%.1f", t.getMetrosStock()),
                String.format("%.1f", t.getStockMinimo()),
                String.format("S/ %.2f", t.getCostoPorMetro()),
                t.estaBajoMinimo() ? "BAJO MINIMO" : "OK"
            });
        }
    }

    private void listarInsumos() {
        modInsumos.setRowCount(0);
        for (int i = 0; i < gestionInventario.obtenerTotalInsumos(); i++) {
            Insumo ins = gestionInventario.obtenerInsumos()[i];
            modInsumos.addRow(new Object[]{
                ins.getCodigo(), ins.getNombre(), ins.getStock(), ins.getStockMinimo(),
                String.format("S/ %.2f", ins.getCostoUnitario()),
                ins.estaBajoMinimo() ? "BAJO MINIMO" : "OK"
            });
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEliIns;
    private javax.swing.JButton btnEliTela;
    private javax.swing.JButton btnModIns;
    private javax.swing.JButton btnModTela;
    private javax.swing.JButton btnRegIns;
    private javax.swing.JButton btnRegTela;
    private javax.swing.JLabel lblCodI;
    private javax.swing.JLabel lblCodT;
    private javax.swing.JLabel lblColT;
    private javax.swing.JLabel lblCosI;
    private javax.swing.JLabel lblCosT;
    private javax.swing.JLabel lblMinI;
    private javax.swing.JLabel lblMinT;
    private javax.swing.JLabel lblNomI;
    private javax.swing.JLabel lblStkI;
    private javax.swing.JLabel lblStkT;
    private javax.swing.JLabel lblTipoT;
    private javax.swing.JPanel pnlBotIns;
    private javax.swing.JPanel pnlBotTelas;
    private javax.swing.JPanel pnlFormIns;
    private javax.swing.JPanel pnlFormTelas;
    private javax.swing.JPanel pnlInsumos;
    private javax.swing.JPanel pnlNorteIns;
    private javax.swing.JPanel pnlNorteTelas;
    private javax.swing.JPanel pnlTelas;
    private javax.swing.JScrollPane spInsumos;
    private javax.swing.JScrollPane spTelas;
    private javax.swing.JTabbedPane tabsInventario;
    private javax.swing.JTable tbInsumos;
    private javax.swing.JTable tbTelas;
    private javax.swing.JTextField txtCodIns;
    private javax.swing.JTextField txtCodTela;
    private javax.swing.JTextField txtColorTela;
    private javax.swing.JTextField txtCostoIns;
    private javax.swing.JTextField txtCostoTela;
    private javax.swing.JTextField txtMinIns;
    private javax.swing.JTextField txtMinTela;
    private javax.swing.JTextField txtNomIns;
    private javax.swing.JTextField txtStockIns;
    private javax.swing.JTextField txtStockTela;
    private javax.swing.JTextField txtTipoTela;
    // End of variables declaration//GEN-END:variables
}
