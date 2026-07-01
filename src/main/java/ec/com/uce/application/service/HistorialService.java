package ec.com.uce.application.service;

import ec.com.uce.domain.model.Historial;
import ec.com.uce.infraestructure.repository.HistorialRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class HistorialService {

    @Inject
    private HistorialRepositoryImpl historialRepositoryImpl;

    @MedirTiempo
    public void guardar(Historial historial) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del HistorialService: " + nombreHilo);
        System.out.println("Id:" + Thread.currentThread().threadId());
        this.historialRepositoryImpl.persist(historial);
    }

    public Historial buscarPorId(Integer id) {
        return this.historialRepositoryImpl.findById(id);
    }
}
