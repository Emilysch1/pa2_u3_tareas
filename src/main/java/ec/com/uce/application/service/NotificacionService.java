package ec.com.uce.application.service;

import ec.com.uce.domain.model.Notificacion;
import ec.com.uce.infraestructure.repository.NotificacionRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class NotificacionService {

    @Inject
    private NotificacionRepositoryImpl notificacionRepositoryImpl;

    @MedirTiempo
    public void guardar(Notificacion notificacion) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del NotificacionService: " + nombreHilo);
        System.out.println("Id:" + Thread.currentThread().threadId());
        this.notificacionRepositoryImpl.persist(notificacion);

    }

    public Notificacion buscarPorId(Integer id) {
        return this.notificacionRepositoryImpl.findById(id);
    }
}
