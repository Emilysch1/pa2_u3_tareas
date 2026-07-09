package ec.com.uce.application.service;

import ec.com.uce.domain.model.Estudiante;
import ec.com.uce.infraestructure.repository.EstudianteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EstudianteService {

    @Inject
    private EstudianteRepositoryImpl estudianteRepositoryImpl;

    @Archivo
    public void guardar(Estudiante estudiante) {
        this.estudianteRepositoryImpl.persist(estudiante);
    }

    public Estudiante buscarPorId(Integer id) {
        return this.estudianteRepositoryImpl.findById(id);
    }

   
    public void actualizar(Estudiante estudiante) {
        this.estudianteRepositoryImpl.getEntityManager().merge(estudiante);
    }

    
    public void eliminar(Estudiante estudiante) {
        this.estudianteRepositoryImpl.delete(estudiante);
    }

}
