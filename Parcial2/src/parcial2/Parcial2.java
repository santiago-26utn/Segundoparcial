
package parcial2;
import  config.AppConfig;
import exceptions.ElementoDuplicadoException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;



public class Parcial2 {

    
    public static void main(String[] args) {
    
        try {
            PlataformaViral<Publicacion> plataforma = new PlataformaViral<>();
            List<Publicacion> publicacionesDemo = new ArrayList<>();
            ServicioPublicaciones.cargarPublicacionesDePrueba(publicacionesDemo);
            plataforma.agregarTodos(publicacionesDemo);
            System.out.println("PUBLICACIONES CARGADAS:");
            for (Publicacion p : plataforma) {
            System.out.println(p);
            }
            // 1. Publicaciones activas
            System.out.println("\nPUBLICACIONES ACTIVAS:");
            plataforma.filtrar(p ->
            p.getEstado() == EstadoPublicacion.ACTIVA)
            .forEach(p ->
            System.out.println(p));
             // 2. Publicaciones con al menos 20000 reproducciones
            // y una interaccion mayor o igual al 15%
            System.out.println("\nPUBLICACIONES VIRALES:");
            plataforma.filtrar(p ->
            (p.getTipo() == TipoPublicacion.HUMOR
                    || getTipo() ==
             TipoPublicacion.ANIMALES)
                    && p.getEstado() !=
             EstadoPublicacion.DENUNCIADA)
                                    
                .forEach(P ->
             System.out.println(p));
        }
    }
}
