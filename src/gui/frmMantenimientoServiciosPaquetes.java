package gui;

import clases.PaquetePromocional;
import clases.Prenda;
import clases.ServicioAcabado;
import gestion.GestionPrenda;
import gestion.GestionServicioPaquete;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class frmMantenimientoServiciosPaquetes extends javax.swing.JFrame {

private GestionServicioPaquete gestionSP;
    private GestionPrenda gestionPrenda;
    private DefaultTableModel modServicios;
    private DefaultTableModel modPaquetes;

public frmMantenimientoServiciosPaquetes(GestionServicioPaquete gestionSP, GestionPrenda gestionPrenda) {
        this.gestionSP = gestionSP;
        this.gestionPrenda = gestionPrenda;
        initComponents();
        modServicios = new DefaultTableModel(new String[]{"Codigo", "Nombre", "Descripcion", "Precio/Prenda"}, 0);
        tbServicios.setModel(modServicios);
        modPaquetes = new DefaultTableModel(new String[]{"Codigo", "Nombre", "Contenido (Prendas y Servicios)", "Precio Promocional"}, 0);
        tbPaquetes.setModel(modPaquetes);
        listarServicios();
        listarPaquetes();
        cargarCombosPaquete();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tabsSP = new javax.swing.JTabbedPane();
        pnlServicios = new javax.swing.JPanel();
        pnlNorteSrv = new javax.swing.JPanel();
        pnlFormSrv = new javax.swing.JPanel();
        lblCodS = new javax.swing.JLabel();
        txtCodSrv = new javax.swing.JTextField();
        lblNomS = new javax.swing.JLabel();
        txtNomSrv = new javax.swing.JTextField();
        lblDescS = new javax.swing.JLabel();
        txtDescSrv = new javax.swing.JTextField();
        lblPreS = new javax.swing.JLabel();
        txtPrecioSrv = new javax.swing.JTextField();
        pnlBotSrv = new javax.swing.JPanel();
        btnRegSrv = new javax.swing.JButton();
        btnModSrv = new javax.swing.JButton();
        btnEliSrv = new javax.swing.JButton();
        spServicios = new javax.swing.JScrollPane();
        tbServicios = new javax.swing.JTable();
        pnlPaquetes = new javax.swing.JPanel();
        pnlFormPaq = new javax.swing.JPanel();
        lblCodP = new javax.swing.JLabel();
        txtCodPaq = new javax.swing.JTextField();
        lblNomP = new javax.swing.JLabel();
        txtNomPaq = new javax.swing.JTextField();
        lblPreP = new javax.swing.JLabel();
        txtPrecioPaq = new javax.swing.JTextField();
        lblPrP = new javax.swing.JLabel();
        cboPrendaPaq = new javax.swing.JComboBox<>();
        lblSrP = new javax.swing.JLabel();
        cboSrvPaq = new javax.swing.JComboBox<>();
        lblAccP = new javax.swing.JLabel();
        btnCrearPaq = new javax.swing.JButton();
        spPaquetes = new javax.swing.JScrollPane();
        tbPaquetes = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle(".: Servicios de Acabado y Paquetes Promocionales (RF04) :.");
        setPreferredSize(new java.awt.Dimension(820, 480));
        getContentPane().setLayout(new java.awt.BorderLayout(10, 10));

        pnlServicios.setLayout(new java.awt.BorderLayout(8, 8));
        pnlNorteSrv.setLayout(new java.awt.BorderLayout(0, 5));
        pnlFormSrv.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del Servicio de Acabado"));
        pnlFormSrv.setLayout(new java.awt.GridLayout(2, 4, 6, 6));
        lblCodS.setText("Codigo:");
        pnlFormSrv.add(lblCodS);
        pnlFormSrv.add(txtCodSrv);
        lblNomS.setText("Nombre:");
        pnlFormSrv.add(lblNomS);
        pnlFormSrv.add(txtNomSrv);
        lblDescS.setText("Descripcion:");
        pnlFormSrv.add(lblDescS);
        pnlFormSrv.add(txtDescSrv);
        lblPreS.setText("Precio por Prenda (S/):");
        pnlFormSrv.add(lblPreS);
        pnlFormSrv.add(txtPrecioSrv);
        pnlNorteSrv.add(pnlFormSrv, java.awt.BorderLayout.CENTER);
        pnlBotSrv.setLayout(new java.awt.FlowLayout(1, 10, 5));
        btnRegSrv.setText("Registrar");
        btnRegSrv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegSrvActionPerformed(evt);
            }
        });
        pnlBotSrv.add(btnRegSrv);
        btnModSrv.setText("Modificar");
        btnModSrv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModSrvActionPerformed(evt);
            }
        });
        pnlBotSrv.add(btnModSrv);
        btnEliSrv.setText("Eliminar");
        btnEliSrv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliSrvActionPerformed(evt);
            }
        });
        pnlBotSrv.add(btnEliSrv);
        pnlNorteSrv.add(pnlBotSrv, java.awt.BorderLayout.SOUTH);
        pnlServicios.add(pnlNorteSrv, java.awt.BorderLayout.NORTH);
        spServicios.setViewportView(tbServicios);
        pnlServicios.add(spServicios, java.awt.BorderLayout.CENTER);
        tabsSP.addTab("Servicios de Acabado", pnlServicios);
        pnlPaquetes.setLayout(new java.awt.BorderLayout(8, 8));
        pnlFormPaq.setBorder(javax.swing.BorderFactory.createTitledBorder("Crear Paquete Promocional"));
        pnlFormPaq.setLayout(new java.awt.GridLayout(3, 4, 6, 6));
        lblCodP.setText("Codigo:");
        pnlFormPaq.add(lblCodP);
        pnlFormPaq.add(txtCodPaq);
        lblNomP.setText("Nombre Paquete:");
        pnlFormPaq.add(lblNomP);
        pnlFormPaq.add(txtNomPaq);
        lblPreP.setText("Precio Cerrado (S/):");
        pnlFormPaq.add(lblPreP);
        pnlFormPaq.add(txtPrecioPaq);
        lblPrP.setText("Prenda incluida:");
        pnlFormPaq.add(lblPrP);
        pnlFormPaq.add(cboPrendaPaq);
        lblSrP.setText("Servicio incluido:");
        pnlFormPaq.add(lblSrP);
        pnlFormPaq.add(cboSrvPaq);
        lblAccP.setText("Accion:");
        pnlFormPaq.add(lblAccP);
        btnCrearPaq.setText("Registrar Paquete");
        btnCrearPaq.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCrearPaqActionPerformed(evt);
            }
        });
        pnlFormPaq.add(btnCrearPaq);
        pnlPaquetes.add(pnlFormPaq, java.awt.BorderLayout.NORTH);
        spPaquetes.setViewportView(tbPaquetes);
        pnlPaquetes.add(spPaquetes, java.awt.BorderLayout.CENTER);
        tabsSP.addTab("Paquetes Promocionales", pnlPaquetes);
        getContentPane().add(tabsSP, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

private void btnRegSrvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegSrvActionPerformed
        guardarServicio(true);
    }//GEN-LAST:event_btnRegSrvActionPerformed

    private void btnModSrvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModSrvActionPerformed
        guardarServicio(false);
    }//GEN-LAST:event_btnModSrvActionPerformed

    private void btnEliSrvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliSrvActionPerformed
        if (gestionSP.eliminarServicio(txtCodSrv.getText().trim())) {
            listarServicios();
            cargarCombosPaquete();
            JOptionPane.showMessageDialog(this, "Servicio eliminado.");
        } else {
            JOptionPane.showMessageDialog(this, "No se encontro el servicio.");
        }
    }//GEN-LAST:event_btnEliSrvActionPerformed

    private void btnCrearPaqActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearPaqActionPerformed
        try {
            String cod = txtCodPaq.getText().trim();
            String nom = txtNomPaq.getText().trim();
            double precio = Double.parseDouble(txtPrecioPaq.getText().trim());
            Prenda pr = (Prenda) cboPrendaPaq.getSelectedItem();
            ServicioAcabado srv = (ServicioAcabado) cboSrvPaq.getSelectedItem();
            if (cod.isEmpty() || nom.isEmpty() || pr == null) {
                JOptionPane.showMessageDialog(this, "Complete codigo, nombre y prenda.");
                return;
            }
            PaquetePromocional paq = new PaquetePromocional(cod, nom, precio);
            paq.agregarPrenda(pr);
            if (srv != null) paq.agregarServicio(srv);
            if (gestionSP.registrarPaquete(paq)) {
                listarPaquetes();
                JOptionPane.showMessageDialog(this, "Paquete promocional registrado.");
            } else {
                JOptionPane.showMessageDialog(this, "Codigo de paquete duplicado o arreglo lleno.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un precio promocional valido.");
        }
    }//GEN-LAST:event_btnCrearPaqActionPerformed

    private void cargarCombosPaquete() {
        cboPrendaPaq.removeAllItems();
        for (int i = 0; i < gestionPrenda.obtenerTotalPrendas(); i++) {
            Prenda p = gestionPrenda.obtenerPrendas()[i];
            if (p.estaActivo()) cboPrendaPaq.addItem(p);
        }
        cboSrvPaq.removeAllItems();
        for (int i = 0; i < gestionSP.obtenerTotalServicios(); i++) {
            cboSrvPaq.addItem(gestionSP.obtenerServicios()[i]);
        }
    }

    private void guardarServicio(boolean esNuevo) {
        try {
            ServicioAcabado srv = new ServicioAcabado(txtCodSrv.getText().trim(), txtNomSrv.getText().trim(),
                    txtDescSrv.getText().trim(), Double.parseDouble(txtPrecioSrv.getText().trim()));
            boolean ok = esNuevo ? gestionSP.registrarServicio(srv) : gestionSP.actualizarServicio(srv);
            if (ok) {
                listarServicios();
                cargarCombosPaquete();
                JOptionPane.showMessageDialog(this, esNuevo ? "Servicio registrado." : "Servicio actualizado.");
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo guardar el servicio.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un precio valido.");
        }
    }

    private void listarServicios() {
        modServicios.setRowCount(0);
        for (int i = 0; i < gestionSP.obtenerTotalServicios(); i++) {
            ServicioAcabado s = gestionSP.obtenerServicios()[i];
            modServicios.addRow(new Object[]{s.getCodigo(), s.getNombre(), s.getDescripcion(), String.format("S/ %.2f", s.getPrecioPorPrenda())});
        }
    }

    private void listarPaquetes() {
        modPaquetes.setRowCount(0);
        for (int i = 0; i < gestionSP.obtenerTotalPaquetes(); i++) {
            PaquetePromocional p = gestionSP.obtenerPaquetes()[i];
            modPaquetes.addRow(new Object[]{p.getCodigo(), p.getNombre(), p.getResumenContenido(), String.format("S/ %.2f", p.getPrecioPromocional())});
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTabbedPane tabsSP;
    private javax.swing.JPanel pnlServicios;
    private javax.swing.JPanel pnlNorteSrv;
    private javax.swing.JPanel pnlFormSrv;
    private javax.swing.JLabel lblCodS;
    private javax.swing.JTextField txtCodSrv;
    private javax.swing.JLabel lblNomS;
    private javax.swing.JTextField txtNomSrv;
    private javax.swing.JLabel lblDescS;
    private javax.swing.JTextField txtDescSrv;
    private javax.swing.JLabel lblPreS;
    private javax.swing.JTextField txtPrecioSrv;
    private javax.swing.JPanel pnlBotSrv;
    private javax.swing.JButton btnRegSrv;
    private javax.swing.JButton btnModSrv;
    private javax.swing.JButton btnEliSrv;
    private javax.swing.JScrollPane spServicios;
    private javax.swing.JTable tbServicios;
    private javax.swing.JPanel pnlPaquetes;
    private javax.swing.JPanel pnlFormPaq;
    private javax.swing.JLabel lblCodP;
    private javax.swing.JTextField txtCodPaq;
    private javax.swing.JLabel lblNomP;
    private javax.swing.JTextField txtNomPaq;
    private javax.swing.JLabel lblPreP;
    private javax.swing.JTextField txtPrecioPaq;
    private javax.swing.JLabel lblPrP;
    private javax.swing.JComboBox<Object> cboPrendaPaq;
    private javax.swing.JLabel lblSrP;
    private javax.swing.JComboBox<Object> cboSrvPaq;
    private javax.swing.JLabel lblAccP;
    private javax.swing.JButton btnCrearPaq;
    private javax.swing.JScrollPane spPaquetes;
    private javax.swing.JTable tbPaquetes;
    // End of variables declaration//GEN-END:variables
}
