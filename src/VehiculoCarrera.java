public abstract class VehiculoCarrera {
    private final String nombre;
    protected double velocidadActual;
    protected double combustible; // Porcentaje de 0.0 a 100.0
    protected final double velocidadMaxima;

    protected VehiculoCarrera(String nombre, double combustibleInicial, double velocidadMaxima) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del vehículo no puede estar vacío.");
        }
        if (velocidadMaxima <= 0) {
            throw new IllegalArgumentException("La velocidad máxima debe ser mayor a 0.");
        }
        this.nombre = nombre;
        this.combustible = Math.max(0.0, Math.min(100.0, combustibleInicial));
        this.velocidadMaxima = velocidadMaxima;
        this.velocidadActual = 0.0;
    }

    public String getNombre() {
        return nombre;
    }

    public double getVelocidadActual() {
        return velocidadActual;
    }

    public double getCombustible() {
        return combustible;
    }

    public double getVelocidadMaxima() {
        return velocidadMaxima;
    }

    protected int validarSegundos(int segundos) {
        return Math.max(0, segundos);
    }

    protected void aplicarConsumo(double unidadesConsumidas) {
        combustible = Math.max(0.0, combustible - Math.max(0.0, unidadesConsumidas));
        if (combustible == 0.0) {
            velocidadActual = Math.min(velocidadActual, 25.0);
        }
    }

    public abstract void acelerar(int segundos);

    public abstract String obtenerDesempeno();
}