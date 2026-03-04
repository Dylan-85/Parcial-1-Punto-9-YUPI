public class Vendedor {
    private String nombre;
    private double ventasTotales;
    private String telefono;

    public Vendedor(String nombre, double ventasTotales, String telefono) {
        this.nombre = nombre;
        this.ventasTotales = ventasTotales;
        this.telefono = telefono;
    }
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getVentasTotales() {
        return ventasTotales;
    }

    public void setVentasTotales(double ventasTotales) {
        this.ventasTotales = ventasTotales;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
