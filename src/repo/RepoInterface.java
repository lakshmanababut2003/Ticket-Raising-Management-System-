package repo;
import java.util.List;


public interface RepoInterface<T> {

    T add(T obj);
    T update(T obj);
    List<T> getAll();

    default T getById(int id){
        throw new UnsupportedOperationException();
    }

    default T getById(String id){
        throw new UnsupportedOperationException();
    }
    
}
