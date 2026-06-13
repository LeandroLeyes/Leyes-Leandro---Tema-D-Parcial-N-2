package semaforo;

import java.util.ArrayList;

/**
 *
 * @author Leandro
 */
public class Persona {

    private String nombre;
    private String mail;
    private ArrayList<Denuncia> denuncias;

    public Persona(String nombre, String mail) {
        this.nombre = nombre;
        this.mail = mail;
        this.denuncias = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public String getMail() {
        return mail;
    }

    public ArrayList<Denuncia> getDenuncias() {
        return denuncias;
    }

    public void agregarDenuncia(Denuncia denuncia) {
        denuncias.add(denuncia);
    }
}
