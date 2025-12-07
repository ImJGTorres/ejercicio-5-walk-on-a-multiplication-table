# Ejercicio 5 – Walk on a Multiplication Table (AtCoder ABC144 C)

Este repositorio contiene dos soluciones al problema [ABC144C - Walk on a Multiplication Table](https://atcoder.jp/contests/abc144/tasks/abc144_c) de la plataforma AtCoder.

## 🧠 Enunciado Resumido

Takahashi se encuentra en una tabla de multiplicar infinita, donde cada celda (i, j) contiene el valor i × j. Partiendo desde la posición (1, 1), puede moverse hacia la derecha (i, j+1) o hacia abajo (i+1, j). Dado un número `N`, se debe encontrar el número mínimo de movimientos necesarios para llegar a una celda que contenga exactamente `N`.

**Entrada:**
- Un número entero `N` (2 ≤ N ≤ 10¹²)

**Salida:**
- Un solo número: el número mínimo de movimientos requeridos.

## 🚀 Soluciones Implementadas

### ✅ Solución Cándida

- **Enfoque:** Recorrido exhaustivo de toda la tabla de multiplicar hasta encontrar pares (i, j) donde i × j = N.
- **Complejidad:** O(n²)
- **Ventaja:** Fácil de entender.
- **Desventaja:** Muy ineficiente para valores grandes de `N`.

### ⚡ Solución Óptima

- **Enfoque:** Búsqueda del divisor más cercano a la raíz cuadrada de `N` y cálculo del mínimo número de movimientos basado en su simetría.
- **Complejidad:** O(√n)
- **Ventaja:** Muy eficiente incluso con valores grandes de `N`.
- **Desventaja:** Requiere comprensión de la factorización y manipulación algebraica.

## 🧪 Ejemplo de Entrada
10

## ➡️Salida esperada
5

## ⚙️ Tecnologías utilizadas

- *Apache NetBeans IDE*: 21  ![NetBeans](https://img.shields.io/badge/Apache_NetBeans-21-orange.svg)
- *Java Development Kit (JDK)*: 19  ![Java](https://img.shields.io/badge/Java-19-blue.svg)
- *Lenguaje*: Java
