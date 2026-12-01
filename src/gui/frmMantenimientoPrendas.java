package gui;

import clases.Casaca;
import clases.Jean;
import clases.Polo;
import clases.Prenda;
import gestion.GestionPrenda;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class frmMantenimientoPrendas extends javax.swing.JFrame {

private GestionPrenda gestionPrenda;
    private DefaultTableModel modelo;

public frmMantenimientoPrendas(GestionPrenda gestionPrenda) {
        this.gestionPrenda = gestionPrenda;
        initComponents();
        modelo = new DefaultTableModel(new String[]{"Codigo", "Nombre", "Tipo", "Tela Principal", "Costo Prod. (M)", "Precio Venta", "Estado"}, 0);
        tbPrendas.setModel(modelo);
        actualizarCamposPorTipo();
        listarPrendas();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlNorte = new javax.swing.JPanel();
        pnlForm = new javax.swing.JPanel();
        lblCod = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        lblNom = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblTipo = new javax.swing.JLabel();
        cboTipo = new javax.swing.JComboBox<>();
        lblTela = new javax.swing.JLabel();
        txtTela = new javax.swing.JTextField();
        lblEst = new javax.swing.JLabel();
        cboEstado = new javax.swing.JComboBox<>();
        lblTiempo = new javax.swing.JLabel();
        txtTiempo = new javax.swing.JTextField();
        lblCS = new javax.swing.JLabel();
        txtConsS = new javax.swing.JTextField();
        lblCM = new javax.swing.JLabel();
        txtConsM = new javax.swing.JTextField();
        lblCL = new javax.swing.JLabel();
        txtConsL = new javax.swing.JTextField();
        lblCXL = new javax.swing.JLabel();
        txtConsXL = new javax.swing.JTextField();
        lblCTela = new javax.swing.JLabel();
        txtCostoTela = new javax.swing.JTextField();
        lblCCost = new javax.swing.JLabel();
        txtCostoCostura = new javax.swing.JTextField();
        lblExtra1 = new javax.swing.JLabel();
        txtExtra1 = new javax.swing.JTextField();
        lblExtra2 = new javax.swing.JLabel();
        txtExtra2 = new javax.swing.JTextField();
        lblPrecio = new javax.swing.JLabel();
        txtPrecioVenta = new javax.swing.JTextField();
        pnlBotones = new javax.swing.JPanel();
        btnRegistrar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnCalcularCosto = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        spPrendas = new javax.swing.JScrollPane();
        tbPrendas = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle(".: Mantenimiento de Modelos de Prendas (RF02) :.");
        getContentPane().setLayout(new java.awt.BorderLayout(10, 10));

        pnlNorte.setLayout(new java.awt.BorderLayout(0, 5));

        pnlForm.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del Modelo de Prenda"));
        pnlForm.setLayout(new java.awt.GridLayout(5, 6, 6, 6));

        lblCod.setText("Codigo:");
        pnlForm.add(lblCod);
        pnlForm.add(txtCodigo);

        lblNom.setText("Nombre:");
        pnlForm.add(lblNom);
        pnlForm.add(txtNombre);

        lblTipo.setText("Tipo:");
        pnlForm.add(lblTipo);

        cboTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Polo", "Jean", "Casaca" }));
        cboTipo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboTipoActionPerformed(evt);
            }
        });
        pnlForm.add(cboTipo);

        lblTela.setText("Tela Principal:");
        pnlForm.add(lblTela);

        txtTela.setText("Jersey Algodon Pima");
        pnlForm.add(txtTela);

        lblEst.setText("Estado:");
        pnlForm.add(lblEst);

        cboEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Activo", "Descontinuado" }));
        pnlForm.add(cboEstado);

        lblTiempo.setText("Tiempo Conf. (min):");
        pnlForm.add(lblTiempo);

        txtTiempo.setText("20");
        pnlForm.add(txtTiempo);

        lblCS.setText("Consumo S (m):");
        pnlForm.add(lblCS);

        txtConsS.setText("0.70");
        pnlForm.add(txtConsS);

        lblCM.setText("Consumo M (m):");
        pnlForm.add(lblCM);

        txtConsM.setText("0.80");
        pnlForm.add(txtConsM);

        lblCL.setText("Consumo L (m):");
        pnlForm.add(lblCL);

        txtConsL.setText("0.90");
        pnlForm.add(txtConsL);

        lblCXL.setText("Consumo XL (m):");
        pnlForm.add(lblCXL);

        txtConsXL.setText("1.00");
        pnlForm.add(txtConsXL);

        lblCTela.setText("Costo/m Tela (S/):");
        pnlForm.add(lblCTela);

        txtCostoTela.setText("18.0");
        pnlForm.add(txtCostoTela);

        lblCCost.setText("Costo Costura (S/):");
        pnlForm.add(lblCCost);

        txtCostoCostura.setText("5.50");
        pnlForm.add(txtCostoCostura);

        lblExtra1.setText("Extra 1 (Lavado/Forro):");
        pnlForm.add(lblExtra1);

        txtExtra1.setText("0.0");
        pnlForm.add(txtExtra1);

        lblExtra2.setText("Extra 2 (Avios Casaca):");
        pnlForm.add(lblExtra2);

        txtExtra2.setText("0.0");
        pnlForm.add(txtExtra2);

        lblPrecio.setText("Precio Venta (S/):");
        pnlForm.add(lblPrecio);

        txtPrecioVenta.setText("35.0");
        pnlForm.add(txtPrecioVenta);

        pnlNorte.add(pnlForm, java.awt.BorderLayout.CENTER);

        pnlBotones.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 5));

        btnRegistrar.setText("Registrar");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnRegistrar);

        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnModificar);

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnEliminar);

        btnCalcularCosto.setText("Ver Costo Polimorfico");
        btnCalcularCosto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCalcularCostoActionPerformed(evt);
            }
        });
        pnlBotones.add(btnCalcularCosto);

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnLimpiar);

        pnlNorte.add(pnlBotones, java.awt.BorderLayout.SOUTH);

        getContentPane().add(pnlNorte, java.awt.BorderLayout.NORTH);

        tbPrendas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbPrendasMouseClicked(evt);
            }
        });
        spPrendas.setViewportView(tbPrendas);

        getContentPane().add(spPrendas, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

private void cboTipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboTipoActionPerformed
        actualizarCamposPorTipo();
    }//GEN-LAST:event_cboTipoActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        guardar(true);
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        guardar(false);
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        if (gestionPrenda.eliminar(txtCodigo.getText().trim())) {
            listarPrendas();
            limpiar();
            JOptionPane.showMessageDialog(this, "Modelo eliminado.");
        } else {
            JOptionPane.showMessageDialog(this, "No se encontro el modelo a eliminar.");
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnCalcularCostoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCalcularCostoActionPerformed
        Prenda p = gestionPrenda.buscarPorCodigo(txtCodigo.getText().trim());
        if (p == null) {
            JOptionPane.showMessageDialog(this, "Seleccione o busque un modelo de la tabla primero.");
            return;
        }
        String detalle = "Modelo: " + p.getNombre() + " (" + p.getTipo() + ")\n"
                + "Costo de produccion Talla S : S/ " + String.format("%.2f", p.calcularCostoProduccion("S")) + "\n"
                + "Costo de produccion Talla M : S/ " + String.format("%.2f", p.calcularCostoProduccion()) + "\n"
                + "Costo de produccion Talla L : S/ " + String.format("%.2f", p.calcularCostoProduccion("L")) + "\n"
                + "Costo de produccion Talla XL: S/ " + String.format("%.2f", p.calcularCostoProduccion("XL")) + "\n"
                + "Precio de Venta Unitario    : S/ " + String.format("%.2f", p.getPrecioVenta());
        JOptionPane.showMessageDialog(this, detalle, "Calculo Polimorfico de Costo", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnCalcularCostoActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void tbPrendasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbPrendasMouseClicked
        int fila = tbPrendas.getSelectedRow();
        if (fila >= 0) {
            Prenda p = gestionPrenda.buscarPorCodigo(tbPrendas.getValueAt(fila, 0).toString());
            if (p != null) {
                txtCodigo.setText(p.getCodigo());
                txtNombre.setText(p.getNombre());
                cboTipo.setSelectedItem(p.getTipo());
                txtTela.setText(p.getTelaPrincipal());
                cboEstado.setSelectedItem(p.getEstado());
                txtConsS.setText(String.valueOf(p.getConsumoS()));
                txtConsM.setText(String.valueOf(p.getConsumoM()));
                txtConsL.setText(String.valueOf(p.getConsumoL()));
                txtConsXL.setText(String.valueOf(p.getConsumoXL()));
                txtCostoTela.setText(String.valueOf(p.getCostoMetroTela()));
                txtCostoCostura.setText(String.valueOf(p.getCostoCostura()));
                txtTiempo.setText(String.valueOf(p.getTiempoConfeccion()));
                txtPrecioVenta.setText(String.valueOf(p.getPrecioVenta()));
                if (p instanceof Jean) {
                    txtExtra1.setText(String.valueOf(((Jean) p).getCostoLavado()));
                } else if (p instanceof Casaca) {
                    txtExtra1.setText(String.valueOf(((Casaca) p).getCostoForro()));
                    txtExtra2.setText(String.valueOf(((Casaca) p).getCostoAvios()));
                }
            }
        }
    }//GEN-LAST:event_tbPrendasMouseClicked

    private void actualizarCamposPorTipo() {
        String tipo = cboTipo.getSelectedItem().toString();
        if (tipo.equals("Polo")) {
            lblExtra1.setText("No aplica (Polo):");
            lblExtra2.setText("No aplica (Polo):");
            txtExtra1.setEnabled(false);
            txtExtra2.setEnabled(false);
            txtExtra1.setText("0.0");
            txtExtra2.setText("0.0");
        } else if (tipo.equals("Jean")) {
            lblExtra1.setText("Costo Lavado (S/):");
            lblExtra2.setText("No aplica (Jean):");
            txtExtra1.setEnabled(true);
            txtExtra2.setEnabled(false);
            txtExtra2.setText("0.0");
        } else {
            lblExtra1.setText("Costo Forro (S/):");
            lblExtra2.setText("Costo Avios (S/):");
            txtExtra1.setEnabled(true);
            txtExtra2.setEnabled(true);
        }
    }

    private void listarPrendas() {
        modelo.setRowCount(0);
        for (int i = 0; i < gestionPrenda.obtenerTotalPrendas(); i++) {
            Prenda p = gestionPrenda.obtenerPrendas()[i];
            modelo.addRow(new Object[]{
                p.getCodigo(), p.getNombre(), p.getTipo(), p.getTelaPrincipal(),
                String.format("S/ %.2f", p.calcularCostoProduccion()),
                String.format("S/ %.2f", p.getPrecioVenta()), p.getEstado()
            });
        }
    }

    private void guardar(boolean esNuevo) {
        try {
            String cod = txtCodigo.getText().trim();
            String nom = txtNombre.getText().trim();
            String tipo = cboTipo.getSelectedItem().toString();
            String tela = txtTela.getText().trim();
            String est = cboEstado.getSelectedItem().toString();
            double cS = Double.parseDouble(txtConsS.getText().trim());
            double cM = Double.parseDouble(txtConsM.getText().trim());
            double cL = Double.parseDouble(txtConsL.getText().trim());
            double cXL = Double.parseDouble(txtConsXL.getText().trim());
            double cTela = Double.parseDouble(txtCostoTela.getText().trim());
            double cCostura = Double.parseDouble(txtCostoCostura.getText().trim());
            double extra1 = Double.parseDouble(txtExtra1.getText().trim());
            double extra2 = Double.parseDouble(txtExtra2.getText().trim());
            double tiempo = Double.parseDouble(txtTiempo.getText().trim());
            double precio = Double.parseDouble(txtPrecioVenta.getText().trim());
            if (cod.isEmpty() || nom.isEmpty() || tela.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Complete codigo, nombre y tela principal.");
                return;
            }
            Prenda prenda;
            if (tipo.equals("Polo")) {
                prenda = new Polo(cod, nom, tela, cS, cM, cL, cXL, cTela, cCostura, tiempo, precio, est);
            } else if (tipo.equals("Jean")) {
                prenda = new Jean(cod, nom, tela, cS, cM, cL, cXL, cTela, cCostura, extra1, tiempo, precio, est);
            } else {
                prenda = new Casaca(cod, nom, tela, cS, cM, cL, cXL, cTela, cCostura, extra1, extra2, tiempo, precio, est);
            }
            boolean ok = esNuevo ? gestionPrenda.registrar(prenda) : gestionPrenda.actualizar(prenda);
            if (ok) {
                listarPrendas();
                limpiar();
                JOptionPane.showMessageDialog(this, esNuevo ? "Modelo registrado." : "Modelo actualizado.");
            } else {
                JOptionPane.showMessageDialog(this, "Operacion rechazada (verifique codigo unico o existente).");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese solo valores numericos validos.");
        }
    }

    private void limpiar() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtCodigo.requestFocus();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCalcularCosto;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<String> cboEstado;
    private javax.swing.JComboBox<String> cboTipo;
    private javax.swing.JLabel lblCCost;
    private javax.swing.JLabel lblCL;
    private javax.swing.JLabel lblCM;
    private javax.swing.JLabel lblCS;
    private javax.swing.JLabel lblCTela;
    private javax.swing.JLabel lblCXL;
    private javax.swing.JLabel lblCod;
    private javax.swing.JLabel lblEst;
    private javax.swing.JLabel lblExtra1;
    private javax.swing.JLabel lblExtra2;
    private javax.swing.JLabel lblNom;
    private javax.swing.JLabel lblPrecio;
    private javax.swing.JLabel lblTela;
    private javax.swing.JLabel lblTiempo;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JPanel pnlBotones;
    private javax.swing.JPanel pnlForm;
    private javax.swing.JPanel pnlNorte;
    private javax.swing.JScrollPane spPrendas;
    private javax.swing.JTable tbPrendas;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtConsL;
    private javax.swing.JTextField txtConsM;
    private javax.swing.JTextField txtConsS;
    private javax.swing.JTextField txtConsXL;
    private javax.swing.JTextField txtCostoCostura;
    private javax.swing.JTextField txtCostoTela;
    private javax.swing.JTextField txtExtra1;
    private javax.swing.JTextField txtExtra2;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPrecioVenta;
    private javax.swing.JTextField txtTela;
    private javax.swing.JTextField txtTiempo;
    // End of variables declaration//GEN-END:variables
}
