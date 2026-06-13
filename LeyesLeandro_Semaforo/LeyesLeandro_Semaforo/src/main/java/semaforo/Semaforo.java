package semaforo;

import java.util.ArrayList;

/**
 *
 * @author Leandro
 */
public class Semaforo {

    private int nro;
    private boolean estado;
    private String ubicacion;
    private String tipoCorriente;
    private ArrayList<Luz> luces;
    private ArrayList<Denuncia> denuncias;

    public Semaforo(int nro, boolean estado, String ubicacion, String tipoCorriente, ArrayList<Luz> luces) {
        this.nro = nro;
        this.estado = estado;
        this.ubicacion = ubicacion;
        this.tipoCorriente = tipoCorriente;
        this.luces = luces;
        this.denuncias = new ArrayList<>();
    }

    public int getNro() {
        return nro;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public String getTipoCorriente() {
        return tipoCorriente;
    }

    public ArrayList<Luz> getLuces() {
        return luces;
    }

    public ArrayList<Denuncia> getDenuncias() {
        return denuncias;
    }

    public int cantidadReparaciones() {
        return denuncias.size();
    }

    public void agregarDenuncia(Denuncia denuncia) {
        denuncias.add(denuncia);
    }
}
