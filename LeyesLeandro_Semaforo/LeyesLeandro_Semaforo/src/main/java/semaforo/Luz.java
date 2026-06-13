package semaforo;

/**
 *
 * @author Leandro
 */
public class Luz {

    private String nroSerie;
    private String empresaFabricadora;
    private String tipo;
    private String color;

    public Luz(String nroSerie, String empresaFabricadora, String tipo, String color) {
        this.nroSerie = nroSerie;
        this.empresaFabricadora = empresaFabricadora;
        this.tipo = tipo;
        this.color = color;
    }

    public String getNroSerie() {
        return nroSerie;
    }

    public String getEmpresaFabricadora() {
        return empresaFabricadora;
    }

    public String getTipo() {
        return tipo;
    }

    public String getColor() {
        return color;
    }
}
