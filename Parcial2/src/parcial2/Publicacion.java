
package parcial2;
import java.io.Serializable;
import java.util.Objects;


public class Publicacion implements Comparable<Publicacion>, Serializable, CSVSerializable {
    private static final long serialVersionUID = 1L;
    private static final String CSV_HEADER = "id, titulo, autore, reproducciones,l¿ likes, tipo, estado";
    
    private final int id;
    private String titulo;
    private String autor;
    private int reproducciones;
    private int likes;
    private TipoPublicacion tipo;
    private EstadoPublicacion estado;

    public Publicacion(int id, String titulo, String autor, int reproducciones, int likes, TipoPublicacion tipo, EstadoPublicacion estado) {
        this.id = id;
        setTitulo(titulo);
        setAutor(autor);
        setReproducciones(reproducciones);
        setLikes(likes);
        setTipo(tipo);
        setEstado(estado);
    }
    
    public int getId() {
        return id;
    }
    public String getTitulo() {
        return titulo;
    }
    public String getAutor() {
        return autor;
    }
    public int getReproducciones() {
        return reproducciones;
    }
    public int getLikes() {
        return likes;
    }
    public TipoPublicacion getTipo() {
        return tipo;
    }
    public EstadoPublicacion getEstado() {
        return estado;
    }
    public void setTitulo(String tirulo) {
        this.titulo = titulo;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }
}
