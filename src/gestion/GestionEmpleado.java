ya i
package gestion;

import clases.Empleado;

public class GestionEmpleado {

    private Empleado[] empleados;
    private int totalEmpleados;

    public GestionEmpleado() {
        empleados = new Empleado[50];
        totalEmpleados = 0;

        // Datos iniciales para pruebas y sustentacion
        registrar(new Empleado("71234567", "Carlos", "Mendoza Quispe", "admin", "123456", "Administrador"));
        registrar(new Empleado("72345678", "Lucia", "Paredes Rojas", "ventas1", "123456", "Ejecutivo de Ventas"));
        registrar(new Empleado("73456789", "Jorge", "Salazar Huaman", "prod1", "123456", "Jefe de Produccion"));
        registrar(new Empleado("74567890", "Valeria", "Torres Chavez", "ventas2", "123456", "Ejecutivo de Ventas"));
    }

    public Empleado buscarPorDni(String dni) {
        for (int i = 0; i < totalEmpleados; i++) {
            if (empleados[i].getDni().equalsIgnoreCase(dni)) {
                return empleados[i];
            }
        }
        return null;
    }

    public Empleado buscarPorUsuario(String usuario) {
        for (int i = 0; i < totalEmpleados; i++) {
            if (empleados[i].getUsuario().equalsIgnoreCase(usuario)) {
                return empleados[i];
            }
        }
        return null;
    }

    public Empleado validarLogin(String usuario, String clave) {
        for (int i = 0; i < totalEmpleados; i++) {
            if (empleados[i].getUsuario().equals(usuario) && empleados[i].getClave().equals(clave)) {
                return empleados[i];
            }
        }
        return null;
    }

    public String registrarConMensaje(Empleado emp) {
        if (totalEmpleados == empleados.length) {
            return "El arreglo de empleados esta lleno.";
        }
        if (buscarPorDni(emp.getDni()) != null) {
            return "Ya existe un empleado registrado con el DNI " + emp.getDni();
        }
        if (buscarPorUsuario(emp.getUsuario()) != null) {
            return "Ya existe un empleado registrado con el usuario " + emp.getUsuario();
        }
        empleados[totalEmpleados] = emp;
        totalEmpleados++;
        return "OK";
    }

    public boolean registrar(Empleado emp) {
        return registrarConMensaje(emp).equals("OK");
    }

    public String actualizarConMensaje(Empleado emp) {
        for (int i = 0; i < totalEmpleados; i++) {
            if (empleados[i].getDni().equalsIgnoreCase(emp.getDni())) {
                Empleado otro = buscarPorUsuario(emp.getUsuario());
                if (otro != null && !otro.getDni().equalsIgnoreCase(emp.getDni())) {
                    return "El usuario " + emp.getUsuario() + " ya pertenece a otro empleado.";
                }
                empleados[i].setNombres(emp.getNombres());
                empleados[i].setApellidos(emp.getApellidos());
                empleados[i].setUsuario(emp.getUsuario());
                empleados[i].setClave(emp.getClave());
                empleados[i].setRol(emp.getRol());
                return "OK";
            }
        }
        return "No se encontro el empleado con DNI " + emp.getDni();
    }

    public boolean eliminar(String dni) {
        for (int i = 0; i < totalEmpleados; i++) {
            if (empleados[i].getDni().equalsIgnoreCase(dni)) {
                for (int j = i; j < totalEmpleados - 1; j++) {
                    empleados[j] = empleados[j + 1];
                }
                empleados[totalEmpleados - 1] = null;
                totalEmpleados--;
                return true;
            }
        }
        return false;
    }

    public Empleado[] obtenerEmpleados() {
        return empleados;
    }

    public int obtenerTotalEmpleados() {
        return totalEmpleados;
    }
}