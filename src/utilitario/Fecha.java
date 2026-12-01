package utilitario;

/**
 * Clase Fecha implementada segun las sesiones de clase (Semana 06 y 08).
 * Permite validar fechas, comparar rangos y calcular dias entre dos fechas.
 */
public class Fecha {

    // Atributos
    private int dia;
    private int mes;
    private int anio;

    // Constructores
    public Fecha() {
        this.dia = 27;
        this.mes = 11;
        this.anio = 2026;
    }

    public Fecha(int dia, int mes, int anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    // Getters y Setters
    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    // Convierte texto dd/MM/yyyy en un objeto Fecha
    public static Fecha parsear(String texto) {
        if (texto == null) {
            return null;
        }
        String[] partes = texto.trim().split("/");
        if (partes.length != 3) {
            return null;
        }
        try {
            int d = Integer.parseInt(partes[0]);
            int m = Integer.parseInt(partes[1]);
            int a = Integer.parseInt(partes[2]);
            if (esFechaValida(d, m, a)) {
                return new Fecha(d, m, a);
            }
        } catch (NumberFormatException e) {
            return null;
        }
        return null;
    }

    public static boolean esFechaValida(int d, int m, int a) {
        if (a < 2000 || a > 2100 || m < 1 || m > 12 || d < 1) {
            return false;
        }
        int maxDias = diasEnMes(m, a);
        return d <= maxDias;
    }

    public static int diasEnMes(int m, int a) {
        if (m == 2) {
            boolean bisiesto = (a % 4 == 0 && a % 100 != 0) || (a % 400 == 0);
            return bisiesto ? 29 : 28;
        }
        if (m == 4 || m == 6 || m == 9 || m == 11) {
            return 30;
        }
        return 31;
    }

    // Convierte la fecha a un numero entero aproximado de dias para comparar facilmente
    public int aDiasTotales() {
        int total = anio * 365 + (anio / 4);
        for (int m = 1; m < mes; m++) {
            total += diasEnMes(m, anio);
        }
        total += dia;
        return total;
    }

    public int diasHasta(Fecha otra) {
        return otra.aDiasTotales() - this.aDiasTotales();
    }

    // Aproximacion simple de dias habiles (6 dias laborables por semana en taller textil)
    public int diasHabilesHasta(Fecha otra) {
        int dias = diasHasta(otra);
        if (dias <= 0) {
            return 0;
        }
        int domingos = dias / 7;
        return dias - domingos;
    }

    public boolean estaEnRango(Fecha inicio, Fecha fin) {
        int actual = this.aDiasTotales();
        return actual >= inicio.aDiasTotales() && actual <= fin.aDiasTotales();
    }

    @Override
    public String toString() {
        String dd = (dia < 10 ? "0" : "") + dia;
        String mm = (mes < 10 ? "0" : "") + mes;
        return dd + "/" + mm + "/" + anio;
    }
}
