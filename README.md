
# CYBER PROTOCOL

> Sistema de recuperación de nodos y detección de amenazas digitales.

![Java](https://img.shields.io/badge/Java-17-orange)
![Maven](https://img.shields.io/badge/Maven-Build-blue)
![JUnit](https://img.shields.io/badge/JUnit-5-green)
![Tests](https://img.shields.io/badge/Tests-100%20Passed-brightgreen)
![Architecture](https://img.shields.io/badge/Architecture-MVC-purple)

## Descripción

CYBER PROTOCOL es una versión del clásico juego
Buscaminas, desarrollada en Java con una temática
de ciberseguridad.

El jugador asume el papel de un operador digital
cuya misión consiste en recuperar nodos seguros,
identificar virus y proteger la red mediante
cortafuegos y herramientas de escaneo.

El proyecto aplica los principios de programación
orientada a objetos, arquitectura MVC, persistencia
binaria y pruebas automatizadas.

## Características principales

- Tablero de 10 x 10.
- 10 virus distribuidos aleatoriamente.
- Primer movimiento seguro.
- Exploración recursiva de nodos.
- Sistema de cortafuegos.
- Dos escaneos de amenazas por partida.
- Sistema de puntuación.
- Cronómetro integrado.
- Cinco rangos de operador.
- Guardado y recuperación de partidas.
- Historial de operaciones.
- Ranking de jugadores.
- Interfaz de consola con colores ANSI.
- Identificadores únicos UUID.
- Prevención de registros duplicados.
- Manual de instrucciones integrado.
- 100 pruebas automatizadas aprobadas.

## Reglas del juego

1. El tablero contiene 100 nodos y 10 virus.
2. El operador debe recuperar los 90 nodos seguros.
3. Los números indican los virus adyacentes.
4. Los nodos vacíos permiten una exploración recursiva.
5. Los cortafuegos permiten marcar posibles amenazas.
6. El escáner detecta virus en un sector de 3 x 3.
7. Explorar un virus provoca la derrota.
8. Recuperar todos los nodos seguros permite ganar.

## Sistema de puntuación

| Acción | Puntos |
|--------|--------|
| Recuperar un nodo seguro | 10 |
| Completar la misión | 500 adicionales |
| Puntuación máxima | 1400 |

## Rangos de operador

| Rango | Puntuación |
|-------|------------|
| Novato digital | 0 - 199 |
| Operador de red | 200 - 399 |
| Hacker avanzado | 400 - 699 |
| Cyber Elite | 700 - 999 |
| Ghost Protocol | 1000 o más |

## Arquitectura del proyecto

El sistema utiliza el patrón de diseño MVC
(Modelo-Vista-Controlador).

### Modelo

Contiene las reglas del juego, las entidades,
la puntuación, el cronómetro y los recursos.

### Vista

Presenta los menús, el tablero, las estadísticas,
los resultados y el manual de instrucciones.

### Controlador

Gestiona las acciones del usuario y coordina
la comunicación entre los componentes.

### Persistencia

Permite almacenar y recuperar partidas e
historiales mediante archivos binarios.

### Excepciones

Gestiona situaciones inválidas mediante
excepciones estándar y personalizadas.

## Estructura del proyecto

    Buscaminas/
    ├── docs/
    │   └── Diagrama_UML_CyberProtocol.svg
    ├── src/
    │   ├── main/
    │   │   └── java/
    │   │       ├── buscaminas/
    │   │       ├── buscaminas.modelo/
    │   │       ├── buscaminas.vista/
    │   │       ├── buscaminas.controlador/
    │   │       ├── buscaminas.persistencia/
    │   │       └── buscaminas.excepciones/
    │   └── test/
    │       └── java/
    │           └── buscaminas.pruebas/
    ├── .gitignore
    ├── pom.xml
    └── README.md

## Programación orientada a objetos

El proyecto aplica los siguientes conceptos:

- Encapsulamiento.
- Herencia.
- Polimorfismo.
- Abstracción.
- Interfaces.
- Asociación.
- Composición.
- Manejo de excepciones.

También se aplicaron principios de código limpio,
SOLID, DRY y KISS durante el desarrollo y la
refactorización del sistema.

## Diagrama UML

El diagrama representa las clases, interfaces,
atributos, métodos y relaciones del proyecto.

[Ver diagrama UML completo](docs/Diagrama_UML_CyberProtocol.svg)

## Persistencia de datos

El sistema utiliza serialización de objetos Java.

Los archivos se generan en la carpeta datos:

- cyber_protocol.dat
- historial.dat

El almacenamiento utiliza archivos temporales
para reducir el riesgo de corrupción durante
el guardado.

Los archivos binarios no están cifrados y deben
cargarse únicamente desde fuentes confiables.

## Tecnologías utilizadas

- Java 17.
- Eclipse IDE.
- Apache Maven.
- JUnit 5.
- PlantUML.
- Git.
- GitHub.

## Requisitos de ejecución

- JDK 17 o superior.
- Apache Maven.
- Eclipse IDE (opcional).
- Terminal compatible con colores ANSI.

## Ejecutar desde Eclipse

1. Importar el proyecto como Existing Maven Project.
2. Esperar la descarga de las dependencias.
3. Abrir la clase Main.java.
4. Seleccionar Run As > Java Application.

## Ejecutar desde la terminal

Compilar el proyecto:

    mvn clean package

Ejecutar el programa:

    java -cp target/classes buscaminas.Main

## Pruebas automatizadas

El proyecto cuenta con 100 pruebas automatizadas
ejecutadas correctamente en Eclipse mediante JUnit.

| Resultado | Cantidad |
|-----------|----------|
| Pruebas ejecutadas | 100 |
| Pruebas aprobadas | 100 |
| Errores | 0 |
| Fallos | 0 |

Las pruebas verifican:

- Comportamiento de las casillas.
- Generación del tablero.
- Exploración recursiva.
- Escáner de amenazas.
- Cortafuegos.
- Puntuación.
- Cronómetro.
- Gestión de partidas.
- Persistencia binaria.
- Historial y ranking.
- Validación de entradas.
- Identificadores únicos.
- Integración de componentes.

Para ejecutar las pruebas con Maven:

    mvn test

## Información académica

Universidad Politécnica Salesiana

Asignatura: Programación Orientada a Objetos.

Proyecto final: Buscaminas con arquitectura MVC.

### Integrantes

- Integrante 1
- Integrante 2
- Integrante 3
- Integrante 4

## Conclusión

CYBER PROTOCOL demuestra la aplicación práctica
de la programación orientada a objetos mediante
un videojuego interactivo, modular y mantenible.

El desarrollo permitió integrar conceptos de
arquitectura de software, manejo de excepciones,
persistencia de datos y pruebas automatizadas.

---

**CYBER PROTOCOL**

SYSTEM ONLINE | MISSION READY
