# Calculadora básica con JavaFX

Calculadora de escritorio desarrollada en **Java 21** y **JavaFX**, con interfaz oscura y soporte de teclado. La lógica está separada de la interfaz y usa `BigDecimal`, por lo que evita los errores de precisión típicos de `double` (por ejemplo, `0.1 + 0.2` da exactamente `0.3`).

## Capturas de pantalla

| Inicio | Operación en curso | Resultado |
|:---:|:---:|:---:|
| ![Inicio](docs/capturas/01-inicio.png) | ![Operación en curso](docs/capturas/02-operacion-en-curso.png) | ![Resultado](docs/capturas/03-resultado.png) |

| Precisión decimal | División entre cero |
|:---:|:---:|
| ![Precisión decimal](docs/capturas/04-precision-decimal.png) | ![División entre cero](docs/capturas/05-division-entre-cero.png) |

## Características

- Operaciones: suma, resta, multiplicación y división.
- Operaciones encadenadas (`2 + 3 × 4 =` se evalúa de izquierda a derecha, como una calculadora de bolsillo).
- Números decimales, cambio de signo (`±`) y porcentaje (`%`).
- Borrar último dígito (`⌫`) y limpiar todo (`C`).
- Manejo de errores: división entre cero.
- Línea secundaria que muestra la operación en curso.
- Tamaño de fuente adaptable para números largos.
- Control por teclado.

## Controles de teclado

| Tecla | Acción |
|---|---|
| `0-9`, `.` o `,` | Dígitos y punto decimal |
| `+` `-` `*` `/` | Operadores |
| `Enter` o `=` | Calcular |
| `Backspace` | Borrar último dígito |
| `Esc` o `Supr` | Limpiar |
| `%` | Porcentaje |

## Requisitos

- JDK 21 o superior
- Maven 3.8+

## Ejecución

```bash
git clone https://github.com/<tu-usuario>/calculadora-javafx.git
cd calculadora-javafx
mvn clean javafx:run
```

## Estructura del proyecto

```
calculadora-javafx/
├── pom.xml
├── docs/capturas/                      # Capturas usadas en este README
└── src/main/
    ├── java/com/example/calculadora/
    │   ├── App.java                    # Interfaz gráfica (JavaFX)
    │   └── Calculadora.java            # Lógica de la calculadora
    └── resources/estilos.css           # Estilos CSS
```

## Decisiones de diseño

- **Separación de responsabilidades:** `Calculadora` no depende de JavaFX, así que se puede probar o reutilizar sin interfaz.
- **`BigDecimal`:** resultados exactos en decimales; se redondea a 12 cifras significativas al mostrar.
- **Estilos en CSS:** los colores y formas se definen en `estilos.css`, sin tocar el código Java.
