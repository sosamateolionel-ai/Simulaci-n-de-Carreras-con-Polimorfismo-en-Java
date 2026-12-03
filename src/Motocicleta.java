public class Motocicleta extends VehiculoCarrera {
    private static final double TASA_ACELERACION_KMH_S = 16.5;
    private static final double CONSUMO_POR_SEGUNDO = 0.9;

    public Motocicleta(String nombre, double combustibleInicial) {
        super(nombre, combustibleInicial, 310.0);
    }

    @Override
    public void acelerar(int segundos) {
        int seg = validarSegundos(segundos);
        if (seg == 0 || combustible <= 0.0) {
            return;
        }
        // Mayor empuje a bajas velocidades por baja masa
        double bonoSalida = velocidadActual < 100.0 ? 1.15 : 0.95;
        double incremento = seg * TASA_ACELERACION_KMH_S * bonoSalida;
        velocidadActual = Math.min(velocidadMaxima, velocidadActual + incremento);
        aplicarConsumo(seg * CONSUMO_POR_SEGUNDO);
    }

    @Override
    public String obtenerDesempeno() {
        return String.format("[MOTO] %s | Vel: %.1f / %.1f km/h | Combustible: %.1f%% | Relación peso/potencia alta",
                getNombre(), velocidadActual, velocidadMaxima, combustible);
    }
}