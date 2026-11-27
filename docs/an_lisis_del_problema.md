# Análisis del Problema (Entrada - Proceso - Salida)

* **Sistema:** AulaLogic — Sistema de Seguimiento del Rendimiento Académico
* **Estudiante:** Matías Alejandro Pico Cepeda
* **Asignatura:** Algoritmos y Lógica de Programación (FISEI - UTA)
* **Variante asignada:** Variante D (Promedio mínimo de aprobación: 14.0)

---

## 1. Entradas
* **Opción del menú principal:** Número entero (`int`) comprendido entre `1` y `6`.
* **Datos de registro de cada estudiante:**
  * **Código:** Cadena de texto (`String`), único, no vacío y sin el carácter punto y coma (`;`).
  * **Nombre completo:** Cadena de texto (`String`), no vacío y sin el carácter punto y coma (`;`).
  * **Calificaciones 1, 2 y 3:** Tres números enteros (`int`) almacenados en un arreglo unidimensional (`int[3]`), cada uno validado en el rango de `0` a `20`.
* **Consulta de estudiante:** Código (`String`) del estudiante a buscar.
* **Persistencia (Archivo de entrada):** Líneas de texto leídas automáticamente al iniciar desde `datos/estudiantes.txt` con el formato `codigo; nombre; nota1;nota2;nota3`.

---

## 2. Procesos
* **Validación de entradas:**
  * Control de excepciones (`try-catch`) para evitar cierres inesperados ante entradas no numéricas en menú o notas.
  * Ciclos `while` para garantizar que el código no se duplique, que las cadenas no contengan `;` ni estén vacías, y que las notas estén entre `0` y `20`.
* **Cálculos individuales (Clase `Estudiante`):**
  * **Promedio:** $\text{Promedio} = \frac{n_1 + n_2 + n_3}{3.0}$ (operación con punto flotante para evitar división entera).
  * **Nota máxima y mínima:** Recorrido secuencial del arreglo `notas` mediante ciclo `for`.
  * **Estado académico:** Comparación del promedio calculado contra el límite de la variante asignada ($\text{Promedio} \ge 14.0 \rightarrow \text{APROBADO}$, caso contrario $\text{REPROBADO}$).
* **Procesamiento grupal y reporte (Clase `GestionAcademica`):**
  * Verificación de lista vacía antes de procesar para evitar divisiones entre cero.
  * Conteo de estudiantes totales, aprobados y reprobados mediante acumuladores y contadores.
  * Cálculo del promedio general del curso y del porcentaje de aprobados: $\text{Porcentaje} = \left(\frac{\text{Aprobados}}{\text{Total}}\right) \times 100$.
  * Identificación del estudiante con mayor promedio y con menor promedio.
  * Filtrado de estudiantes cuyo promedio individual sea estrictamente inferior al promedio general.
  * Ordenamiento de una copia de la lista de mayor a menor promedio mediante el algoritmo de burbuja (*Bubble Sort*).
* **Persistencia de datos (Clase `GestorArchivos`):**
  * Lectura con `FileReader` y `BufferedReader` al iniciar la aplicación, reconstruyendo cada objeto `Estudiante` y recalculando sus indicadores.
  * Escritura completa (sobrescritura sin duplicados) con `FileWriter` y `BufferedWriter` al seleccionar la opción `5` o al salir con la opción `6`.

---

## 3. Salidas
* Mensajes interactivos de confirmación, advertencia o error de validación en consola.
* Listado general de estudiantes con sus notas, promedio, nota máxima, nota mínima y estado.
* Ficha detallada del estudiante consultado por código (o aviso si no existe).
* Reporte académico integral con todos los indicadores estadísticos y el ranking ordenado.
* Archivo de texto plano actualizado en `datos/estudiantes.txt`.