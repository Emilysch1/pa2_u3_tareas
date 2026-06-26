package ec.com.uce;

import java.time.LocalDate;

import ec.com.uce.application.service.MascotaService;
import ec.com.uce.domain.model.Mascota;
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
        private MascotaService mascotaService;

        @Override
        public int run(String... args) {
            System.out.println("Prueba Mascota");

           /* Mascota mascota = new Mascota();
            mascota.setNombre("Max");
            mascota.setEspecie("Perro");
            mascota.setFechaNacimiento(LocalDate.of(2022, 5, 10));

            mascotaService.guardar(mascota);*/

             Mascota mB = mascotaService.buscarPorId(1);
             System.out.println("Nombre de la mascota: " + mB.getNombre());
             System.out.println("Especie: " + mB.getEspecie());
            return 0;
        }

    }

}
