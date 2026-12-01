
package gestion;
import clases.Casaca;
import clases.Jean;
import clases.Polo;
import clases.Prenda;

public class GestionPrenda {

    private Prenda[] prendas;
    private int totalPrendas;

    public GestionPrenda() {
        prendas = new Prenda[50];
        totalPrendas = 0;

        // Modelos iniciales precargados
        registrar(new Polo("PR001", "Polo Basico Cuello Redondo", "Jersey Algodon Pima",
                0.70, 0.80, 0.90, 1.00, 18.0, 5.50, 15.0, 32.00, "Activo"));
        registrar(new Jean("PR002", "Jean Clasico Recto", "Denim 12oz",
                1.10, 1.25, 1.35, 1.50, 24.0, 10.00, 8.50, 35.0, 75.00, "Activo"));
        registrar(new Casaca("PR003", "Casaca Corporativa Impermeable", "Taslan Impermeable",
                1.30, 1.45, 1.60, 1.75, 22.0, 14.00, 9.00, 7.50, 45.0, 98.00, "Activo"));
        registrar(new Polo("PR004", "Polo Temporada 2024", "Jersey Algodon Pima",
                0.70, 0.80, 0.90, 1.00, 18.0, 5.00, 14.0, 28.00, "Descontinuado"));
    }

    public Prenda buscarPorCodigo(String codigo) {
        for (int i = 0; i < totalPrendas; i++) {
            if (prendas[i].getCodigo().equalsIgnoreCase(codigo)) {
                return prendas[i];
            }
        }
        return null;
    }

    public boolean registrar(Prenda prenda) {
        if (totalPrendas == prendas.length) {
            return false;
        }
        if (buscarPorCodigo(prenda.getCodigo()) != null) {
            return false;
        }
        prendas[totalPrendas] = prenda;
        totalPrendas++;
        return true;
    }

    public boolean actualizar(Prenda prenda) {
        for (int i = 0; i < totalPrendas; i++) {
            if (prendas[i].getCodigo().equalsIgnoreCase(prenda.getCodigo())) {
                prendas[i] = prenda;
                return true;
            }
        }
        return false;
    }

    public boolean eliminar(String codigo) {
        for (int i = 0; i < totalPrendas; i++) {
            if (prendas[i].getCodigo().equalsIgnoreCase(codigo)) {
                for (int j = i; j < totalPrendas - 1; j++) {
                    prendas[j] = prendas[j + 1];
                }
                prendas[totalPrendas - 1] = null;
                totalPrendas--;
                return true;
            }
        }
        return false;
    }

    public Prenda[] obtenerPrendas() {
        return prendas;
    }

    public int obtenerTotalPrendas() {
        return totalPrendas;
    }
}

