package ec.com.uce.infraestructure.repository;

import ec.com.uce.domain.model.Mascota;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MascotaRepositoryImpl implements PanacheRepositoryBase<Mascota, Integer> {

}
