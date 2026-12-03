public class AutoRally extends VehiculoCarrera {
    private static final double TASA_ACELERACION_KMH_S = 13.0;
    private static final double CONSUMO_POR_SEGUNDO = 1.0;

    public AutoRally(String nombre, double combustibleInicial) {
        super(nombre, combustibleInicial, 215.0);
    }

    @Override
    public void acelerar(int segundos) {
        int seg = validarSegundos(segundos);
        if (seg == 0 || combustible <= 0.0) {
            return;
        }
        // Tracción integral compensa pérdidas en tramos irregulares
        double factorTraccion = 1.05;
        double incremento = seg * TASA_ACELERACION_KMH_S * factorTraccion;
        velocidadActual = Math.min(velocidadMaxima, velocidadActual + incremento);
        aplicarConsumo(seg * CONSUMO_POR_SEGUNDO);
    }

    @Override
    public String obtenerDesempeno() {
        return String.format("[RALLY] %s | Vel: %.1f / %.1f km/h | Combustible: %.1f%% | Tracción AWD",
                getNombre(), velocidadActual, velocidadMaxima, combustible);
    }
}