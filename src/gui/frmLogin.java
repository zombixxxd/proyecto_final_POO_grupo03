package gui;

import clases.Empleado;
import gestion.GestionEmpleado;
import java.awt.SystemColor;
import javax.swing.JFrame;
import javax.swing.JOptionPane;


public class frmLogin extends javax.swing.JFrame {

    private GestionEmpleado gestionEmpleado;

    public frmLogin() {
        this(new GestionEmpleado());
    }

    public frmLogin(GestionEmpleado gestionEmpleado) {
        this.gestionEmpleado = gestionEmpleado;
        initComponents();
        getContentPane().setBackground(SystemColor.activeCaption);
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCentro = new javax.swing.JPanel();
        lblImagen = new javax.swing.JLabel();
        pnlCampos = new javax.swing.JPanel();
        lblUsuario = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        lblContrasenia = new javax.swing.JLabel();
        txtContrasenia = new javax.swing.JPasswordField();
        pnlBotones = new javax.swing.JPanel();
        btnAceptar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle(".: Autenticacion de Usuario - Textil Gamarra :.");
        getContentPane().setLayout(new java.awt.BorderLayout(10, 10));

        pnlCentro.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 10, 20));
        pnlCentro.setOpaque(false);
        pnlCentro.setLayout(new java.awt.BorderLayout(15, 10));

        lblImagen.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/llaves.png"))); // NOI18N
        pnlCentro.add(lblImagen, java.awt.BorderLayout.WEST);

        pnlCampos.setOpaque(false);
        pnlCampos.setLayout(new java.awt.GridLayout(4, 1, 5, 5));

        lblUsuario.setText("Usuario:");
        pnlCampos.add(lblUsuario);
        pnlCampos.add(txtUsuario);

        lblContrasenia.setText("Contrasena:");
        pnlCampos.add(lblContrasenia);
        pnlCampos.add(txtContrasenia);

        pnlCentro.add(pnlCampos, java.awt.BorderLayout.CENTER);

        getContentPane().add(pnlCentro, java.awt.BorderLayout.CENTER);

        pnlBotones.setOpaque(false);
        pnlBotones.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 15, 10));

        btnAceptar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/vcsnormal.png"))); // NOI18N
        btnAceptar.setText("Aceptar");
        btnAceptar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAceptarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnAceptar);

        btnCancelar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/cerrar.png"))); // NOI18N
        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnCancelar);

        getContentPane().add(pnlBotones, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAceptarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAceptarActionPerformed
        String desUsuario = txtUsuario.getText().trim();
        String desClave = new String(txtContrasenia.getPassword()).trim();

        if (desUsuario.equals("")) {
            JOptionPane.showMessageDialog(this, "Ingrese el usuario.");
            txtUsuario.requestFocus();
            return;
        }
        if (desClave.equals("")) {
            JOptionPane.showMessageDialog(this, "Ingrese la contrasena.");
            txtContrasenia.requestFocus();
            return;
        }

        Empleado emp = gestionEmpleado.validarLogin(desUsuario, desClave);
        if (emp != null) {
            frmPrincipal frm = new frmPrincipal(emp, gestionEmpleado);
            frm.setExtendedState(JFrame.MAXIMIZED_BOTH);
            frm.setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Acceso denegado: usuario o contrasena incorrectos.",
                    "Error de acceso", JOptionPane.ERROR_MESSAGE);
            txtContrasenia.setText("");
            txtUsuario.requestFocus();
        }
    }//GEN-LAST:event_btnAceptarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btnCancelarActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmLogin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAceptar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JLabel lblContrasenia;
    private javax.swing.JLabel lblImagen;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JPanel pnlBotones;
    private javax.swing.JPanel pnlCampos;
    private javax.swing.JPanel pnlCentro;
    private javax.swing.JPasswordField txtContrasenia;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
