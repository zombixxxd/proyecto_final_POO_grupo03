package gui;

import clases.Empleado;
import gestion.GestionEmpleado;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class frmMantenimientoEmpleados extends javax.swing.JFrame {

private GestionEmpleado gestionEmpleado;
    private DefaultTableModel modelo;

public frmMantenimientoEmpleados(GestionEmpleado gestionEmpleado) {
        this.gestionEmpleado = gestionEmpleado;
        initComponents();
        modelo = new DefaultTableModel(new String[]{"DNI", "Nombres", "Apellidos", "Usuario", "Rol"}, 0);
        tbEmpleados.setModel(modelo);
        listarEmpleados();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlNorte = new javax.swing.JPanel();
        pnlForm = new javax.swing.JPanel();
        lblDni = new javax.swing.JLabel();
        txtDni = new javax.swing.JTextField();
        lblNombres = new javax.swing.JLabel();
        txtNombres = new javax.swing.JTextField();
        lblApellidos = new javax.swing.JLabel();
        txtApellidos = new javax.swing.JTextField();
        lblUsuario = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        lblClave = new javax.swing.JLabel();
        txtClave = new javax.swing.JTextField();
        lblRol = new javax.swing.JLabel();
        cboRol = new javax.swing.JComboBox<>();
        pnlBotones = new javax.swing.JPanel();
        btnBuscar = new javax.swing.JButton();
        btnRegistrar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        spEmpleados = new javax.swing.JScrollPane();
        tbEmpleados = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle(".: Mantenimiento de Empleados (RF01) :.");
        getContentPane().setLayout(new java.awt.BorderLayout(10, 10));

        pnlNorte.setLayout(new java.awt.BorderLayout(0, 5));

        pnlForm.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del Empleado"));
        pnlForm.setLayout(new java.awt.GridLayout(3, 4, 8, 8));

        lblDni.setText("DNI:");
        pnlForm.add(lblDni);
        pnlForm.add(txtDni);

        lblNombres.setText("Nombres:");
        pnlForm.add(lblNombres);
        pnlForm.add(txtNombres);

        lblApellidos.setText("Apellidos:");
        pnlForm.add(lblApellidos);
        pnlForm.add(txtApellidos);

        lblUsuario.setText("Usuario:");
        pnlForm.add(lblUsuario);
        pnlForm.add(txtUsuario);

        lblClave.setText("Contrasena:");
        pnlForm.add(lblClave);
        pnlForm.add(txtClave);

        lblRol.setText("Rol:");
        pnlForm.add(lblRol);

        cboRol.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Administrador", "Ejecutivo de Ventas", "Jefe de Produccion" }));
        pnlForm.add(cboRol);

        pnlNorte.add(pnlForm, java.awt.BorderLayout.CENTER);

        pnlBotones.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 5));

        btnBuscar.setText("Buscar por DNI");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnBuscar);

        btnRegistrar.setText("Registrar");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnRegistrar);

        btnActualizar.setText("Modificar");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnActualizar);

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnEliminar);

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnLimpiar);

        pnlNorte.add(pnlBotones, java.awt.BorderLayout.SOUTH);

        getContentPane().add(pnlNorte, java.awt.BorderLayout.NORTH);

        tbEmpleados.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbEmpleadosMouseClicked(evt);
            }
        });
        spEmpleados.setViewportView(tbEmpleados);

        getContentPane().add(spEmpleados, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        String dni = txtDni.getText().trim();
        Empleado emp = gestionEmpleado.buscarPorDni(dni);
        if (emp != null) {
            txtNombres.setText(emp.getNombres());
            txtApellidos.setText(emp.getApellidos());
            txtUsuario.setText(emp.getUsuario());
            txtClave.setText(emp.getClave());
            cboRol.setSelectedItem(emp.getRol());
        } else {
            JOptionPane.showMessageDialog(this, "No se encontro el empleado con DNI " + dni);
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        String dni = txtDni.getText().trim();
        String nombres = txtNombres.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String usuario = txtUsuario.getText().trim();
        String clave = txtClave.getText().trim();
        String rol = cboRol.getSelectedItem().toString();
        if (dni.isEmpty() || nombres.isEmpty() || apellidos.isEmpty() || usuario.isEmpty() || clave.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.");
            return;
        }
        String res = gestionEmpleado.registrarConMensaje(new Empleado(dni, nombres, apellidos, usuario, clave, rol));
        if (res.equals("OK")) {
            listarEmpleados();
            limpiar();
            JOptionPane.showMessageDialog(this, "Empleado registrado correctamente.");
        } else {
            JOptionPane.showMessageDialog(this, res, "Validacion", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        String dni = txtDni.getText().trim();
        String nombres = txtNombres.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String usuario = txtUsuario.getText().trim();
        String clave = txtClave.getText().trim();
        String rol = cboRol.getSelectedItem().toString();
        if (dni.isEmpty() || nombres.isEmpty() || apellidos.isEmpty() || usuario.isEmpty() || clave.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos obligatorios.");
            return;
        }
        String res = gestionEmpleado.actualizarConMensaje(new Empleado(dni, nombres, apellidos, usuario, clave, rol));
        if (res.equals("OK")) {
            listarEmpleados();
            limpiar();
            JOptionPane.showMessageDialog(this, "Empleado modificado correctamente.");
        } else {
            JOptionPane.showMessageDialog(this, res, "Error", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        if (gestionEmpleado.eliminar(txtDni.getText().trim())) {
            listarEmpleados();
            limpiar();
            JOptionPane.showMessageDialog(this, "Empleado eliminado.");
        } else {
            JOptionPane.showMessageDialog(this, "No se encontro el empleado a eliminar.");
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void tbEmpleadosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbEmpleadosMouseClicked
        int fila = tbEmpleados.getSelectedRow();
        if (fila >= 0) {
            Empleado emp = gestionEmpleado.buscarPorDni(tbEmpleados.getValueAt(fila, 0).toString());
            if (emp != null) {
                txtDni.setText(emp.getDni());
                txtNombres.setText(emp.getNombres());
                txtApellidos.setText(emp.getApellidos());
                txtUsuario.setText(emp.getUsuario());
                txtClave.setText(emp.getClave());
                cboRol.setSelectedItem(emp.getRol());
            }
        }
    }//GEN-LAST:event_tbEmpleadosMouseClicked

    private void listarEmpleados() {
        modelo.setRowCount(0);
        for (int i = 0; i < gestionEmpleado.obtenerTotalEmpleados(); i++) {
            Empleado emp = gestionEmpleado.obtenerEmpleados()[i];
            modelo.addRow(new Object[]{emp.getDni(), emp.getNombres(), emp.getApellidos(), emp.getUsuario(), emp.getRol()});
        }
    }

    private void limpiar() {
        txtDni.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtUsuario.setText("");
        txtClave.setText("");
        txtDni.requestFocus();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<String> cboRol;
    private javax.swing.JLabel lblApellidos;
    private javax.swing.JLabel lblClave;
    private javax.swing.JLabel lblDni;
    private javax.swing.JLabel lblNombres;
    private javax.swing.JLabel lblRol;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JPanel pnlBotones;
    private javax.swing.JPanel pnlForm;
    private javax.swing.JPanel pnlNorte;
    private javax.swing.JScrollPane spEmpleados;
    private javax.swing.JTable tbEmpleados;
    private javax.swing.JTextField txtApellidos;
    private javax.swing.JTextField txtClave;
    private javax.swing.JTextField txtDni;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
