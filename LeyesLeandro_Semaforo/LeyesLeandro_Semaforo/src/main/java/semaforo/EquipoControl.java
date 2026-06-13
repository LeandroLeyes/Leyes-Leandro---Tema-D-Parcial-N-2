package semaforo;

import java.util.ArrayList;

/**
 *
 * @author Leandro
 */
public class EquipoControl {

    private int codigo;
    private String especialidad;
    private String estado;
    private ArrayList<Miembro> miembros;
    private Miembro responsable;

    public EquipoControl(int codigo, String especialidad, ArrayList<Miembro> miembros) {
        this.codigo = codigo;
        this.especialidad = especialidad;
        this.miembros = miembros;
        this.estado = "ocupado";
        this.responsable = miembros.isEmpty() ? null : miembros.get(0);
    }

    public int getCodigo() {
        return codigo;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public ArrayList<Miembro> getMiembros() {
        return miembros;
    }

    public Miembro getResponsable() {
        return responsable;
    }

    public void setResponsable(Miembro miembro) {
        this.responsable = miembro;
    }

    public void liberarEquipo() {
        this.estado = "libre";
        for (Miembro m : miembros) {
            m.setLibre(true);
        }
    }

    public ArrayList<Miembro> miembrosPorEquipo() {
        return miembros;
    }
}
