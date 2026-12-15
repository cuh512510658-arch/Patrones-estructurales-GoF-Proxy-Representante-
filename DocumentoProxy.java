package mx.com.cuh.proxy;

import mx.com.cuh.interfaces.Documento;
import mx.com.cuh.recursos.DocumentoReal;

/**
 * Controla el acceso y administra la creación diferida del recurso real.
 * Solo los usuarios autorizados pueden provocar la carga del documento.
 */
public class DocumentoProxy implements Documento {
    private final String nombre;
    private final String usuarioAutorizado;
    private DocumentoReal documentoReal;

    public DocumentoProxy(String nombre, String usuarioAutorizado) {
        this.nombre = nombre;
        this.usuarioAutorizado = usuarioAutorizado;
        System.out.println("[PROXY] Proxy preparado. El documento aún no se ha cargado.");
    }

    @Override
    public void mostrar(String usuario) {
        System.out.println("\n[PROXY] Solicitud recibida de: " + usuario);

        if (!tienePermiso(usuario)) {
            System.out.println("[ACCESO DENEGADO] " + usuario
                    + " no tiene permiso para consultar " + nombre + ".");
            return;
        }

        System.out.println("[ACCESO PERMITIDO] Verificación correcta.");

        if (documentoReal == null) {
            System.out.println("[PROXY] Creando el documento real por primera vez...");
            documentoReal = new DocumentoReal(nombre);
        } else {
            System.out.println("[PROXY] Reutilizando el documento real ya cargado.");
        }

        documentoReal.mostrar(usuario);
    }

    private boolean tienePermiso(String usuario) {
        return usuario != null && usuario.equalsIgnoreCase(usuarioAutorizado);
    }
}
