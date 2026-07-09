package ec.com.uce.application.service;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.util.Arrays;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Archivo
@Interceptor
@Priority(1)
public class ArchivoInterceptor {
    @AroundInvoke
    public Object medirTiempo(InvocationContext context) throws Exception {
        long inicio = System.currentTimeMillis();

        Object resultado = null;
        try {
            resultado = context.proceed();
        } finally {
            long fin = System.currentTimeMillis();
            long tiempoTotal = fin - inicio;

            String metodo = context.getMethod().getName();
            String argumentos = Arrays.toString(context.getParameters());
            String fechaHora = LocalDateTime.now().toString();

            System.out.println("\n=========================================");
            System.out.println("EJECUTANDO MÉTODO: " + metodo.toUpperCase());
            System.out.println("TIEMPO DE EJECUCIÓN: " + tiempoTotal + " ms");
            System.out.println("=========================================");

            try (FileWriter fw = new FileWriter("auditoria.txt", true);
                    PrintWriter pw = new PrintWriter(fw)) {

                pw.println("Fecha/Hora: " + fechaHora);
                pw.println("Método: " + metodo);
                pw.println("Tiempo de Ejecución: " + tiempoTotal + " ms");
                pw.println("Argumentos: " + argumentos);
                pw.println("--------------------------------------------------");

                System.out.println("[OK] Datos guardados con éxito en 'auditoria.txt'");
            } catch (IOException e) {
                System.err.println("[ERROR] No se pudo escribir en el archivo txt: " + e.getMessage());
            }

        }
        return resultado;
    }
}
