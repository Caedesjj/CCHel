

public class Empleado {
    private String nombre;
    private String telefono;
    private int edad;
    private String areaTrabajo;

    public Empleado(String nombre, String telefono, int edad, String areaTrabajo) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.edad = edad;
        this.areaTrabajo = areaTrabajo;
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getAreaTrabajo() { return areaTrabajo; }
    public void setAreaTrabajo(String areaTrabajo) { this.areaTrabajo = areaTrabajo; }

    @Override
    public String toString() {
        return "Empleado [Nombre=" + nombre + ", Teléfono=" + telefono +
               ", Edad=" + edad + ", Área=" + areaTrabajo + "]";
    }
}
