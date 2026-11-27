# Matriz de Casos de Prueba — Sistema AulaLogic

* **Estudiante:** Matías Alejandro Pico Cepeda
* **Asignatura:** Algoritmos y Lógica de Programación (FISEI - UTA)
* **Variante asignada:** Variante D (Promedio mínimo de aprobación: 14.0)

| Caso | Situación que se comprueba | Entrada de prueba | Resultado esperado | Resultado obtenido | Estado |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **CP01** | Registro correcto de un estudiante | Opción `1`<br>Código: `E001`<br>Nombre: `Ana Torres`<br>Notas: `15`, `18`, `12` | El sistema valida los datos, almacena al estudiante en la lista y muestra confirmación de registro exitoso. | Muestra: `Estudiante registrado con exito.` Al listar, refleja promedio `15.00`, Max `18`, Min `12` y estado `APROBADO`. | Aprobado |
| **CP02** | Intento de registrar un código duplicado | Opción `1`<br>Código: `E001` (ya registrado previamente) | El sistema detecta la duplicidad, rechaza el código y vuelve a solicitar uno válido. | Muestra: `Error: Ya existe un estudiante registrado con el codigo E001.` y vuelve a pedir el código. | Aprobado |
| **CP03** | Calificación fuera del rango permitido | Opción `1`<br>Código: `E002`<br>Nombre: `Luis Perez`<br>Nota 1: `25`, luego `-3`, luego `10` | El sistema rechaza valores menores a `0` o mayores a `20` y solicita reingresar la nota hasta ser válida. | Muestra: `Error: La calificacion debe estar entre 0 y 20.` en ambos intentos fallidos y acepta `10` para continuar. | Aprobado |
| **CP04** | Promedio igual al límite de aprobación asignado | Opción `1`<br>Código: `E003`<br>Nombre: `Carlos Ruiz`<br>Notas: `14`, `14`, `14` | El sistema calcula el promedio exacto `14.00` y asigna el estado `APROBADO` al cumplir el límite mínimo (`14.0`). | En el listado y búsqueda presenta `Promedio: 14.00` y `Estado: APROBADO`. | Aprobado |
| **CP05** | Búsqueda de un estudiante existente | Opción `3`<br>Código: `E001` | Muestra la ficha completa del estudiante: código, nombre, las 3 calificaciones, promedio, nota máxima, nota mínima y estado. | Despliega todos los datos de `Ana Torres` con cálculos exactos (`Promedio: 15.00`, `Max: 18`, `Min: 12`, `APROBADO`). | Aprobado |
| **CP06** | Búsqueda de un estudiante inexistente | Opción `3`<br>Código: `E999` | Muestra un mensaje informativo indicando que no existe ningún registro con ese código, sin detener el programa. | Muestra: `No se encontro ningun estudiante con el codigo: E999` y regresa al menú principal. | Aprobado |
| **CP07** | Reporte sin estudiantes registrados | Opción `4` (ejecutada con la lista de estudiantes vacía) | El sistema controla la lista vacía, evita divisiones entre cero y muestra un mensaje informativo. | Muestra: `No existen registros para generar el reporte academico.` sin lanzar excepciones. | Aprobado |
| **CP08** | Guardado y recuperación al reiniciar | Opción `6` (Salir) y posterior reinicio de la aplicación | Al salir guarda todos los registros en `datos/estudiantes.txt`; al iniciar nuevamente los lee y reconstruye los objetos. | Guarda correctamente y al volver a ejecutar muestra: `Se recuperaron 3 registros desde datos\estudiantes.txt`. | Aprobado |

## Resumen de ejecución
* **Total de pruebas ejecutadas:** 8
* **Pruebas aprobadas:** 8 (100%)
* **Observaciones:** Todos los requerimientos funcionales (`RF01` a `RF05`) y validaciones de entrada operan conforme a lo especificado para la Variante D.