package gui;

import clases.Empleado;
import gestion.GestionCliente;
import gestion.GestionComprobante;
import gestion.GestionEmpleado;
import gestion.GestionInventario;
import gestion.GestionPedido;
import gestion.GestionPrenda;
import gestion.GestionServicioPaquete;
import utilitario.EscritorioPersonalizado;

public class frmPrincipal extends javax.swing.JFrame {

    private EscritorioPersonalizado escritorio;
    private Empleado empleadoActual;

    private GestionEmpleado gestionEmpleado;
    private GestionPrenda gestionPrenda;
    private GestionInventario gestionInventario;
    private GestionCliente gestionCliente;
    private GestionServicioPaquete gestionServicioPaquete;
    private GestionPedido gestionPedido;
    private GestionComprobante gestionComprobante;

    public frmPrincipal(Empleado empleadoActual, GestionEmpleado gestionEmpleado) {
        this.empleadoActual = empleadoActual;
        this.gestionEmpleado = gestionEmpleado;
        this.gestionPrenda = new GestionPrenda();
        this.gestionInventario = new GestionInventario();
        this.gestionCliente = new GestionCliente();
        this.gestionServicioPaquete = new GestionServicioPaquete(gestionPrenda);
        this.gestionPedido = new GestionPedido(gestionInventario, gestionCliente,
                gestionEmpleado, gestionPrenda, gestionServicioPaquete);
        this.gestionComprobante = new GestionComprobante();

        initComponents();
        setTitle(".: Sistema de Gestion Textil Gamarra - Usuario: "
                + empleadoActual.getNombreCompleto() + " [" + empleadoActual.getRol() + "] :.");
        escritorio = new EscritorioPersonalizado();
        setContentPane(escritorio);
        cargarPermisos();
    }

    private void cargarPermisos() {
        String rol = empleadoActual.getRol();
        if (rol.equalsIgnoreCase("Administrador")) {
            mnMantenimiento.setVisible(true);
            mnVentas.setVisible(false);
            mnProduccion.setVisible(false);
            mnConsultas.setVisible(true);
            mnReportes.setVisible(true);
        } else if (rol.equalsIgnoreCase("Ejecutivo de Ventas")) {
            mnMantenimiento.setVisible(false);
            mnVentas.setVisible(true);
            mnProduccion.setVisible(true);
            mnConsultas.setVisible(true);
            mnReportes.setVisible(true);
        } else if (rol.equalsIgnoreCase("Jefe de Produccion")) {
            mnMantenimiento.setVisible(false);
            mnVentas.setVisible(false);
            mnProduccion.setVisible(true);
            mnConsultas.setVisible(true);
            mnReportes.setVisible(true);
        }
        mnSesion.setVisible(true);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        menuBar = new javax.swing.JMenuBar();
        mnMantenimiento = new javax.swing.JMenu();
        mnitmEmpleados = new javax.swing.JMenuItem();
        mnitmPrendas = new javax.swing.JMenuItem();
        mnitmTelasInsumos = new javax.swing.JMenuItem();
        mnitmServiciosPaquetes = new javax.swing.JMenuItem();
        mnVentas = new javax.swing.JMenu();
        mnitmClientes = new javax.swing.JMenuItem();
        mnitmPedidos = new javax.swing.JMenuItem();
        mnitmFacturacion = new javax.swing.JMenuItem();
        mnProduccion = new javax.swing.JMenu();
        mnitmControlProd = new javax.swing.JMenuItem();
        mnitmTablero = new javax.swing.JMenuItem();
        mnConsultas = new javax.swing.JMenu();
        mnitmConsultarStock = new javax.swing.JMenuItem();
        mnReportes = new javax.swing.JMenu();
        mnitmReportes = new javax.swing.JMenuItem();
        mnSesion = new javax.swing.JMenu();
        mnitmCambiarUsuario = new javax.swing.JMenuItem();
        mnitmSalirSistema = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle(".: Sistema de Gestion Textil Gamarra :.");

        mnMantenimiento.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/mantenimiento.png"))); // NOI18N
        mnMantenimiento.setText("Mantenimiento");

        mnitmEmpleados.setText("Gestion de Empleados (RF01)");
        mnitmEmpleados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnitmEmpleadosActionPerformed(evt);
            }
        });
        mnMantenimiento.add(mnitmEmpleados);

        mnitmPrendas.setText("Modelos de Prendas (RF02)");
        mnitmPrendas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnitmPrendasActionPerformed(evt);
            }
        });
        mnMantenimiento.add(mnitmPrendas);

        mnitmTelasInsumos.setText("Telas e Insumos (RF04)");
        mnitmTelasInsumos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnitmTelasInsumosActionPerformed(evt);
            }
        });
        mnMantenimiento.add(mnitmTelasInsumos);

        mnitmServiciosPaquetes.setText("Servicios y Paquetes Promocionales (RF04)");
        mnitmServiciosPaquetes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnitmServiciosPaquetesActionPerformed(evt);
            }
        });
        mnMantenimiento.add(mnitmServiciosPaquetes);

        menuBar.add(mnMantenimiento);

        mnVentas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/archivo.png"))); // NOI18N
        mnVentas.setText("Ventas");

        mnitmClientes.setText("Gestion de Clientes (RF03)");
        mnitmClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnitmClientesActionPerformed(evt);
            }
        });
        mnVentas.add(mnitmClientes);

        mnitmPedidos.setText("Registrar Pedido de Produccion (RF05)");
        mnitmPedidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnitmPedidosActionPerformed(evt);
            }
        });
        mnVentas.add(mnitmPedidos);

        mnitmFacturacion.setText("Facturacion y Despacho (RF07)");
        mnitmFacturacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnitmFacturacionActionPerformed(evt);
            }
        });
        mnVentas.add(mnitmFacturacion);

        menuBar.add(mnVentas);

        mnProduccion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/update_rotation.png"))); // NOI18N
        mnProduccion.setText("Produccion");

        mnitmControlProd.setText("Control de Estado y Calidad (RF06)");
        mnitmControlProd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnitmControlProdActionPerformed(evt);
            }
        });
        mnProduccion.add(mnitmControlProd);

        mnitmTablero.setText("Tablero de Pedidos Activos (RF10)");
        mnitmTablero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnitmTableroActionPerformed(evt);
            }
        });
        mnProduccion.add(mnitmTablero);

        menuBar.add(mnProduccion);

        mnConsultas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/consultar.png"))); // NOI18N
        mnConsultas.setText("Consultas");

        mnitmConsultarStock.setText("Consultar Stock de Telas por Tipo y Color (RF10)");
        mnitmConsultarStock.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnitmConsultarStockActionPerformed(evt);
            }
        });
        mnConsultas.add(mnitmConsultarStock);

        menuBar.add(mnConsultas);

        mnReportes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/reporte.png"))); // NOI18N
        mnReportes.setText("Reportes");

        mnitmReportes.setText("Reportes Gerenciales (RF08)");
        mnitmReportes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnitmReportesActionPerformed(evt);
            }
        });
        mnReportes.add(mnitmReportes);

        menuBar.add(mnReportes);

        mnSesion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/cerrar.png"))); // NOI18N
        mnSesion.setText("Salir");

        mnitmCambiarUsuario.setText("Cerrar Sesion (Cambiar Rol)");
        mnitmCambiarUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnitmCambiarUsuarioActionPerformed(evt);
            }
        });
        mnSesion.add(mnitmCambiarUsuario);

        mnitmSalirSistema.setText("Salir del Sistema");
        mnitmSalirSistema.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnitmSalirSistemaActionPerformed(evt);
            }
        });
        mnSesion.add(mnitmSalirSistema);

        menuBar.add(mnSesion);

        setJMenuBar(menuBar);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void mnitmEmpleadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmEmpleadosActionPerformed
        frmMantenimientoEmpleados frm = new frmMantenimientoEmpleados(gestionEmpleado);
        frm.setLocationRelativeTo(null);
        frm.setVisible(true);
    }//GEN-LAST:event_mnitmEmpleadosActionPerformed

    private void mnitmPrendasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmPrendasActionPerformed
        frmMantenimientoPrendas frm = new frmMantenimientoPrendas(gestionPrenda);
        frm.setLocationRelativeTo(null);
        frm.setVisible(true);
    }//GEN-LAST:event_mnitmPrendasActionPerformed

    private void mnitmTelasInsumosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmTelasInsumosActionPerformed
        frmMantenimientoTelasInsumos frm = new frmMantenimientoTelasInsumos(gestionInventario);
        frm.setLocationRelativeTo(null);
        frm.setVisible(true);
    }//GEN-LAST:event_mnitmTelasInsumosActionPerformed

    private void mnitmServiciosPaquetesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmServiciosPaquetesActionPerformed
        frmMantenimientoServiciosPaquetes frm = new frmMantenimientoServiciosPaquetes(gestionServicioPaquete, gestionPrenda);
        frm.setLocationRelativeTo(null);
        frm.setVisible(true);
    }//GEN-LAST:event_mnitmServiciosPaquetesActionPerformed

    private void mnitmClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmClientesActionPerformed
        frmMantenimientoClientes frm = new frmMantenimientoClientes(gestionCliente);
        frm.setLocationRelativeTo(null);
        frm.setVisible(true);
    }//GEN-LAST:event_mnitmClientesActionPerformed

    private void mnitmPedidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmPedidosActionPerformed
        frmRegistrarPedido frm = new frmRegistrarPedido(gestionPedido, gestionCliente,
                gestionPrenda, gestionServicioPaquete, empleadoActual);
        frm.setLocationRelativeTo(null);
        frm.setVisible(true);
    }//GEN-LAST:event_mnitmPedidosActionPerformed

    private void mnitmFacturacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmFacturacionActionPerformed
        frmFacturacion frm = new frmFacturacion(gestionPedido, gestionComprobante);
        frm.setLocationRelativeTo(null);
        frm.setVisible(true);
    }//GEN-LAST:event_mnitmFacturacionActionPerformed

    private void mnitmControlProdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmControlProdActionPerformed
        frmControlProduccion frm = new frmControlProduccion(gestionPedido, empleadoActual);
        frm.setLocationRelativeTo(null);
        frm.setVisible(true);
    }//GEN-LAST:event_mnitmControlProdActionPerformed

    private void mnitmTableroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmTableroActionPerformed
        frmTableroPedidos frm = new frmTableroPedidos(gestionPedido);
        frm.setLocationRelativeTo(null);
        frm.setVisible(true);
    }//GEN-LAST:event_mnitmTableroActionPerformed

    private void mnitmConsultarStockActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmConsultarStockActionPerformed
        frmConsultarStock frm = new frmConsultarStock(gestionInventario);
        frm.setLocationRelativeTo(null);
        frm.setVisible(true);
    }//GEN-LAST:event_mnitmConsultarStockActionPerformed

    private void mnitmReportesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmReportesActionPerformed
        frmReportes frm = new frmReportes(gestionInventario, gestionPedido, gestionComprobante, gestionEmpleado);
        frm.setLocationRelativeTo(null);
        frm.setVisible(true);
    }//GEN-LAST:event_mnitmReportesActionPerformed

    private void mnitmCambiarUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmCambiarUsuarioActionPerformed
        frmLogin login = new frmLogin(gestionEmpleado);
        login.setVisible(true);
        dispose();
    }//GEN-LAST:event_mnitmCambiarUsuarioActionPerformed

    private void mnitmSalirSistemaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmSalirSistemaActionPerformed
        System.exit(0);
    }//GEN-LAST:event_mnitmSalirSistemaActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenu mnConsultas;
    private javax.swing.JMenu mnMantenimiento;
    private javax.swing.JMenu mnProduccion;
    private javax.swing.JMenu mnReportes;
    private javax.swing.JMenu mnSesion;
    private javax.swing.JMenu mnVentas;
    private javax.swing.JMenuItem mnitmCambiarUsuario;
    private javax.swing.JMenuItem mnitmClientes;
    private javax.swing.JMenuItem mnitmConsultarStock;
    private javax.swing.JMenuItem mnitmControlProd;
    private javax.swing.JMenuItem mnitmEmpleados;
    private javax.swing.JMenuItem mnitmFacturacion;
    private javax.swing.JMenuItem mnitmPedidos;
    private javax.swing.JMenuItem mnitmPrendas;
    private javax.swing.JMenuItem mnitmReportes;
    private javax.swing.JMenuItem mnitmSalirSistema;
    private javax.swing.JMenuItem mnitmServiciosPaquetes;
    private javax.swing.JMenuItem mnitmTablero;
    private javax.swing.JMenuItem mnitmTelasInsumos;
    // End of variables declaration//GEN-END:variables
}
