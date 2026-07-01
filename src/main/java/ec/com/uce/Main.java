package ec.com.uce;

import java.time.LocalDateTime;

import ec.com.uce.application.service.MatriculaService;
import ec.com.uce.domain.model.Matricula;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {

        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private MatriculaService matriculaService;

        @Override
        public int run(String... args) {

    
            String nombreHilo = Thread.currentThread().getName();
            System.out.println("Nombre del hilo Main: " + nombreHilo);
            System.out.println("Id: " + Thread.currentThread().threadId());

            System.out.println("Iniciando Registro de Matrícula");

     
            Matricula matriculaPrueba = new Matricula();
            matriculaPrueba.setEstudianteId("1755842190");
            matriculaPrueba.setCodigoCarrera("SOFTWARE-027");
            matriculaPrueba.setFechaMatricula(LocalDateTime.now());
            this.matriculaService.guardar(matriculaPrueba);

           
            System.out.println("\nEjecutando consulta de verificación por ID...");
            Matricula verificada = this.matriculaService.buscarPorId(1);
            if (verificada != null) {
                System.out.println("Confirmación de Matrícula para Estudiante: " + verificada.getEstudianteId());
            }

            System.out.println("Fin del Proceso de Matrícula");

            return 0;
        }
    }
}