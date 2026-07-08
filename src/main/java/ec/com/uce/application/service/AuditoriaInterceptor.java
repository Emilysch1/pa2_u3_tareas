package ec.com.uce.application.service;

import java.time.LocalDateTime;
import java.util.Arrays;

import ec.com.uce.domain.model.Auditoria;
import ec.com.uce.infraestructure.repository.AuditoriaRepositoryImpl;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@MedirTiempo
@Interceptor
@Priority(1)
public class AuditoriaInterceptor {
   
    @Inject
    private AuditoriaRepositoryImpl auditoriaRepositoryImpl;

    @AroundInvoke
    public Object medirTiempo(InvocationContext context) throws Exception {
        long inicio = System.currentTimeMillis();

        Object resultado = null;
        try {
            resultado = context.proceed();
        } finally {
            long fin = System.currentTimeMillis();
            long tiempoTotal = fin - inicio;

            String nombreMetodo = context.getMethod().getName();
            String argumentos = Arrays.toString(context.getParameters());

            System.out.println(" Método ejecutado: " + nombreMetodo);
            System.out.println("Argumentos: " + argumentos);
            System.out.println("Tiempo de ejecución: " + tiempoTotal + " ms\n");

            // Crear entidad para la base de datos
            Auditoria auditoria = new Auditoria();
            auditoria.setNombreMetodo(nombreMetodo);
            auditoria.setArgumentos(argumentos);
            auditoria.setFechaHoraEjecucion(LocalDateTime.now());
            auditoria.setTiempoEjecucionMs(tiempoTotal);

            this.auditoriaRepositoryImpl.guardarAuditoriaNuevaTransaccion(auditoria);
        }

        return resultado;
    }
}