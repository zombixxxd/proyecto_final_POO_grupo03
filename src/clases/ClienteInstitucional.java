package clases;


public class ClienteInstitucional extends Cliente {

    public ClienteInstitucional(String documento, String nombreRazonSocial, String telefono,
            String correo, String direccion) {
        super(documento, nombreRazonSocial, telefono, correo, direccion, "Institucional");
    }

    @Override
    public double calcularDescuento(int cantidadPrendas, double subtotal, boolean esUniformeConLogo) {
        if (esUniformeConLogo) {
            return subtotal * 0.15;
        }
        return subtotal * 0.05;
    }
}
