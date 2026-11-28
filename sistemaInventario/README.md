# Sistema de Gestión de Inventarios (POO y Polimorfismo en Java)

Proyecto desarrollado en Java para gestionar diferentes tipos de productos aplicando **programación orientada a objetos**, **clases abstractas**, **interfaces**, **herencia** y **polimorfismo**.

---

## Conceptos aplicados

* **Clase abstracta (`Producto`):** define los atributos comunes (`codigo`, `nombre`, `precioBase`, `stock`), validaciones básicas y los métodos abstractos `calcularPrecioFinal()` y `obtenerDetalle()`.
* **Interfaz (`Descontable`):** establece el contrato `aplicarDescuento(double porcentaje)` para los productos elegibles a promociones.
* **Herencia y especialización:**
  * `Electronico`: agrega meses de garantía y calcula su precio final aplicando un cargo del 16%.
  * `Alimento`: agrega días para caducar y aplica una liquidación automática del 30% cuando faltan 3 días o menos.
  * `Ropa`: agrega talla y material de fabricación.
* **Polimorfismo:** en `Main`, todos los objetos se almacenan y recorren dentro de una colección `List<Producto>`, ejecutando cada uno su propia implementación de los métodos comunes en tiempo de ejecución.

---

## Diagrama de clases

```mermaid
classDiagram
    class Descontable {
        <<interface>>
        +aplicarDescuento(porcentaje: double) void
    }

    class Producto {
        <<abstract>>
        #codigo: String
        #nombre: String
        #precioBase: double
        #stock: int
        +Producto(codigo, nombre, precioBase, stock)
        +getCodigo() String
        +getNombre() String
        +getStock() int
        +calcularPrecioFinal()* double
        +obtenerDetalle()* String
        +mostrarResumen() void
    }

    class Electronico {
        -mesesGarantia: int
        +calcularPrecioFinal() double
        +obtenerDetalle() String
        +aplicarDescuento(porcentaje: double) void
    }

    class Alimento {
        -diasParaCaducar: int
        +calcularPrecioFinal() double
        +obtenerDetalle() String
        +aplicarDescuento(porcentaje: double) void
    }

    class Ropa {
        -talla: String
        -material: String
        +calcularPrecioFinal() double
        +obtenerDetalle() String
        +aplicarDescuento(porcentaje: double) void
    }

    Producto <|-- Electronico
    Producto <|-- Alimento
    Producto <|-- Ropa
    Descontable <|.. Electronico
    Descontable <|.. Alimento
    Descontable <|.. Ropa

Estructura
sistemaInventario/
├── .gitignore
├── README.md
└── src/
    ├── Descontable.java
    ├── Producto.java
    ├── Electronico.java
    ├── Alimento.java
    ├── Ropa.java
    └── Main.java
