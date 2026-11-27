
package parcial2;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;


public class PlataformaViral <T extends CSVSerializable & Serializable & Comparable<? super T>>
    implements Administrable<T>, Persistible<T>, Iterable<T> {
    private final List<T>();

    public PlataformaViral() {
    }

    @Override
    public void agregar(T elemeno) {
      if (elementos.contains(elemento)) {
          throw new ElementoDuplicadoException("Elemento duplicado: " + elemento)
                  }
      elementos.add(elemento); 
    }
    
    @Override
    public void agregarTodos(List<? extends T> nuevos) {
        for (T elemento : nuevos) {
            agregar(elemento);
        }
    }
    
    @Override
    public int cantidad() {
        return elementos.size();
    }
    @Override public List<T> obtenerTodos() {
        return new ArrayList <>(elementos);
    }
    
    @Override
    public List<T> filtrar(Predicate<? super T> criterio) {
        List<T> resultado = new ArrayList<>();
        for(T elemento : elementos) {
            if (criterio.test(elemento)) {
                resultado.add(elemento);
            }
        }
        return resultado;
    }
    
    @Override
    public int contar(Predicate<? super T> criterio) {
        int contador = 0;
        for (T elemento : elementos) {
            if (criterio.test(elemento)) {
                
            }
        }
        return contador;
    }