package ec.com.uce;

import java.time.LocalDate;

import ec.com.uce.application.service.EstudianteService;

import ec.com.uce.domain.model.Estudiante;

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
        private EstudianteService estudianteService;

        @Override
        public int run(String... args) {

            String nombreHilo = Thread.currentThread().getName();
            System.out.println("Nombre del hilo Main: " + nombreHilo);
            System.out.println("Id: " + Thread.currentThread().threadId());

            System.out.println("=========================================");
            System.out.println("Iniciando prueba de estudiante");
            System.out.println("=========================================");

            // 1. Crear y guardar inicialmente
            Estudiante estudiante = new Estudiante();
            estudiante.setCedula("1755842190");
            estudiante.setNombre("Emily");
            estudiante.setApellido("Chango");
            estudiante.setGenero("Femenino");
            estudiante.setFechaNacimiento(LocalDate.of(1999, 6, 9));

            estudianteService.guardar(estudiante);
            System.out.println("ESTUDIANTE AÑADIDO: " + estudiante + "\n");

            // Guardamos el ID que la base de datos le asignó automáticamente
            Integer idEstudiante = estudiante.getId();

            Integer idExistente = 6; 

            // 1. Buscar
            Estudiante estudiante1 = estudianteService.buscarPorId(idExistente);

            // 2. Actualizar
            estudiante.setNombre("Emily Susana");
            estudianteService.actualizar(estudiante1);
            System.out.println("[INFO] Actualizado: " + estudiante1);

            // 3. Eliminar
           /*  estudianteService.eliminar(estudiante1);
            System.out.println("[INFO] Eliminado con éxito.\n");*/

            return 0;
        }
    }
}