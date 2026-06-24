package sn.l2gl.tbalde.daara.model.dao;

import java.util.List;
import java.util.Optional;

import org.hibernate.Session;
import org.hibernate.Transaction;

import sn.l2gl.tbalde.daara.model.models.Classe;

public class ClasseDao implements IDao<Classe, String> {

    private Session session;

    public ClasseDao(Session session) {
        this.session = session;
    }

    @Override
    public Classe inserer(Classe entity) {
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.persist(entity);
            tx.commit();
            return entity;
        } catch (Exception e) {
            if (tx != null)
                tx.rollback();
            throw new RuntimeException("Erreur insertion Classe", e);
        }
    }

    @Override
    public Optional<Classe> trouver(String id) {
        try {
            return Optional.ofNullable(session.find(Classe.class, id));
        } catch (Exception e) {
            throw new RuntimeException("Erreur recherche Classe", e);
        }
    }

    @Override
    public List<Classe> listerTous() {
        try {
            return session.createQuery("FROM Classe", Classe.class).getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Erreur liste Classe", e);
        }
    }

    @Override
    public Optional<Classe> modifier(Classe entity) {
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.merge(entity);
            tx.commit();
            return Optional.of(entity);
        } catch (Exception e) {
            if (tx != null)
                tx.rollback();
            throw new RuntimeException("Erreur modification Classe", e);
        }
    }

    @Override
    public boolean supprimer(String id) {
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            Classe entity = session.find(Classe.class, id);

            if (entity == null)
                return false;

            session.remove(entity);
            tx.commit();
            return true;

        } catch (Exception e) {
            if (tx != null)
                tx.rollback();
            throw new RuntimeException("Erreur suppression Classe", e);
        }
    }
}