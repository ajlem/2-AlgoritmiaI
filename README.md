# Algoritmia I - Ejercicios y Prácticas

Repositorio con los ejercicios y prácticas realizados durante el curso 2023-2024 en la asignatura **Algoritmia I** del Grado en Ingeniería Informática.

## Descripción

La asignatura Algoritmia I se centró en el diseño y análisis de algoritmos, con especial énfasis en:

- Técnicas de backtracking frente a soluciones iterativas.
- Verificación formal y especificación de algoritmos.
- Documentación mediante Javadoc.
- Implementación de estructuras de datos y algoritmos clásicos.

Este repositorio recopila las entregas semanales (ejercicios 3 a 15), una práctica no recuperable (que contaba el 15% de la nota) y el proyecto final de backtracking.

## Contenido

Cada carpeta corresponde a un proyecto de NetBeans. A continuación se describe brevemente cada uno:

| Carpeta | Descripción |
|---------|-------------|
| `Ej3-EjercicioFiguras` | Jerarquía de figuras geométricas (Círculo, Cuadrado, Rectángulo, Triángulo) con herencia y polimorfismo. Generación aleatoria de 10.000 figuras, cálculo de áreas/perímetros totales y por tipo, y ordenación usando streams y comparadores. |
| `Ej4-ComparableComparator` | Implementación genérica de TAD Pila y Cola mediante punteros y cursores. Incluye ordenación con `Comparable` y `Comparator` usando el algoritmo de burbuja mejorada. |
| `Ej5` | Gestión de personas (`Persona`, `Estudiant`, `Professor`) con herencia y enums. Generación aleatoria de 10^6 objetos, lectura de nombres/direcciones desde archivo, y ordenación múltiple con `Comparator`. Incluye pre/postcondiciones formales en comentarios. |
| `Ej6` | Conjunto genérico de elementos comparables (`Conjunto<E extends Comparable<E>>`). Generación aleatoria de enteros o cadenas, ordenación y búsqueda dicotómica. Incluye `PersonaComparable` como ejemplo de `Comparable`. |
| `Ej7` | TAD Lista con tres implementaciones: por referencias (`LlistaReferencia`), por cursores (`LlistaCursors`) y usando `LinkedList` (`LlistaReferencia2`). Interfaz `TAD_Llista` con pre/postcondiciones y análisis de complejidad. |
| `Ej8` | Algoritmos de búsqueda en arrays (lineal iterativa/recursiva y dicotómica iterativa/recursiva) con conteo de comparaciones. Incluye una clase `Matriz` para multiplicación de matrices con excepción personalizada. |
| `Ej9` | Búsqueda de un pico (*peak finding*) en un array ordenado de forma creciente y luego decreciente, mediante búsqueda binaria. Complejidad O(log n). |
| `Ej10 Hanoi entrega` | Torres de Hanoi con solución recursiva. Incluye análisis de complejidad, verificación formal (pre/postcondiciones y comprobaciones sintácticas/semánticas) y trazas opcionales con `DEBUG`. |
| `Ej11- Matriu simetrica` | Matriz genérica de elementos comparables (`Matriu<E extends Comparable<E>>`) implementada sobre un array. Incluye comprobación de simetría con algoritmos recursivo e iterativo, pre/postcondiciones, análisis de casos y complejidad O(n²). |
| `Ej12 - Problema Subset sum M` | Problema de suma de subconjuntos (*subset sum*) mediante backtracking. Dado un array de enteros positivos y un valor M, devuelve todos los subconjuntos que suman M. Incluye análisis de complejidad O(2^n) y comentarios de verificación formal. |
| `Ej13 - HeapSort` | Implementación del algoritmo de ordenación HeapSort para elementos comparables. Construye un max-heap y extrae elementos sucesivamente. Complejidad O(n log n). Incluye una implementación alternativa comentada como exploración. |
| `Ej14 - Problema motxilla` | Problema de la mochila (*knapsack*) resuelto con backtracking. Dados pesos, beneficios y capacidad máxima W, devuelve la selección óptima de elementos (array binario). Incluye análisis de complejidad O(2^n), pre/postcondiciones y comentarios de verificación. |
| `Ej15 - Problema MapColor` | Coloreado de mapas (*map coloring*) mediante backtracking. Dado un mapa de regiones y vecinos, determina si es posible colorearlo con un máximo de `nColors` sin que regiones adyacentes compartan color. Incluye implementación recursiva e **implementación iterativa adicional** con `Stack`. Complejidad O(nColors^nRegiones). |
| `Practica no recuperable 15%` | Práctica con especificación formal, verificación y complejidad. Incluye: <br>• `Especificacio_verificacio_complexitat`: ejercicio de especificación, verificación y análisis de complejidad de un algoritmo. <br>• `Projecte 2023 2024`: árbol binario de búsqueda sin elementos repetidos (`BinaryTree` / `BinaryTreeReference`). Operaciones: `isEmpty`, `insert`, `contains`, `longestBranch`, `getMother`, `getRoot`. Implementación recursiva con análisis de complejidad en cada método. |
| `Projecte Backtracking KnapSack 2 weights` | Proyecto final: variante del problema de la mochila con **dos pesos por elemento** y **dos capacidades máximas** (W1, W2). Clases: `ElementMotxilla` (elemento genérico con weight1, weight2 y profit), interfaz `Motxilla` e implementación `MotxillaImpl`. <br>• `recursiu`: backtracking con poda, complejidad O(2^n). <br>• `iteratiu`: programación dinámica con matriz 3D, complejidad O(W1·W2·n). Incluye `DEBUG` y método `printElements` para pruebas. |

## Estructura del repositorio

```text
.
├── Ej3-EjercicioFiguras/
├── Ej4-ComparableComparator/
├── Ej5/
├── Ej6/
├── Ej7/
├── Ej8/
├── Ej9/
├── Ej10 Hanoi entrega/
├── Ej11- Matriu simetrica/
├── Ej12 - Problema Subset sum M/
├── Ej13 - HeapSort/
├── Ej14 - Problema motxilla/
├── Ej15 - Problema MapColor/
├── Practica no recuperable 15%/
│   ├── Especificacio_verificacio_complexitat/
│   ├── Projecte 2023 2024/
├── Projecte Backtracking KnapSack 2 weights/
│   ├── src/backtracking/
│   ├── test/backtracking/
│   └── ...
└── README.md
```

Dentro de cada proyecto se encuentra la estructura típica de NetBeans:

- `src/`: código fuente Java.
- `test/`: pruebas unitarias (JUnit).
- `dist/`: JAR ejecutable y documentación Javadoc (en algunos ejercicios).
- `nbproject/`: archivos de configuración del proyecto.
- `build/`: artefactos de compilación (pueden ignorarse).

## Tecnologías y herramientas

- **Java**
- **NetBeans IDE** (los proyectos vienen configurados con la estructura de NetBeans, espe´cificamente **Ant**).
- **JUnit** para pruebas unitarias.
- **Javadoc** para documentación del código.

## Ejecución

Cada ejercicio es un proyecto independiente. Para ejecutarlo, típicamente se debería seguir estos dos pasos:

1. Abrir la carpeta del ejercicio en NetBeans como proyecto existente.
2. Compilar y ejecutar la clase principal.

## Nota

- **Este repositorio contiene ejercicios académicos.** Algunas implementaciones pueden no ser óptimas o contener errores menores, ya que fueron realizadas como entregas de la asignatura. Se recomienda revisar el código antes de reutilizarlo.