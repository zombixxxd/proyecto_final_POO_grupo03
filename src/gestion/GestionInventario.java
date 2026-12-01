
package gestion;
import clases.Insumo;
import clases.Tela;

public class GestionInventario {

    private Tela[] telas;
    private int totalTelas;

    private Insumo[] insumos;
    private int totalInsumos;

    public GestionInventario() {
        telas = new Tela[50];
        totalTelas = 0;
        insumos = new Insumo[50];
        totalInsumos = 0;

        // Telas precargadas
        registrarTela(new Tela("T001", "Jersey Algodon Pima", "Negro", 350.0, 100.0, 18.00));
        registrarTela(new Tela("T002", "Jersey Algodon Pima", "Blanco", 80.0, 100.0, 17.50)); // Bajo stock minimo
        registrarTela(new Tela("T003", "Denim 12oz", "Azul", 420.0, 120.0, 24.00));
        registrarTela(new Tela("T004", "Taslan Impermeable", "Azul Marino", 260.0, 80.0, 22.00));

        // Insumos precargados
        registrarInsumo(new Insumo("IN001", "Botones Metalicos", 2000, 500, 0.35));
        registrarInsumo(new Insumo("IN002", "Cierres Reforzados", 1200, 400, 1.80));
        registrarInsumo(new Insumo("IN003", "Etiquetas Tejidas", 3000, 800, 0.20));
        registrarInsumo(new Insumo("IN004", "Hilos Industriales", 2500, 600, 0.50));
        registrarInsumo(new Insumo("IN005", "Broches de Presion", 180, 300, 0.45)); // Bajo stock minimo
    }

    // --- TELAS ---
    public Tela buscarTelaPorCodigo(String codigo) {
        for (int i = 0; i < totalTelas; i++) {
            if (telas[i].getCodigo().equalsIgnoreCase(codigo)) {
                return telas[i];
            }
        }
        return null;
    }

    public Tela buscarTelaPorTipoYColor(String tipo, String color) {
        for (int i = 0; i < totalTelas; i++) {
            if (telas[i].getTipo().equalsIgnoreCase(tipo) && telas[i].getColor().equalsIgnoreCase(color)) {
                return telas[i];
            }
        }
        return null;
    }

    public boolean registrarTela(Tela tela) {
        if (totalTelas == telas.length || buscarTelaPorCodigo(tela.getCodigo()) != null) {
            return false;
        }
        telas[totalTelas] = tela;
        totalTelas++;
        return true;
    }

    public boolean actualizarTela(Tela tela) {
        for (int i = 0; i < totalTelas; i++) {
            if (telas[i].getCodigo().equalsIgnoreCase(tela.getCodigo())) {
                telas[i].setTipo(tela.getTipo());
                telas[i].setColor(tela.getColor());
                telas[i].setMetrosStock(tela.getMetrosStock());
                telas[i].setStockMinimo(tela.getStockMinimo());
                telas[i].setCostoPorMetro(tela.getCostoPorMetro());
                return true;
            }
        }
        return false;
    }

    public boolean eliminarTela(String codigo) {
        for (int i = 0; i < totalTelas; i++) {
            if (telas[i].getCodigo().equalsIgnoreCase(codigo)) {
                for (int j = i; j < totalTelas - 1; j++) {
                    telas[j] = telas[j + 1];
                }
                telas[totalTelas - 1] = null;
                totalTelas--;
                return true;
            }
        }
        return false;
    }

    // --- INSUMOS ---
    public Insumo buscarInsumoPorCodigo(String codigo) {
        for (int i = 0; i < totalInsumos; i++) {
            if (insumos[i].getCodigo().equalsIgnoreCase(codigo)) {
                return insumos[i];
            }
        }
        return null;
    }

    public Insumo buscarInsumoPorNombreContiene(String palabra) {
        for (int i = 0; i < totalInsumos; i++) {
            if (insumos[i].getNombre().toLowerCase().contains(palabra.toLowerCase())) {
                return insumos[i];
            }
        }
        return null;
    }

    public boolean registrarInsumo(Insumo insumo) {
        if (totalInsumos == insumos.length || buscarInsumoPorCodigo(insumo.getCodigo()) != null) {
            return false;
        }
        insumos[totalInsumos] = insumo;
        totalInsumos++;
        return true;
    }

    public boolean actualizarInsumo(Insumo insumo) {
        for (int i = 0; i < totalInsumos; i++) {
            if (insumos[i].getCodigo().equalsIgnoreCase(insumo.getCodigo())) {
                insumos[i].setNombre(insumo.getNombre());
                insumos[i].setStock(insumo.getStock());
                insumos[i].setStockMinimo(insumo.getStockMinimo());
                insumos[i].setCostoUnitario(insumo.getCostoUnitario());
                return true;
            }
        }
        return false;
    }

    public boolean eliminarInsumo(String codigo) {
        for (int i = 0; i < totalInsumos; i++) {
            if (insumos[i].getCodigo().equalsIgnoreCase(codigo)) {
                for (int j = i; j < totalInsumos - 1; j++) {
                    insumos[j] = insumos[j + 1];
                }
                insumos[totalInsumos - 1] = null;
                totalInsumos--;
                return true;
            }
        }
        return false;
    }

    public Tela[] obtenerTelas() {
        return telas;
    }

    public int obtenerTotalTelas() {
        return totalTelas;
    }

    public Insumo[] obtenerInsumos() {
        return insumos;
    }

    public int obtenerTotalInsumos() {
        return totalInsumos;
    }
}

