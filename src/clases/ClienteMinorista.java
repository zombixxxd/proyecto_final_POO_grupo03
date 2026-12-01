package clases;


public class ClienteMinorista extends Cliente {

    public ClienteMinorista(String documento, String nombreRazonSocial, String telefono,
            String correo, String direccion) {
        super(documento, nombreRazonSocial, telefono, correo, direccion, "Minorista");
    }

    @Override
    public double calcularDescuento(int cantidadPrendas, double subtotal, boolean esUniformeConLogo) {
        return 0.0;
    }
}
