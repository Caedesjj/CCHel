import java.util.Scanner;

public class VistaConsola {
    private Scanner sc;

    public VistaConsola() {
        sc = new Scanner(System.in);
    }

    public void mostrarInformacion(String m) {
        System.out.println(m);
    }

    public String leerDato(String m) {
        System.out.print(m + ": ");
        return sc.nextLine();
    }

    public int leerEntero(String m) {
        while (true) {
            System.out.print(m + ": ");
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Por favor ingrese un número válido.");
            }
        }
    }

    public int mostrarMenu() {
        System.out.println("\n--- Menú Empleados ---");
        System.out.println("1. Agregar empleado");
        System.out.println("2. Editar empleado");
        System.out.println("3. Eliminar empleado");
        System.out.println("4. Listar empleados");
        System.out.println("5. Salir");
        return leerEntero("Elige una opción");
    }

    public void pausa() {
        System.out.println("\nPresiona Enter para continuar...");
        sc.nextLine();
    }
}
