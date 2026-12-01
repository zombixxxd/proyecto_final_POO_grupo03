package gestion;

import clases.PaquetePromocional;
import clases.Prenda;
import clases.ServicioAcabado;

/**
 * Integrante 3 - RF04
 * Gestiona servicios de acabado y paquetes promocionales en arreglos de objetos.
 */
public class GestionServicioPaquete {

    private ServicioAcabado[] servicios;
    private int totalServicios;

    private PaquetePromocional[] paquetes;
    private int totalPaquetes;

    public GestionServicioPaquete(GestionPrenda gestionPrenda) {
        servicios = new ServicioAcabado[30];
        totalServicios = 0;
        paquetes = new PaquetePromocional[30];
        totalPaquetes = 0;

        // Servicios precargados
        ServicioAcabado s1 = new ServicioAcabado("SRV01", "Estampado Serigrafico", "Estampado frontal a 2 colores", 4.50);
        ServicioAcabado s2 = new ServicioAcabado("SRV02", "Bordado de Logo", "Bordado computarizado en pecho", 6.00);
        ServicioAcabado s3 = new ServicioAcabado("SRV03", "Empaque Personalizado", "Bolsa individual con etiqueta de marca", 2.00);
        registrarServicio(s1);
        registrarServicio(s2);
        registrarServicio(s3);

        // Paquetes precargados usando prendas y servicios existentes
        Prenda polo = gestionPrenda.buscarPorCodigo("PR001");
        Prenda jean = gestionPrenda.buscarPorCodigo("PR002");
        Prenda casaca = gestionPrenda.buscarPorCodigo("PR003");

        PaquetePromocional p1 = new PaquetePromocional("PAQ01", "Uniforme Escolar Completo", 950.00);
        if (polo != null) p1.agregarPrenda(polo);
        if (casaca != null) p1.agregarPrenda(casaca);
        p1.agregarServicio(s2);
        registrarPaquete(p1);

        PaquetePromocional p2 = new PaquetePromocional("PAQ02", "Kit Corporativo", 1200.00);
        if (polo != null) p2.agregarPrenda(polo);
        if (jean != null) p2.agregarPrenda(jean);
        p2.agregarServicio(s2);
        p2.agregarServicio(s3);
        registrarPaquete(p2);
    }

    // --- SERVICIOS ---
    public ServicioAcabado buscarServicioPorCodigo(String codigo) {
        for (int i = 0; i < totalServicios; i++) {
            if (servicios[i].getCodigo().equalsIgnoreCase(codigo)) {
                return servicios[i];
            }
        }
        return null;
    }

    public boolean registrarServicio(ServicioAcabado srv) {
        if (totalServicios == servicios.length || buscarServicioPorCodigo(srv.getCodigo()) != null) {
            return false;
        }
        servicios[totalServicios] = srv;
        totalServicios++;
        return true;
    }

    public boolean actualizarServicio(ServicioAcabado srv) {
        for (int i = 0; i < totalServicios; i++) {
            if (servicios[i].getCodigo().equalsIgnoreCase(srv.getCodigo())) {
                servicios[i].setNombre(srv.getNombre());
                servicios[i].setDescripcion(srv.getDescripcion());
                servicios[i].setPrecioPorPrenda(srv.getPrecioPorPrenda());
                return true;
            }
        }
        return false;
    }

    public boolean eliminarServicio(String codigo) {
        for (int i = 0; i < totalServicios; i++) {
            if (servicios[i].getCodigo().equalsIgnoreCase(codigo)) {
                for (int j = i; j < totalServicios - 1; j++) {
                    servicios[j] = servicios[j + 1];
                }
                servicios[totalServicios - 1] = null;
                totalServicios--;
                return true;
            }
        }
        return false;
    }

    // --- PAQUETES ---
    public PaquetePromocional buscarPaquetePorCodigo(String codigo) {
        for (int i = 0; i < totalPaquetes; i++) {
            if (paquetes[i].getCodigo().equalsIgnoreCase(codigo)) {
                return paquetes[i];
            }
        }
        return null;
    }

    public boolean registrarPaquete(PaquetePromocional paq) {
        if (totalPaquetes == paquetes.length || buscarPaquetePorCodigo(paq.getCodigo()) != null) {
            return false;
        }
        paquetes[totalPaquetes] = paq;
        totalPaquetes++;
        return true;
    }

    public boolean eliminarPaquete(String codigo) {
        for (int i = 0; i < totalPaquetes; i++) {
            if (paquetes[i].getCodigo().equalsIgnoreCase(codigo)) {
                for (int j = i; j < totalPaquetes - 1; j++) {
                    paquetes[j] = paquetes[j + 1];
                }
                paquetes[totalPaquetes - 1] = null;
                totalPaquetes--;
                return true;
            }
        }
        return false;
    }

    public ServicioAcabado[] obtenerServicios() {
        return servicios;
    }

    public int obtenerTotalServicios() {
        return totalServicios;
    }

    public PaquetePromocional[] obtenerPaquetes() {
        return paquetes;
    }

    public int obtenerTotalPaquetes() {
        return totalPaquetes;
    }
}
