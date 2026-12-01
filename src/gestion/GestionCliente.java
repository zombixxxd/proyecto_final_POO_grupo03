package gestion;

import clases.Cliente;
import clases.ClienteInstitucional;
import clases.ClienteMayorista;
import clases.ClienteMinorista;


public class GestionCliente {

    private Cliente[] clientes;
    private int totalClientes;

    public GestionCliente() {
        clientes = new Cliente[50];
        totalClientes = 0;

        registrar(new ClienteMinorista("45123456", "Tienda Moda Urbana EIRL", "987654321",
                "ventas@modaurbana.pe", "Jr. Gamarra 450, La Victoria"));
        registrar(new ClienteMayorista("20512345678", "Distribuidora Textil Lima SAC", "998877665",
                "compras@textillima.pe", "Av. Isabel La Catolica 820, La Victoria"));
        registrar(new ClienteInstitucional("20601122334", "Colegio San Agustin de Lima", "014321122",
                "logistica@sanagustin.edu.pe", "Av. Javier Prado Este 1200, San Borja"));
    }

    public Cliente buscarPorDocumento(String documento) {
        for (int i = 0; i < totalClientes; i++) {
            if (clientes[i].getDocumento().equalsIgnoreCase(documento)) {
                return clientes[i];
            }
        }
        return null;
    }

    public boolean registrar(Cliente cliente) {
        if (totalClientes == clientes.length || buscarPorDocumento(cliente.getDocumento()) != null) {
            return false;
        }
        clientes[totalClientes] = cliente;
        totalClientes++;
        return true;
    }

    public boolean actualizar(Cliente cliente) {
        for (int i = 0; i < totalClientes; i++) {
            if (clientes[i].getDocumento().equalsIgnoreCase(cliente.getDocumento())) {
                clientes[i] = cliente;
                return true;
            }
        }
        return false;
    }

    public boolean eliminar(String documento) {
        for (int i = 0; i < totalClientes; i++) {
            if (clientes[i].getDocumento().equalsIgnoreCase(documento)) {
                for (int j = i; j < totalClientes - 1; j++) {
                    clientes[j] = clientes[j + 1];
                }
                clientes[totalClientes - 1] = null;
                totalClientes--;
                return true;
            }
        }
        return false;
    }

    public Cliente[] obtenerClientes() {
        return clientes;
    }

    public int obtenerTotalClientes() {
        return totalClientes;
    }
}
