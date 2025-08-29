public class ApiMain {
    public static void main(String[] args) {
        Fabrica fabrica = new Fabrica();
        VistaConsola vista = new VistaConsola();
        Controller controller = new Controller(fabrica, vista);
        controller.run();
    }
}
