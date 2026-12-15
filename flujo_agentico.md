# Flujo agéntico de trabajo asistido — Patrón Proxy

## Objetivo
Diseñar, implementar y validar un ejemplo Java del patrón Proxy que controle el acceso a un documento, difiera su carga y reutilice el recurso real.

## Entradas
- Caso de uso: acceso controlado a un documento costoso.
- Requisitos: interfaz común, proxy y recurso real, permiso antes de delegar, carga bajo demanda, reutilización, documentación y diagramas.
- Restricciones: Java estándar, paquetes `mx.com.cuh`, nombres y mensajes en español.

## Pasos del flujo
1. Analizar los criterios de aceptación y extraer los roles del patrón.
2. Definir la interfaz `Documento`, común al proxy y al recurso real.
3. Implementar `DocumentoReal` con un mensaje visible al cargar el recurso.
4. Implementar `DocumentoProxy` para validar al usuario antes de crear o consultar el documento.
5. Crear `AplicacionProxy`, cuyo cliente solo conoce la interfaz.
6. Documentar el caso de uso, la estructura, la ejecución y los costos del patrón.
7. Elaborar los diagramas UML de clases y secuencia en SVG.
8. Crear una infografía con definición, funcionamiento, cuándo usarlo, ventajas y limitaciones.
9. Compilar y ejecutar el programa; revisar los escenarios permitidos y denegados.

## Agentes o herramientas utilizadas
- Asistente de IA: apoyo en el análisis de requisitos, propuesta de estructura, redacción y diagramas.
- Java JDK: compilación y ejecución.
- Terminal o IDE Eclipse: validación técnica y revisión del resultado.
- SVG y herramienta gráfica: representación de UML e infografía.

## Archivos generados
- `src/main/java/mx/com/cuh/interfaces/Documento.java`
- `src/main/java/mx/com/cuh/recursos/DocumentoReal.java`
- `src/main/java/mx/com/cuh/proxy/DocumentoProxy.java`
- `src/main/java/mx/com/cuh/AplicacionProxy.java`
- `README.md`
- `docs/flujo_agentico.md`
- `docs/uml/diagrama_clases.svg`
- `docs/uml/diagrama_secuencia.svg`
- `docs/infografia_patron.png`

## Validación humana
La persona que entrega debe:
1. Revisar que la regla de autorización corresponda al caso de uso.
2. Compilar y ejecutar el proyecto en su equipo.
3. Confirmar que la solicitud denegada no provoque la carga del documento.
4. Confirmar que la primera solicitud autorizada cargue el documento una sola vez.
5. Confirmar que la siguiente solicitud autorizada reutilice el objeto.
6. Abrir ambos SVG y revisar que coincidan con las clases y el flujo implementado.
7. Personalizar el criterio de autorización si el proyecto requiere roles o usuarios distintos.
8. Crear el repositorio Git, subir los archivos y verificar que la URL entregada en Classroom sea accesible.

La asistencia automatizada no sustituye la revisión del código, la prueba en el entorno de entrega ni la validación de las decisiones de seguridad.
