// Sistema de Gestión para Lavandería "Limpio y Fresco"
public class ServicioLavanderia {
    // Atributos (5 mínimo)
    private String codigoServicio;
    private String tipoServicio; // Lavado, Planchado, Tintorería, Limpieza en seco
    private String nombreCliente;
    private double pesoKg;
    private boolean servicioExpress;

    // Constructor
    public ServicioLavanderia(String codigo, String tipo, String cliente, double peso) {
        this.codigoServicio = codigo;
        this.tipoServicio = tipo;
        this.nombreCliente = cliente;
        this.pesoKg = peso;
        this.servicioExpress = false;
    }

    // Método void (imprime información)
    public void mostrarInformacion() {
        System.out.println("=== SERVICIO DE LAVANDERÍA ===");
        System.out.println("Código: " + codigoServicio);
        System.out.println("Tipo de Servicio: " + tipoServicio);
        System.out.println("Cliente: " + nombreCliente);
        System.out.println("Peso: " + pesoKg + " kg");
        System.out.println("Express: " + (servicioExpress ? "SÍ" : "NO"));
    }

    // Método que retorna valor calculado
    public double calcularCostoTotal() {
        double costoPorKg = 0;

        // Tarifas según tipo de servicio
        switch(tipoServicio.toLowerCase()) {
            case "lavado":
                costoPorKg = 3000; // $3,000 por kg
                break;
            case "planchado":
                costoPorKg = 2500; // $2,500 por kg
                break;
            case "tintorería":
                costoPorKg = 5000; // $5,000 por kg
                break;
            case "limpieza en seco":
                costoPorKg = 6000; // $6,000 por kg
                break;
            default:
                costoPorKg = 3000;
        }

        double costoBase = pesoKg * costoPorKg;

        // Recargo del 50% si es servicio express
        if (servicioExpress) {
            costoBase = costoBase * 1.5;
        }

        return costoBase;
    }

    // Getter
    public String getCodigoServicio() {
        return codigoServicio;
    }

    // Setter
    public void setServicioExpress(boolean express) {
        this.servicioExpress = express;
    }

    // Getter adicional
    public String getTipoServicio() {
        return tipoServicio;
    }

    // Setter adicional
    public void setPesoKg(double peso) {
        if (peso > 0) {
            this.pesoKg = peso;
        }
    }
}