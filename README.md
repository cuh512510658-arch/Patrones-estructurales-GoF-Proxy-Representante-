# Patrón Proxy: acceso controlado a documentos

## Problema y caso de uso
Un sistema necesita mostrar un documento costoso o confidencial. No conviene cargarlo antes de saber si el usuario tiene permiso ni repetir su carga en cada consulta.

El ejemplo simula un documento llamado `Reporte confidencial.pdf`. Solo el usuario `Ana` está autorizado. El usuario `Carlos` recibe una denegación. La primera consulta autorizada crea el documento real y las siguientes reutilizan la misma instancia.

## Patrón aplicado
**Proxy**: objeto intermediario que implementa la misma interfaz que el objeto real y controla el acceso a este.

- `Documento`: interfaz común.
- `DocumentoReal`: representa el recurso costoso y simula su carga.
- `DocumentoProxy`: verifica permisos, realiza la carga diferida y reutiliza el objeto real.
- `AplicacionProxy`: cliente que trabaja únicamente con la interfaz `Documento`.

El control de acceso queda centralizado en el proxy, por lo que el cliente no necesita conocer cómo se comprueban permisos ni cuándo se carga el recurso.

## Estructura de carpetas
```text
Patron_Proxy/
├── src/main/java/mx/com/cuh/
│   ├── AplicacionProxy.java
│   ├── interfaces/Documento.java
│   ├── proxy/DocumentoProxy.java
│   └── recursos/DocumentoReal.java
├── docs/
│   ├── flujo_agentico.md
│   ├── infografia_patron.png
│   └── uml/
│       ├── diagrama_clases.svg
│       └── diagrama_secuencia.svg
└── README.md
```

## Requisitos
- JDK 8 o superior.
- Eclipse, IntelliJ IDEA o terminal.
- No requiere librerías externas ni conexión a internet.

## Ejecución desde terminal
Desde la carpeta raíz del proyecto:

```bash
javac -encoding UTF-8 -d out src/main/java/mx/com/cuh/interfaces/Documento.java src/main/java/mx/com/cuh/recursos/DocumentoReal.java src/main/java/mx/com/cuh/proxy/DocumentoProxy.java src/main/java/mx/com/cuh/AplicacionProxy.java
java -cp out mx.com.cuh.AplicacionProxy
```

En Eclipse:
1. Crea o importa el proyecto Java `Patron_Proxy`.
2. Verifica que `src/main/java` esté reconocido como carpeta de código fuente.
3. Abre `AplicacionProxy.java`.
4. Ejecuta **Run As > Java Application**.

## Resultado esperado
1. Carlos es rechazado y no se carga el documento.
2. Ana es autorizada; el proxy crea el documento real y muestra el contenido.
3. En la segunda consulta de Ana, el proxy reutiliza la instancia y no repite la carga.

## Control centralizado y costos
El proxy centraliza una regla de acceso antes de delegar, además de administrar el ciclo de creación del recurso. Esto reduce la posibilidad de que cada cliente implemente su propia comprobación.

La capa adicional introduce una indirección y algo más de código, mantenimiento y posibles puntos de fallo. Una política mal definida —por ejemplo, una lista de usuarios desactualizada o una comparación incorrecta— puede bloquear a usuarios legítimos o permitir accesos indebidos. En un sistema real, los permisos deben validarse con una fuente confiable, contemplar roles y manejar errores de forma segura.

## Publicar en GitHub y entregar en Classroom
1. Crea un repositorio nuevo llamado `Patron_Proxy`.
2. Sube el contenido de esta carpeta conservando su estructura.
3. Copia la URL real del repositorio.
4. Pega esa URL en la entrega de Classroom. No uses una URL inventada: debe ser la del repositorio que creaste.
