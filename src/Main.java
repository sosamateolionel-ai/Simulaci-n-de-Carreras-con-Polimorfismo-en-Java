import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<VehiculoCarrera> grilla = new ArrayList<>();
        grilla.add(new MonoplazaF1("Apex RB-21", 80.0));
        grilla.add(new AutoRally("Lancer Evo X Gr.A", 95.0));
        grilla.add(new Motocicleta("Ducati Panigale V4R", 70.0));

        SimuladorPista simulador = new SimuladorPista();
        simulador.ejecutarPruebaAceleracion(grilla, 5);
        simulador.ejecutarPruebaAceleracion(grilla, 8);
        simulador.mostrarReporteGeneral(Collections.unmodifiableList(grilla));
    }
}