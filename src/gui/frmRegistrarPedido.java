package gui;

import clases.Cliente;
import clases.DetallePedido;
import clases.Empleado;
import clases.PaquetePromocional;
import clases.Pedido;
import clases.Prenda;
import clases.ServicioAcabado;
import gestion.GestionCliente;
import gestion.GestionPedido;
import gestion.GestionPrenda;
import gestion.GestionServicioPaquete;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import utilitario.Fecha;

public class frmRegistrarPedido extends javax.swing.JFrame {

private GestionPedido gestionPedido;
    private GestionCliente gestionCliente;
    private GestionPrenda gestionPrenda;
    private GestionServicioPaquete gestionServicioPaquete;
    private Empleado ejecutivoActual;
    private DefaultTableModel modDetalles;
    private DetallePedido[] detallesTemp;
    private int totalDetallesTemp;

public frmRegistrarPedido(GestionPedido gestionPedido, GestionCliente gestionCliente,
            GestionPrenda gestionPrenda, GestionServicioPaquete gestionServicioPaquete,
            Empleado ejecutivoActual) {
        this.gestionPedido = gestionPedido;
        this.gestionCliente = gestionCliente;
        this.gestionPrenda = gestionPrenda;
        this.gestionServicioPaquete = gestionServicioPaquete;
        this.ejecutivoActual = ejecutivoActual;
        this.detallesTemp = new DetallePedido[20];
        this.totalDetallesTemp = 0;
        initComponents();
        modDetalles = new DefaultTableModel(new String[]{"Modelo", "Color", "Talla", "Cantidad", "Tela + 5% Merma", "Subtotal"}, 0);
        tbDetalles.setModel(modDetalles);
        cargarCombos();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlNorte = new javax.swing.JPanel();
        pnlCabecera = new javax.swing.JPanel();
        lblCli = new javax.swing.JLabel();
        cboCliente = new javax.swing.JComboBox<>();
        lblFReg = new javax.swing.JLabel();
        txtFechaReg = new javax.swing.JTextField();
        lblFEnt = new javax.swing.JLabel();
        txtFechaEnt = new javax.swing.JTextField();
        lblLogo = new javax.swing.JLabel();
        chkUniformeLogo = new javax.swing.JCheckBox();
        lblSrv = new javax.swing.JLabel();
        cboServicio = new javax.swing.JComboBox<>();
        lblPaq = new javax.swing.JLabel();
        cboPaquete = new javax.swing.JComboBox<>();
        pnlLinea = new javax.swing.JPanel();
        lblMod = new javax.swing.JLabel();
        cboPrenda = new javax.swing.JComboBox<>();
        lblCol = new javax.swing.JLabel();
        txtColor = new javax.swing.JTextField();
        lblTal = new javax.swing.JLabel();
        cboTalla = new javax.swing.JComboBox<>();
        lblCan = new javax.swing.JLabel();
        txtCantidad = new javax.swing.JTextField();
        btnAgregarLinea = new javax.swing.JButton();
        spDetalles = new javax.swing.JScrollPane();
        tbDetalles = new javax.swing.JTable();
        pnlSur = new javax.swing.JPanel();
        btnLimpiar = new javax.swing.JButton();
        btnRegistrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle(".: Registrar Pedido de Produccion (RF05) :.");
        setPreferredSize(new java.awt.Dimension(880, 560));
        getContentPane().setLayout(new java.awt.BorderLayout(10, 10));

        pnlNorte.setLayout(new java.awt.BorderLayout(0, 5));

        pnlCabecera.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del Pedido"));
        pnlCabecera.setLayout(new java.awt.GridLayout(3, 4, 6, 6));

        lblCli.setText("Cliente:");
        pnlCabecera.add(lblCli);
        pnlCabecera.add(cboCliente);

        lblFReg.setText("Fecha Registro (dd/MM/yyyy):");
        pnlCabecera.add(lblFReg);

        txtFechaReg.setText("27/11/2026");
        pnlCabecera.add(txtFechaReg);

        lblFEnt.setText("Fecha Entrega (dd/MM/yyyy):");
        pnlCabecera.add(lblFEnt);

        txtFechaEnt.setText("10/12/2026");
        pnlCabecera.add(txtFechaEnt);

        lblLogo.setText("Uniforme con Logo:");
        pnlCabecera.add(lblLogo);

        chkUniformeLogo.setText("Aplica logo institucional");
        pnlCabecera.add(chkUniformeLogo);

        lblSrv.setText("Servicio Acabado (opcional):");
        pnlCabecera.add(lblSrv);
        pnlCabecera.add(cboServicio);

        lblPaq.setText("Paquete Promo (opcional):");
        pnlCabecera.add(lblPaq);
        pnlCabecera.add(cboPaquete);

        pnlNorte.add(pnlCabecera, java.awt.BorderLayout.NORTH);

        pnlLinea.setBorder(javax.swing.BorderFactory.createTitledBorder("Agregar Prenda al Pedido"));
        pnlLinea.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 6));

        lblMod.setText("Modelo:");
        pnlLinea.add(lblMod);
        pnlLinea.add(cboPrenda);

        lblCol.setText("Color:");
        pnlLinea.add(lblCol);

        txtColor.setText("Negro");
        txtColor.setColumns(8);
        pnlLinea.add(txtColor);

        lblTal.setText("Talla:");
        pnlLinea.add(lblTal);

        cboTalla.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "S", "M", "L", "XL" }));
        pnlLinea.add(cboTalla);

        lblCan.setText("Cantidad:");
        pnlLinea.add(lblCan);

        txtCantidad.setText("60");
        txtCantidad.setColumns(5);
        pnlLinea.add(txtCantidad);

        btnAgregarLinea.setText("Agregar Linea");
        btnAgregarLinea.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarLineaActionPerformed(evt);
            }
        });
        pnlLinea.add(btnAgregarLinea);

        pnlNorte.add(pnlLinea, java.awt.BorderLayout.SOUTH);

        getContentPane().add(pnlNorte, java.awt.BorderLayout.NORTH);

        spDetalles.setViewportView(tbDetalles);

        getContentPane().add(spDetalles, java.awt.BorderLayout.CENTER);

        pnlSur.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 10, 8));

        btnLimpiar.setText("Limpiar Lineas");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        pnlSur.add(btnLimpiar);

        btnRegistrar.setText("Validar y Registrar Pedido");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });
        pnlSur.add(btnRegistrar);

        getContentPane().add(pnlSur, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

private void btnAgregarLineaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarLineaActionPerformed
        try {
            Prenda pr = (Prenda) cboPrenda.getSelectedItem();
            String color = txtColor.getText().trim();
            String talla = cboTalla.getSelectedItem().toString();
            int cant = Integer.parseInt(txtCantidad.getText().trim());
            if (pr == null || color.isEmpty() || cant <= 0) {
                JOptionPane.showMessageDialog(this, "Complete modelo, color y cantidad mayor a 0.");
                return;
            }
            if (totalDetallesTemp < detallesTemp.length) {
                DetallePedido det = new DetallePedido(pr, color, talla, cant);
                detallesTemp[totalDetallesTemp] = det;
                totalDetallesTemp++;
                modDetalles.addRow(new Object[]{
                    pr.getNombre(), color, talla, cant,
                    String.format("%.2f m", det.calcularTelaTotalConMerma()),
                    String.format("S/ %.2f", det.calcularSubtotalVenta())
                });
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese una cantidad numerica valida.");
        }
    }//GEN-LAST:event_btnAgregarLineaActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        totalDetallesTemp = 0;
        modDetalles.setRowCount(0);
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        Cliente cli = (Cliente) cboCliente.getSelectedItem();
        Fecha fReg = Fecha.parsear(txtFechaReg.getText().trim());
        Fecha fEnt = Fecha.parsear(txtFechaEnt.getText().trim());
        if (cli == null || fReg == null || fEnt == null) {
            JOptionPane.showMessageDialog(this, "Verifique cliente y fechas en formato dd/MM/yyyy.");
            return;
        }
        Pedido ped = new Pedido(cli, ejecutivoActual, fReg, fEnt, chkUniformeLogo.isSelected());
        for (int i = 0; i < totalDetallesTemp; i++) {
            ped.agregarDetalle(detallesTemp[i]);
        }
        ServicioAcabado srv = (ServicioAcabado) cboServicio.getSelectedItem();
        if (srv != null) ped.agregarServicio(srv);
        PaquetePromocional paq = (PaquetePromocional) cboPaquete.getSelectedItem();
        if (paq != null) ped.agregarPaquete(paq);

        String resultado = gestionPedido.validarYRegistrarPedido(ped);
        if (resultado.equals("OK")) {
            String msg = "Pedido " + ped.getNumeroPedido() + " registrado en estado <<Registrado>>.\n"
                    + "Total con IGV: S/ " + String.format("%.2f", ped.calcularTotalConIGV()) + "\n"
                    + "Descuento aplicado (" + cli.getTipoCliente() + "): S/ "
                    + String.format("%.2f", ped.calcularDescuentoCliente()) + "\n"
                    + "Adelanto requerido (50%): S/ " + String.format("%.2f", ped.calcularAdelantoRequerido());
            JOptionPane.showMessageDialog(this, msg, "Pedido Registrado", JOptionPane.INFORMATION_MESSAGE);
            totalDetallesTemp = 0;
            modDetalles.setRowCount(0);
        } else {
            JOptionPane.showMessageDialog(this, "Pedido rechazado:\n" + resultado,
                    "Validacion RF05", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void cargarCombos() {
        for (int i = 0; i < gestionCliente.obtenerTotalClientes(); i++) {
            cboCliente.addItem(gestionCliente.obtenerClientes()[i]);
        }
        for (int i = 0; i < gestionPrenda.obtenerTotalPrendas(); i++) {
            Prenda p = gestionPrenda.obtenerPrendas()[i];
            if (p.estaActivo()) cboPrenda.addItem(p);
        }
        cboServicio.addItem(null);
        for (int i = 0; i < gestionServicioPaquete.obtenerTotalServicios(); i++) {
            cboServicio.addItem(gestionServicioPaquete.obtenerServicios()[i]);
        }
        cboPaquete.addItem(null);
        for (int i = 0; i < gestionServicioPaquete.obtenerTotalPaquetes(); i++) {
            cboPaquete.addItem(gestionServicioPaquete.obtenerPaquetes()[i]);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregarLinea;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<Object> cboCliente;
    private javax.swing.JComboBox<Object> cboPaquete;
    private javax.swing.JComboBox<Object> cboPrenda;
    private javax.swing.JComboBox<Object> cboServicio;
    private javax.swing.JComboBox<String> cboTalla;
    private javax.swing.JCheckBox chkUniformeLogo;
    private javax.swing.JLabel lblCan;
    private javax.swing.JLabel lblCli;
    private javax.swing.JLabel lblCol;
    private javax.swing.JLabel lblFEnt;
    private javax.swing.JLabel lblFReg;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblMod;
    private javax.swing.JLabel lblPaq;
    private javax.swing.JLabel lblSrv;
    private javax.swing.JLabel lblTal;
    private javax.swing.JPanel pnlCabecera;
    private javax.swing.JPanel pnlLinea;
    private javax.swing.JPanel pnlNorte;
    private javax.swing.JPanel pnlSur;
    private javax.swing.JScrollPane spDetalles;
    private javax.swing.JTable tbDetalles;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JTextField txtColor;
    private javax.swing.JTextField txtFechaEnt;
    private javax.swing.JTextField txtFechaReg;
    // End of variables declaration//GEN-END:variables
}
