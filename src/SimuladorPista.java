import java.util.List;

public class SimuladorPista {
    public void ejecutarPruebaAceleracion(List<VehiculoCarrera> vehiculos, int segundos) {
        if (vehiculos == null) {
            throw new IllegalArgumentException("La lista de vehículos no puede ser nula.");
        }
        System.out.printf("%n--- Ejecutando prueba de aceleración (%d s) ---%n", Math.max(0, segundos));
        for (VehiculoCarrera vehiculo : vehiculos) {
            vehiculo.acelerar(segundos);
            System.out.println(" " + vehiculo.obtenerDesempeno());
        }
    }

    public void mostrarReporteGeneral(List<VehiculoCarrera> vehiculos) {
        if (vehiculos == null) {
            throw new IllegalArgumentException("La lista de vehículos no puede ser nula.");
        }
        System.out.println("\n=== Reporte General en Pista ===");
        for (VehiculoCarrera vehiculo : vehiculos) {
            System.out.println(" - " + vehiculo.obtenerDesempeno());
        }
    }
}