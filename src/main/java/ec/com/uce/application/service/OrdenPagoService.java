package ec.com.uce.application.service;

import ec.com.uce.domain.model.OrdenPago;
import ec.com.uce.infraestructure.repository.OrdenPagoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class OrdenPagoService {

    @Inject
    private OrdenPagoRepositoryImpl ordenPagoRepositoryImpl;

    @MedirTiempo
    public void guardar(OrdenPago ordenPago) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del OrdenPagoService: " + nombreHilo);
        System.out.println("Id:" + Thread.currentThread().threadId());
        this.ordenPagoRepositoryImpl.persist(ordenPago);
    }

    public OrdenPago buscarPorId(Integer id) {
        return this.ordenPagoRepositoryImpl.findById(id);
    }
}
