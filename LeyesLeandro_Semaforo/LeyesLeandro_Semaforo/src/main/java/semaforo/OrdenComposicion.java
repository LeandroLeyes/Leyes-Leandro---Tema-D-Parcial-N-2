package semaforo;

import java.time.LocalDate;

/**
 *
 * @author Leandro
 */
public class OrdenComposicion {

    private int nroOrden;
    private LocalDate fechaReparacionProg;
    private LocalDate fechaReparacionEfect;
    private String detalle;
    private Denuncia denuncia;
    private EquipoControl equipoControl;

    public OrdenComposicion(int nroOrden, LocalDate fechaProg, String detalle, Denuncia denuncia) {
        this.nroOrden = nroOrden;
        this.fechaReparacionProg = fechaProg;
        this.fechaReparacionEfect = null;
        this.detalle = detalle;
        this.denuncia = denuncia;
        this.equipoControl = null;
    }

    public int getNroOrden() {
        return nroOrden;
    }

    public LocalDate getFechaReparacionProg() {
        return fechaReparacionProg;
    }

    public LocalDate getFechaReparacionEfect() {
        return fechaReparacionEfect;
    }

    public void setFechaReparacionEfect(LocalDate f) {
        this.fechaReparacionEfect = f;
    }

    public String getDetalle() {
        return detalle;
    }

    public Denuncia getDenuncia() {
        return denuncia;
    }

    public EquipoControl getEquipoControl() {
        return equipoControl;
    }

    public void setEquipoControl(EquipoControl e) {
        this.equipoControl = e;
    }

    public boolean tieneEquipo() {
        return equipoControl != null;
    }

    public void imprimir() {
        System.out.println("=== Orden de Composicion Nro: " + nroOrden + " ===");
        System.out.println("Fecha programada: " + fechaReparacionProg);

        String fechaEfectiva;
        if (fechaReparacionEfect != null) {
            fechaEfectiva = fechaReparacionEfect.toString();
        } else {
            fechaEfectiva = "Pendiente";
        }

        System.out.println("Fecha efectiva: " + fechaEfectiva);
        System.out.println("Detalle: " + detalle);
        System.out.println("Denuncia codD: " + denuncia.getCodD());
    }
}
