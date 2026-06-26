package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mascota;
import ec.com.uce.infraestructure.repository.MascotaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MascotaService {

    @Inject
    private MascotaRepositoryImpl mascotaRepositoryImpl;

    public void guardar(Mascota mascota) {
        mascota.persist();
        // mascotaRepositoryImpl.persist(mascota);
    }

    public Mascota buscarPorId(Integer id) {
        return Mascota.findById(id);
        // return mascotaRepositoryImpl.findById(id);
    }
}