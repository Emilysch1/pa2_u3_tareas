package ec.com.uce.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "notificacion")
public class Notificacion {

    @Id
    @SequenceGenerator(name = "seq_notificacion_generador", sequenceName = "notificacion_id_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_notificacion_generador")
    @Column(name = "not_id")
    private Integer id;

    @Column(name = "not_estudiante_id")
    private String estudianteId;

    @Column(name = "not_tipo")
    private String tipo;
    
    @Column(name = "not_mensaje")
    private String mensaje;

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
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public String getMensaje() {
        return mensaje;
    }
    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}
