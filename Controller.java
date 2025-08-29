public class Controller {
    private Fabrica fabrica;
    private VistaConsola vista;

    public Controller(Fabrica fabrica, VistaConsola vista) {
        this.fabrica = fabrica;
        this.vista = vista;
    }

    public void run() {
        boolean salir = false;
        while (!salir) {
            int opcion = vista.mostrarMenu();
            switch (opcion) {
                case 1:
                    agregarEmpleado();
                    vista.pausa();
                    break;
                case 2:
                    editarEmpleado();
                    vista.pausa();
                    break;
                case 3:
                    eliminarEmpleado();
                    vista.pausa();
                    break;
                case 4:
                    listarEmpleados();
                    vista.pausa();
                    break;
                case 5:
                    vista.mostrarInformacion("Saliendo del sistema...");
                    salir = true;
                    break;
                default:
                    vista.mostrarInformacion("Opción no válida.");
                    vista.pausa();
                    break;
            }
        }
    }

    private void agregarEmpleado() {
        String nombre = vista.leerDato("Ingrese nombre");
        String telefono = vista.leerDato("Ingrese teléfono");
        int edad = vista.leerEntero("Ingrese edad");
        String area = vista.leerDato("Ingrese área de trabajo");

        Empleado empleado = new Empleado(nombre, telefono, edad, area);
        fabrica.agregarEmpleado(empleado);
        vista.mostrarInformacion("Empleado agregado con éxito.");
    }

    private void editarEmpleado() {
        if (fabrica.listarEmpleados().isEmpty()) {
            vista.mostrarInformacion("No hay empleados para editar.");
            return;
        }
        listarEmpleados();
        int index = vista.leerEntero("Ingrese el número de empleado a editar") - 1;

        if (index < 0 || index >= fabrica.listarEmpleados().size()) {
            vista.mostrarInformacion("Número de empleado inválido.");
            return;
        }

        String nombre = vista.leerDato("Ingrese nuevo nombre");
        String telefono = vista.leerDato("Ingrese nuevo teléfono");
        int edad = vista.leerEntero("Ingrese nueva edad");
        String area = vista.leerDato("Ingrese nueva área de trabajo");

        Empleado empleado = new Empleado(nombre, telefono, edad, area);
        fabrica.editarEmpleado(index, empleado);
        vista.mostrarInformacion("Empleado editado con éxito.");
    }

    private void eliminarEmpleado() {
        if (fabrica.listarEmpleados().isEmpty()) {
            vista.mostrarInformacion("No hay empleados para eliminar.");
            return;
        }
        listarEmpleados();
        int index = vista.leerEntero("Ingrese el número de empleado a eliminar") - 1;

        if (index < 0 || index >= fabrica.listarEmpleados().size()) {
            vista.mostrarInformacion("Número de empleado inválido.");
            return;
        }

        fabrica.eliminarEmpleado(index);
        vista.mostrarInformacion("Empleado eliminado con éxito.");
    }

    private void listarEmpleados() {
        if (fabrica.listarEmpleados().isEmpty()) {
            vista.mostrarInformacion("No hay empleados registrados.");
            return;
        }
        int i = 1;
        for (Empleado empleado : fabrica.listarEmpleados()) {
            vista.mostrarInformacion(i + ". " + empleado.toString());
            i++;
        }
    }
}
