// ObjetoSecundario.java
// Clase secundaria para un Sistema de Lavandería

public class EmpleadoLavanderia {

    // Atributos (mínimo 4)
    private String codigoEmpleado;
    private String nombre;
    private String turno;
    private int ordenesProcesadas;

    // Constructor
    public EmpleadoLavanderia(String codigoEmpleado, String nombre, String turno) {
        this.codigoEmpleado = codigoEmpleado;
        this.nombre = nombre;
        this.turno = turno;
        this.ordenesProcesadas = 0;
    }

    // Métodos (mínimo 3)

    // Mostrar información del empleado
    public void mostrarDatos() {
        System.out.println("Empleado: " + nombre);
        System.out.println("Código: " + codigoEmpleado);
        System.out.println("Turno: " + turno);
        System.out.println("Órdenes procesadas: " + ordenesProcesadas);
    }

    // Registrar que el empleado procesó una orden
    public void procesarOrden() {
        ordenesProcesadas++;
    }

    // Verificar si el empleado está activo (trabaja al menos 1 orden)
    public boolean esEmpleadoActivo() {
        return ordenesProcesadas > 0;
    }

    // Getter opcional
    public String getNombre() {
        return nombre;
    }
}
