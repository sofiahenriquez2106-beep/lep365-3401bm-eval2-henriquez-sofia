## Segunda Evaluación 
* **Estudiante:** Sofía Henríquez
* **Cédula:** 32.378.766
* **Materia:**  Lenguaje de Programación III
* **Sección:** 3401BM
* **Video demostrativo:** https://drive.google.com/file/d/1YoiPw5YFPx1KfiB20Zr0s19T-Ih_lRL5/view?usp=drivesdk
## Arquitectura del proyecto
* **`Datos.java`**: Define el conjunto inicial fijo de 15 materiales (`Libro` y `Revista`) y 9 registros de `Prestamo`.
* **`Biblioteca.java`**: Gestiona las operaciones en memoria sobre materiales y préstamos.
* **`Reportes.java`**: Implementa análisis mediante `Stream` API, `Collectors`, `Comparator` y `.limit(...)`, evitando bucles imperativos en la lógica de consulta.
* **`Main.java`**: Coordina la ejecución del programa y muestra los resultados en consola.

## Análisis y modificación en vivo
* Se trabajó con `records`, `Optional` y pipelines de `Stream` para agrupar, ordenar y limitar resultados (como `topAutores` y `promedioPaginasPorDecada`).
* Para la demostración en video se contempla una modificación puntual en `Reportes.java` (como ajustar el límite en limit(...))
