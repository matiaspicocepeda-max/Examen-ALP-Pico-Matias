# Sistema de Seguimiento del Rendimiento Académico - AulaLogic

* **Estudiante:** Matías Alejandro Pico Cepeda
* **Carrera:** Ingeniería de Software — Primer Semestre (Software B)
* **Asignatura:** Algoritmos y Lógica de Programación
* **Institución:** Universidad Técnica de Ambato (FISEI)
* **Variante asignada:** Variante D (Promedio mínimo de aprobación: 14)

## Descripción del problema
Aplicación de consola en Java diseñada para registrar, consultar, procesar y almacenar las calificaciones (3 notas sobre 20) de los estudiantes de una asignatura. Mantiene la persistencia de datos mediante archivos de texto plano (`datos/estudiantes.txt`) y genera reportes estadísticos del rendimiento académico del curso.

## funcionalidades implementadas

    Registro de estudiantes con validación de unicidad de código, caracteres prohibidos (;), campos vacíos y rango numérico de calificaciones (0 a 20).

    Cálculo automático de promedio decimal, nota máxima, nota mínima y estado académico (APROBADO / REPROBADO).

    Búsqueda individual por código y listado general.

    Reporte académico con totales, porcentaje de aprobación, promedio general, extremos, alumnos bajo la media y ranking ordenado de mayor a menor promedio.

    Persistencia automática al iniciar y cerrar el programa en datos/estudiantes.txt.

## Limitaciones

    La interfaz funciona únicamente mediante consola de texto.

    El sistema admite exactamente tres calificaciones enteras por estudiante.
## Compilación y ejecución
Desde la carpeta raíz del proyecto:
```bash
javac src/*.java -d bin
java -cp bin Main

