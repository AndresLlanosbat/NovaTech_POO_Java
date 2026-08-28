# NovaTech - Ejemplo de POO en Java

Proyecto educativo para estudiantes de grado 11° del técnico en Programación.

## ¿Qué se aprende?

- Clase
- Objeto
- Atributos
- Constructor
- Métodos
- Encapsulamiento básico
- Comportamiento de un objeto

## Estructura

```text
NovaTech_POO_Java/
│
├── src/
│   ├── Main.java
│   └── Producto.java
│
└── README.md
```

## Requisito

Tener instalado Java JDK.

## Ejecutar en Visual Studio Code

1. Abrir la carpeta `NovaTech_POO_Java`.
2. Abrir `src/Main.java`.
3. Ejecutar el botón **Run** o **Ejecutar**.
4. También se puede ejecutar desde la terminal:

```bash
cd src
javac Main.java Producto.java
java Main
```

## Concepto clave

`Producto` es la clase.

`laptop` es un objeto creado a partir de la clase:

```java
Producto laptop = new Producto(
    "Laptop Lenovo",
    2500000,
    "Computadores",
    10
);
```

Los atributos describen al producto y los métodos representan acciones que el objeto puede realizar.

## Reto para el estudiante

Crear un segundo objeto:

```java
Producto teclado = new Producto(
    "Teclado Gamer",
    180000,
    "Periféricos",
    25
);
```

Luego mostrar su información y realizar una venta.
