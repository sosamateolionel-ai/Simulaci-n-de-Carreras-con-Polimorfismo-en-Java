# Simulación de Carreras con Polimorfismo en Java

## Descripción

Este proyecto implementa un simulador de carreras que permite representar y comparar el rendimiento de diferentes vehículos: monoplazas de Fórmula 1, autos de rally y motocicletas.

Mediante programación orientada a objetos, cada vehículo posee características propias de aceleración, consumo de combustible y velocidad máxima. El simulador ejecuta pruebas de aceleración y muestra el desempeño de cada participante.

## Funcionamiento del programa

El programa realiza las siguientes operaciones:

1. Crea una grilla con tres vehículos:
   - Monoplaza F1: Apex RB-21.
   - Auto de rally: Lancer Evo X Gr.A.
   - Motocicleta: Ducati Panigale V4R.
2. Ejecuta una primera prueba de aceleración de 5 segundos.
3. Ejecuta una segunda prueba de aceleración de 8 segundos.
4. Actualiza la velocidad y el combustible de cada vehículo.
5. Muestra los resultados individuales después de cada prueba.
6. Genera un reporte general con el estado final de todos los participantes.

## Clases principales

### `VehiculoCarrera`

Clase abstracta que establece la estructura común de los vehículos de competición.

Contiene:
- Nombre del vehículo.
- Velocidad actual.
- Porcentaje de combustible.
- Velocidad máxima.
- Métodos para consultar sus características.
- Métodos auxiliares para validar los segundos y aplicar el consumo de combustible.

Define los métodos abstractos `acelerar()` y `obtenerDesempeno()`.

### `MonoplazaF1`

Representa un vehículo de Fórmula 1.

Características:
- Velocidad máxima: 355 km/h.
- Aceleración: 18,5 km/h por segundo.
- Consumo: 1,4% de combustible por segundo.
- Cuando tiene menos del 15% de combustible, su aceleración se reduce al 85%.

### `AutoRally`

Representa un automóvil de rally.

Características:
- Velocidad máxima: 215 km/h.
- Aceleración base: 13 km/h por segundo.
- Factor de tracción: 1,05.
- Consumo: 1% de combustible por segundo.

### `Motocicleta`

Representa una motocicleta de competición.

Características:
- Velocidad máxima: 310 km/h.
- Aceleración base: 16,5 km/h por segundo.
- Consumo: 0,9% de combustible por segundo.
- Por debajo de los 100 km/h, utiliza un factor de aceleración de 1,15.
- A partir de los 100 km/h, utiliza un factor de 0,95.

### `SimuladorPista`

Administra las pruebas de aceleración y los reportes.

Sus responsabilidades incluyen:
- Ejecutar pruebas durante una cantidad determinada de segundos.
- Aplicar la aceleración correspondiente a cada vehículo.
- Mostrar el desempeño individual.
- Generar un reporte general.
- Verificar que la lista de vehículos no sea nula.

### `SimulacionCarreras`

Contiene el método `main`, que crea los vehículos, ejecuta las pruebas y presenta los resultados.

## Resultados esperados

El programa ejecuta dos pruebas consecutivas. Los resultados calculados son:

| Vehículo | Velocidad inicial | Después de 5 s | Después de 8 s adicionales |
|---|---:|---:|---:|
| Apex RB-21 (F1) | 0 km/h | 92,5 km/h | 240,5 km/h |
| Lancer Evo X Gr.A (Rally) | 0 km/h | 68,3 km/h | 177,5 km/h |
| Ducati Panigale V4R (Moto) | 0 km/h | 94,9 km/h | 246,7 km/h |

**Combustible final:**

| Vehículo | Inicial | Después de 5 s | Después de 8 s adicionales |
|---|---:|---:|---:|
| F1 | 80% | 73% | 61,8% |
| Rally | 95% | 90% | 82% |
| Motocicleta | 70% | 65,5% | 58,3% |

La motocicleta alcanza la mayor velocidad final, seguida por el monoplaza de Fórmula 1 y el auto de rally.

## Conceptos de programación aplicados

- **Abstracción:** utilización de `VehiculoCarrera` como clase abstracta.
- **Herencia:** las clases de vehículos especializados heredan de `VehiculoCarrera`.
- **Polimorfismo:** cada vehículo implementa su propio comportamiento de aceleración.
- **Encapsulamiento:** atributos privados y métodos públicos para consultar información.
- **Sobrescritura:** implementación de métodos abstractos mediante `@Override`.
- **Colecciones:** utilización de `ArrayList` y `List` para administrar los participantes.
- **Constantes:** utilización de `static final` para definir tasas de aceleración y consumo.
- **Validaciones:** control del nombre, velocidad máxima y valores de combustible.
- **Colecciones no modificables:** utilización de `Collections.unmodifiableList()` para proteger la lista durante la generación del reporte.

## Tecnologías utilizadas

- Lenguaje: Java.
- Entorno de desarrollo: IntelliJ IDEA.
- Bibliotecas: `java.util.ArrayList`, `java.util.Collections` y `java.util.List`.

## Ejecución del proyecto

<img width="909" height="385" alt="image" src="https://github.com/user-attachments/assets/692b1059-441d-4e16-b6a5-197858b44e38" />

## Estructura del proyecto

```text
SimulacionCarreras/
└── src/
    └── SimulacionCarreras.java
```

El archivo contiene la clase abstracta, las clases de vehículos, el simulador de pista y la clase principal.

## Objetivo del ejercicio

Aplicar los principios de abstracción, herencia y polimorfismo en Java mediante la simulación de diferentes vehículos de competición, comprendiendo cómo cada clase puede implementar comportamientos específicos y administrar sus propios atributos durante una prueba.
