package ec.com.uce.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "matricula")
public class Matricula {

    @Id
    @SequenceGenerator(name = "seq_matricula_generador", sequenceName = "matricula_id_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_matricula_generador")
    @Column(name = "matr_id")
    private Integer id;

    @Column(name = "matr_estudiante_id")
    private String estudianteId;

    @Column(name = "matr_codigo_carrera")
    private String codigoCarrera;
    
    @Column(name = "matr_fecha_matricula")
    private LocalDateTime fechaMatricula;

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getEstudianteId() {
        return estudianteId;
    }
    public void setEstudianteId(String estudianteId) {
        this.estudianteId = estudianteId;
    }
    public String getCodigoCarrera() {
        return codigoCarrera;
    }
    public void setCodigoCarrera(String codigoCarrera) {
        this.codigoCarrera = codigoCarrera;
    }
    public LocalDateTime getFechaMatricula() {
        return fechaMatricula;
    }
    public void setFechaMatricula(LocalDateTime fechaMatricula) {
        this.fechaMatricula = fechaMatricula;
    }

}
