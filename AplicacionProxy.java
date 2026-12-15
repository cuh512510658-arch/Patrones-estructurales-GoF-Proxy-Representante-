package mx.com.cuh;

import mx.com.cuh.interfaces.Documento;
import mx.com.cuh.proxy.DocumentoProxy;

/** Demuestra acceso permitido, denegado, carga diferida y reutilización. */
public class AplicacionProxy {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE ACCESO A DOCUMENTOS ===");

        // El cliente depende de la interfaz, no de DocumentoReal.
        Documento documento = new DocumentoProxy(
                "Reporte confidencial.pdf", "ana");

        System.out.println("\n--- 1. Solicitud no autorizada ---");
        documento.mostrar("Carlos");

        System.out.println("\n--- 2. Primera solicitud autorizada ---");
        documento.mostrar("Ana");

        System.out.println("\n--- 3. Segunda solicitud autorizada ---");
        documento.mostrar("Ana");

        System.out.println("\n=== FIN DE LA DEMOSTRACIÓN ===");
    }
}
