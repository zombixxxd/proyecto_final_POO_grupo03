package clases;


public class ClienteMayorista extends Cliente {

    public ClienteMayorista(String documento, String nombreRazonSocial, String telefono,
            String correo, String direccion) {
        super(documento, nombreRazonSocial, telefono, correo, direccion, "Mayorista");
    }

    @Override
    public double calcularDescuento(int cantidadPrendas, double subtotal, boolean esUniformeConLogo) {
        if (cantidadPrendas >= 200) {
            return subtotal * 0.10;
        }
        return 0.0;
    }
}
