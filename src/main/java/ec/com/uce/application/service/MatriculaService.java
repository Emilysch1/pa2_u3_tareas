package ec.com.uce.application.service;

import java.time.LocalDateTime;

import ec.com.uce.domain.model.Historial;
import ec.com.uce.domain.model.Matricula;
import ec.com.uce.domain.model.Notificacion;
import ec.com.uce.domain.model.OrdenPago;
import ec.com.uce.infraestructure.repository.MatriculaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MatriculaService {
  
    @Inject
    private MatriculaRepositoryImpl matriculaRepositoryImpl;

    @Inject
    private HistorialService historialService;

    @Inject
    private OrdenPagoService ordenPagoService;

    @Inject
    private NotificacionService notificacionService;

    @MedirTiempo
    public void guardar(Matricula matricula) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del MatriculaService: " + nombreHilo);
        System.out.println("Id: " + Thread.currentThread().threadId());
        this.matriculaRepositoryImpl.persist(matricula);


        Historial historial = new Historial();
        historial.setEstudianteId(matricula.getEstudianteId());
        historial.setEstado("VERIFICADO");
        historial.setFechaVerificacion(LocalDateTime.now());
        this.historialService.guardar(historial);

      
        OrdenPago orden = new OrdenPago();
        orden.setEstudianteId(matricula.getEstudianteId());
        orden.setMonto(35.50);
        orden.setEstado("EMITIDO");
        this.ordenPagoService.guardar(orden);

        Notificacion noti = new Notificacion();
        noti.setEstudianteId(matricula.getEstudianteId());
        noti.setTipo("SMS");
        noti.setMensaje("Trámite de matrícula procesado.");
        this.notificacionService.guardar(noti);
    }

    public Matricula buscarPorId(Integer id) {
        return this.matriculaRepositoryImpl.findById(id);
    }
}