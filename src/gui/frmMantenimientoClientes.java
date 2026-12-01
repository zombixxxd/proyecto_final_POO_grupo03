package gui;

import clases.Cliente;
import clases.ClienteInstitucional;
import clases.ClienteMayorista;
import clases.ClienteMinorista;
import gestion.GestionCliente;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class frmMantenimientoClientes extends javax.swing.JFrame {

private GestionCliente gestionCliente;
    private DefaultTableModel modelo;

public frmMantenimientoClientes(GestionCliente gestionCliente) {
        this.gestionCliente = gestionCliente;
        initComponents();
        modelo = new DefaultTableModel(new String[]{"DNI/RUC", "Nombre / Razon Social", "Telefono", "Correo", "Tipo"}, 0);
        tbClientes.setModel(modelo);
        listarClientes();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlNorte = new javax.swing.JPanel();
        pnlForm = new javax.swing.JPanel();
        lblDoc = new javax.swing.JLabel();
        txtDoc = new javax.swing.JTextField();
        lblNom = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblTel = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        lblCor = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        lblDir = new javax.swing.JLabel();
        txtDireccion = new javax.swing.JTextField();
        lblTip = new javax.swing.JLabel();
        cboTipo = new javax.swing.JComboBox<>();
        pnlBotones = new javax.swing.JPanel();
        btnReg = new javax.swing.JButton();
        btnMod = new javax.swing.JButton();
        btnEli = new javax.swing.JButton();
        btnLim = new javax.swing.JButton();
        spClientes = new javax.swing.JScrollPane();
        tbClientes = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle(".: Mantenimiento de Clientes (RF03) :.");
        setPreferredSize(new java.awt.Dimension(800, 480));
        getContentPane().setLayout(new java.awt.BorderLayout(10, 10));

        pnlNorte.setLayout(new java.awt.BorderLayout(0, 5));

        pnlForm.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del Cliente"));
        pnlForm.setLayout(new java.awt.GridLayout(3, 4, 8, 8));

        lblDoc.setText("DNI / RUC:");
        pnlForm.add(lblDoc);
        pnlForm.add(txtDoc);

        lblNom.setText("Nombre / Razon Social:");
        pnlForm.add(lblNom);
        pnlForm.add(txtNombre);

        lblTel.setText("Telefono:");
        pnlForm.add(lblTel);
        pnlForm.add(txtTelefono);

        lblCor.setText("Correo:");
        pnlForm.add(lblCor);
        pnlForm.add(txtCorreo);

        lblDir.setText("Direccion:");
        pnlForm.add(lblDir);
        pnlForm.add(txtDireccion);

        lblTip.setText("Tipo de Cliente:");
        pnlForm.add(lblTip);

        cboTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Minorista", "Mayorista", "Institucional" }));
        pnlForm.add(cboTipo);

        pnlNorte.add(pnlForm, java.awt.BorderLayout.CENTER);

        pnlBotones.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 5));

        btnReg.setText("Registrar");
        btnReg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegActionPerformed(evt);
            }
        });
        pnlBotones.add(btnReg);

        btnMod.setText("Modificar");
        btnMod.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModActionPerformed(evt);
            }
        });
        pnlBotones.add(btnMod);

        btnEli.setText("Eliminar");
        btnEli.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliActionPerformed(evt);
            }
        });
        pnlBotones.add(btnEli);

        btnLim.setText("Limpiar");
        btnLim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimActionPerformed(evt);
            }
        });
        pnlBotones.add(btnLim);

        pnlNorte.add(pnlBotones, java.awt.BorderLayout.SOUTH);

        getContentPane().add(pnlNorte, java.awt.BorderLayout.NORTH);

        tbClientes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbClientesMouseClicked(evt);
            }
        });
        spClientes.setViewportView(tbClientes);

        getContentPane().add(spClientes, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

private void btnRegActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegActionPerformed
        guardar(true);
    }//GEN-LAST:event_btnRegActionPerformed

    private void btnModActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModActionPerformed
        guardar(false);
    }//GEN-LAST:event_btnModActionPerformed

    private void btnEliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliActionPerformed
        if (gestionCliente.eliminar(txtDoc.getText().trim())) {
            listarClientes();
            limpiar();
            JOptionPane.showMessageDialog(this, "Cliente eliminado.");
        } else {
            JOptionPane.showMessageDialog(this, "No se encontro el cliente.");
        }
    }//GEN-LAST:event_btnEliActionPerformed

    private void btnLimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimActionPerformed
        limpiar();
    }//GEN-LAST:event_btnLimActionPerformed

    private void tbClientesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbClientesMouseClicked
        int f = tbClientes.getSelectedRow();
        if (f >= 0) {
            Cliente c = gestionCliente.buscarPorDocumento(tbClientes.getValueAt(f, 0).toString());
            if (c != null) {
                txtDoc.setText(c.getDocumento());
                txtNombre.setText(c.getNombreRazonSocial());
                txtTelefono.setText(c.getTelefono());
                txtCorreo.setText(c.getCorreo());
                txtDireccion.setText(c.getDireccion());
                cboTipo.setSelectedItem(c.getTipoCliente());
            }
        }
    }//GEN-LAST:event_tbClientesMouseClicked

    private void guardar(boolean esNuevo) {
        String doc = txtDoc.getText().trim();
        String nom = txtNombre.getText().trim();
        String tel = txtTelefono.getText().trim();
        String cor = txtCorreo.getText().trim();
        String dir = txtDireccion.getText().trim();
        String tipo = cboTipo.getSelectedItem().toString();
        if (doc.isEmpty() || nom.isEmpty() || tel.isEmpty() || cor.isEmpty() || dir.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.");
            return;
        }
        Cliente cli;
        if (tipo.equals("Mayorista")) {
            cli = new ClienteMayorista(doc, nom, tel, cor, dir);
        } else if (tipo.equals("Institucional")) {
            cli = new ClienteInstitucional(doc, nom, tel, cor, dir);
        } else {
            cli = new ClienteMinorista(doc, nom, tel, cor, dir);
        }
        boolean ok = esNuevo ? gestionCliente.registrar(cli) : gestionCliente.actualizar(cli);
        if (ok) {
            listarClientes();
            limpiar();
            JOptionPane.showMessageDialog(this, esNuevo ? "Cliente registrado." : "Cliente modificado.");
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo guardar (verifique documento unico).");
        }
    }

    private void listarClientes() {
        modelo.setRowCount(0);
        for (int i = 0; i < gestionCliente.obtenerTotalClientes(); i++) {
            Cliente c = gestionCliente.obtenerClientes()[i];
            modelo.addRow(new Object[]{c.getDocumento(), c.getNombreRazonSocial(), c.getTelefono(), c.getCorreo(), c.getTipoCliente()});
        }
    }

    private void limpiar() {
        txtDoc.setText("");
        txtNombre.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtDireccion.setText("");
        txtDoc.requestFocus();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEli;
    private javax.swing.JButton btnLim;
    private javax.swing.JButton btnMod;
    private javax.swing.JButton btnReg;
    private javax.swing.JComboBox<String> cboTipo;
    private javax.swing.JLabel lblCor;
    private javax.swing.JLabel lblDir;
    private javax.swing.JLabel lblDoc;
    private javax.swing.JLabel lblNom;
    private javax.swing.JLabel lblTel;
    private javax.swing.JLabel lblTip;
    private javax.swing.JPanel pnlBotones;
    private javax.swing.JPanel pnlForm;
    private javax.swing.JPanel pnlNorte;
    private javax.swing.JScrollPane spClientes;
    private javax.swing.JTable tbClientes;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtDoc;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
