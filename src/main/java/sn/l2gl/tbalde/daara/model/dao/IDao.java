package sn.l2gl.tbalde.daara.model.dao;

import java.util.List;
import java.util.Optional;

public interface IDao<T, ID> {
    T inserer(T entity);

    Optional<T> trouver(ID id);

    List<T> listerTous();

    Optional<T> modifier(T entity);

    boolean supprimer(ID id);

}
