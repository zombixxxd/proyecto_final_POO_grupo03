package clases;


public abstract class Cliente implements IDescontable {

    protected String documento; // DNI o RUC
    protected String nombreRazonSocial;
    protected String telefono;
    protected String correo;
    protected String direccion;
    protected String tipoCliente; // Minorista, Mayorista, Institucional

    public Cliente(String documento, String nombreRazonSocial, String telefono,
            String correo, String direccion, String tipoCliente) {
        this.documento = documento;
        this.nombreRazonSocial = nombreRazonSocial;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.tipoCliente = tipoCliente;
    }

    @Override
    public abstract double calcularDescuento(int cantidadPrendas, double subtotal, boolean esUniformeConLogo);

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getNombreRazonSocial() {
        return nombreRazonSocial;
    }

    public void setNombreRazonSocial(String nombreRazonSocial) {
        this.nombreRazonSocial = nombreRazonSocial;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(String tipoCliente) {
        this.tipoCliente = tipoCliente;
    }

    @Override
    public String toString() {
        return documento + " - " + nombreRazonSocial + " (" + tipoCliente + ")";
    }
}
