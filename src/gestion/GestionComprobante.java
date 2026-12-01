package gestion;

import clases.Comprobante;
import clases.Pedido;
import utilitario.Fecha;


public class GestionComprobante {

    private Comprobante[] comprobantes;
    private int totalComprobantes;

    public GestionComprobante() {
        comprobantes = new Comprobante[100];
        totalComprobantes = 0;
    }

    public Comprobante buscarPorPedido(String numeroPedido) {
        for (int i = 0; i < totalComprobantes; i++) {
            if (comprobantes[i].getPedido().getNumeroPedido().equalsIgnoreCase(numeroPedido)) {
                return comprobantes[i];
            }
        }
        return null;
    }

    public Comprobante emitirComprobante(String tipo, Pedido pedido, Fecha fechaEmision,
            String docFiscal, String razonSocial) {
        if (totalComprobantes == comprobantes.length) {
            return null;
        }
        Comprobante comp = new Comprobante(tipo, pedido, fechaEmision, docFiscal, razonSocial);
        comprobantes[totalComprobantes] = comp;
        totalComprobantes++;
        return comp;
    }

    public Comprobante[] obtenerComprobantes() {
        return comprobantes;
    }

    public int obtenerTotalComprobantes() {
        return totalComprobantes;
    }
}
