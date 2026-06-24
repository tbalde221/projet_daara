package sn.l2gl.tbalde.daara.model.dao;

import java.util.List;
import java.util.Optional;

import org.hibernate.Session;
import org.hibernate.Transaction;

import sn.l2gl.tbalde.daara.model.models.Talibe;

public class TalibeDao implements IDao<Talibe, String> {

    private Session session;

    public TalibeDao(Session session) {
        this.session = session;
    }

    @Override
    public Talibe inserer(Talibe entity) {
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.persist(entity);
            tx.commit();
            return entity;
        } catch (Exception e) {
            if (tx != null)
                tx.rollback();
            throw new RuntimeException("Erreur insertion Talibe", e);
        }
    }

    @Override
    public Optional<Talibe> trouver(String id) {
        try {
            return Optional.ofNullable(session.find(Talibe.class, id));
        } catch (Exception e) {
            throw new RuntimeException("Erreur recherche Talibe", e);
        }
    }

    @Override
    public List<Talibe> listerTous() {
        try {
            return session.createQuery("FROM Talibe", Talibe.class).getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Erreur liste Talibe", e);
        }
    }

    @Override
    public Optional<Talibe> modifier(Talibe entity) {
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.merge(entity);
            tx.commit();
            return Optional.of(entity);
        } catch (Exception e) {
            if (tx != null)
                tx.rollback();
            throw new RuntimeException("Erreur modification Talibe", e);
        }
    }

    @Override
    public boolean supprimer(String id) {
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            Talibe entity = session.find(Talibe.class, id);

            if (entity == null)
                return false;

            session.remove(entity);
            tx.commit();
            return true;

        } catch (Exception e) {
            if (tx != null)
                tx.rollback();
            throw new RuntimeException("Erreur suppression Talibe", e);
        }
    }
}