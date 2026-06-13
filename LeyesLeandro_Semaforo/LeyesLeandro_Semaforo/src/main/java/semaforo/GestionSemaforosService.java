package semaforo;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author Leandro
 */
public class GestionSemaforosService {

    private ArrayList<Semaforo> semaforos;
    private ArrayList<Persona> personas;
    private ArrayList<Denuncia> denuncias;
    private ArrayList<OrdenComposicion> ordenes;
    private ArrayList<EquipoControl> equipos;

    public GestionSemaforosService() {
        this.semaforos = new ArrayList<>();
        this.personas = new ArrayList<>();
        this.denuncias = new ArrayList<>();
        this.ordenes = new ArrayList<>();
        this.equipos = new ArrayList<>();
    }

    public Semaforo registrarSemaforo(int nro, boolean estado, String ubicacion, String tipoCorriente) {
        ArrayList<Luz> luces = new ArrayList<>();
        luces.add(new Luz("001", "Coradir", "Smart LED", "Rojo"));
        luces.add(new Luz("002", "Coradir", "Smart LED", "Amarillo"));
        luces.add(new Luz("003", "Coradir", "Basic LED", "Verde"));
        Semaforo s = new Semaforo(nro, estado, ubicacion, tipoCorriente, luces);
        semaforos.add(s);
        return s;
    }

    public void agregarSemaforo(Semaforo s) {
        semaforos.add(s);
    }

    public Persona buscarDenunciante(String mail) {
        for (Persona p : personas) {
            if (p.getMail().equalsIgnoreCase(mail)) {
                return p;
            }
        }
        return null;
    }

    public Persona registrarPersona(String nombre, String mail) {
        Persona p = new Persona(nombre, mail);
        personas.add(p);
        return p;
    }

    public Semaforo verificarSemaforo(int nro) {
        for (Semaforo s : semaforos) {
            if (s.getNro() == nro) {
                return s;
            }
        }
        return null;
    }

    public Denuncia generarDenuncia(Persona persona, Semaforo semaforo, int codD, LocalDate fecha, String calleX, String calleY, String problema, String prioridad) {
        Denuncia d = new Denuncia(codD, fecha, calleX, calleY, problema, prioridad, persona, semaforo);
        denuncias.add(d);
        persona.agregarDenuncia(d);
        semaforo.agregarDenuncia(d);
        return d;
    }

    public Denuncia buscarDenuncia(int codD) {
        for (Denuncia d : denuncias) {
            if (d.getCodD() == codD) {
                return d;
            }
        }
        return null;
    }

    public OrdenComposicion elaborarOrden(Denuncia denuncia, LocalDate fechaProg, String detalle) {
        OrdenComposicion o = new OrdenComposicion(ordenes.size() + 1, fechaProg, detalle, denuncia);
        ordenes.add(o);
        denuncia.setOrdenComposicion(o);
        return o;
    }

    public void asignarOrden(Denuncia denuncia, OrdenComposicion nuevaOrden)throws OrdenYaAsignadaException {
        if (denuncia.tieneOrden()) {
            throw new OrdenYaAsignadaException("La denuncia " + denuncia.getCodD() + " ya tiene una orden asignada.");
        }
        denuncia.setOrdenComposicion(nuevaOrden);
    }

    public void asignarEquipo(OrdenComposicion orden, EquipoControl equipo) {
        orden.setEquipoControl(equipo);
        equipos.add(equipo);
    }

    public void registrarReparacion(OrdenComposicion orden, LocalDate fechaEfect) {
        orden.setFechaReparacionEfect(fechaEfect);
        if (orden.getEquipoControl() != null) {
            orden.getEquipoControl().liberarEquipo();
        }
    }

    public void notificarDenunciante(Denuncia denuncia) {
        System.out.println("Mail enviado a: " + denuncia.getDenunciante().getMail());
    }

    public ArrayList<Semaforo> semaforosDescompuestos() {
        ArrayList<Semaforo> resultado = new ArrayList<>();
        for (Semaforo s : semaforos) {
            if (!s.isEstado()) {
                resultado.add(s);
            }
        }
        return resultado;
    }

    public ArrayList<Denuncia> denunciasDelDenunciante(Persona persona) {
        return persona.getDenuncias();
    }

    public ArrayList<Denuncia> denunciasSinComponer() {
        ArrayList<Denuncia> resultado = new ArrayList<>();
        for (Denuncia d : denuncias) {
            if (!d.tieneOrden()) {
                resultado.add(d);
            }
        }
        return resultado;
    }

    public ArrayList<EquipoControl> informeEquiposLibres() {
        ArrayList<EquipoControl> resultado = new ArrayList<>();
        for (EquipoControl e : equipos) {
            if (e.getEstado().equals("libre")) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    public ArrayList<OrdenComposicion> ordenesPorEquipo(EquipoControl equipo) {
        ArrayList<OrdenComposicion> resultado = new ArrayList<>();
        for (OrdenComposicion o : ordenes) {
            if (o.getEquipoControl() != null && o.getEquipoControl().equals(equipo)) {
                resultado.add(o);
            }
        }
        return resultado;
    }

    public int cantDenunciasSemaforo(Semaforo semaforo) {
        return semaforo.cantidadReparaciones();
    }
}
