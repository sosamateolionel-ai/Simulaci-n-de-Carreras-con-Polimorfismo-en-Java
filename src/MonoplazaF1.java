public class MonoplazaF1 extends VehiculoCarrera {
    private static final double TASA_ACELERACION_KMH_S = 18.5;
    private static final double CONSUMO_POR_SEGUNDO = 1.4;

    public MonoplazaF1(String nombre, double combustibleInicial) {
        super(nombre, combustibleInicial, 355.0);
    }

    @Override
    public void acelerar(int segundos) {
        int seg = validarSegundos(segundos);
        if (seg == 0 || combustible <= 0.0) {
            return;
        }
        double factorCarga = combustible < 15.0 ? 0.85 : 1.0;
        double incremento = seg * TASA_ACELERACION_KMH_S * factorCarga;
        velocidadActual = Math.min(velocidadMaxima, velocidadActual + incremento);
        aplicarConsumo(seg * CONSUMO_POR_SEGUNDO);
    }

    @Override
    public String obtenerDesempeno() {
        return String.format("[F1] %s | Vel: %.1f / %.1f km/h | Combustible: %.1f%% | Carga aerodinámica alta",
                getNombre(), velocidadActual, velocidadMaxima, combustible);
    }
}