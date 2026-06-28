# SimuladorCineJava

Aplicacion simple en Java que simula la compra de boletos para una pelicula en el cine.

## Conceptos usados

- Clases y objetos.
- Atributos privados.
- Constructores.
- Metodos para calcular subtotal, descuento y total.
- Instanciacion de objetos en `Main`.
- Comentarios basicos en el codigo.

## Estructura

```text
SimuladorCineJava/
└── src/
    ├── Main.java
    ├── Pelicula.java
    ├── Boleto.java
    └── SalaCine.java
```

## Como ejecutar

Desde la carpeta del proyecto:

```bash
javac src/*.java
java -cp src Main
```

## Que hace el programa

El programa crea una pelicula, crea una sala de cine, genera una compra de boletos, revisa si hay asientos suficientes, aplica descuento de estudiante y muestra el total a pagar.

