package mx.com.cuh.recursos;

import mx.com.cuh.interfaces.Documento;

/** Recurso costoso: simula la carga de un documento desde almacenamiento. */
public class DocumentoReal implements Documento {
    private final String nombre;

    public DocumentoReal(String nombre) {
        this.nombre = nombre;
        cargarDocumento();
    }

    private void cargarDocumento() {
        System.out.println("[CARGA] Abriendo y preparando el documento: " + nombre);
    }

    @Override
    public void mostrar(String usuario) {
        System.out.println("[DOCUMENTO] " + usuario + " está consultando: " + nombre);
        System.out.println("Contenido: Información interna del proyecto CUH.");
    }
}
