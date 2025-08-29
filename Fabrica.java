import java.util.ArrayList;
import java.util.List;


public class Fabrica {
    private List<Empleado> listaEmpleados;

    public Fabrica() {
        listaEmpleados = new ArrayList<>();
    }

    public void agregarEmpleado(Empleado e) {
        listaEmpleados.add(e);
    }

    public void editarEmpleado(int index, Empleado e) {
        if (index >= 0 && index < listaEmpleados.size()) {
            listaEmpleados.set(index, e);
        }
    }

    public void eliminarEmpleado(int index) {
        if (index >= 0 && index < listaEmpleados.size()) {
            listaEmpleados.remove(index);
        }
    }

    public List<Empleado> listarEmpleados() {
        return listaEmpleados;
    }
}
