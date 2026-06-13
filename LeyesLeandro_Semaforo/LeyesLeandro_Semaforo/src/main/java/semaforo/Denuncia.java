package semaforo;

import java.time.LocalDate;

/**
 *
 * @author Leandro
 */
public class Denuncia {

    private int codD;
    private LocalDate fechaDenuncia;
    private String calleX;
    private String calleY;
    private String problema;
    private String prioridad;
    private Persona denunciante;
    private Semaforo semaforo;
    private OrdenComposicion ordenAsignada;

    public Denuncia(int codD, LocalDate fecha, String calleX, String calleY, String problema, String prioridad, Persona denunciante, Semaforo semaforo) {
        this.codD = codD;
        this.fechaDenuncia = fecha;
        this.calleX = calleX;
        this.calleY = calleY;
        this.problema = problema;
        this.prioridad = prioridad;
        this.denunciante = denunciante;
        this.semaforo = semaforo;
        this.ordenAsignada = null;
    }

    public int getCodD() {
        return codD;
    }

    public LocalDate getFechaDenuncia() {
        return fechaDenuncia;
    }

    public String getCalleX() {
        return calleX;
    }

    public String getCalleY() {
        return calleY;
    }

    public String getProblema() {
        return problema;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public Persona getDenunciante() {
        return denunciante;
    }

    public Semaforo getSemaforo() {
        return semaforo;
    }

    public OrdenComposicion getOrdenComposicion() {
        return ordenAsignada;
    }

    public void setOrdenComposicion(OrdenComposicion orden) {
        this.ordenAsignada = orden;
    }

    public boolean tieneOrden() {
        return ordenAsignada != null;
    }

    public boolean esPrioridadValida() {
        if (prioridad == null) {
            return false;
        }

        if (prioridad.equals("Alta")) {
            return true;
        }

        if (prioridad.equals("Media")) {
            return true;
        }

        if (prioridad.equals("Baja")) {
            return true;
        }

        return false;
    }
}
