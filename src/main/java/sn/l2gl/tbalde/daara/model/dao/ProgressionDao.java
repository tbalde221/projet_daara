package sn.l2gl.tbalde.daara.model.dao;

import java.util.List;
import java.util.Optional;

import org.hibernate.Session;
import org.hibernate.Transaction;

import sn.l2gl.tbalde.daara.exception.ProgressionIntrouvableException;
import sn.l2gl.tbalde.daara.model.models.Progression;

public class ProgressionDao implements IDao<Progression, Long> {

    private Session session;

    public ProgressionDao(Session session) {
        this.session = session;
    }

    @Override
    public Progression inserer(Progression entity) {
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.persist(entity);
            tx.commit();
            return entity;
        } catch (Exception e) {
            if (tx != null)
                tx.rollback();
            throw new RuntimeException("Erreur insertion Progression", e);
        }
    }

    @Override
    public Optional<Progression> trouver(Long id) {
        try {
            return Optional.ofNullable(session.find(Progression.class, id));
        } catch (Exception e) {
            throw new ProgressionIntrouvableException(id);
        }
    }

    @Override
    public List<Progression> listerTous() {
        try {
            return session.createQuery("FROM Progression", Progression.class).getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Erreur liste Progression", e);
        }
    }

    @Override
    public Optional<Progression> modifier(Progression entity) {
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.merge(entity);
            tx.commit();
            return Optional.of(entity);
        } catch (Exception e) {
            if (tx != null)
                tx.rollback();
            throw new RuntimeException("Erreur modification Progression", e);
        }
    }

    @Override
    public boolean supprimer(Long id) {
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            Progression entity = session.find(Progression.class, id);

            if (entity == null)
                return false;

            session.remove(entity);
            tx.commit();
            return true;

        } catch (Exception e) {
            if (tx != null)
                tx.rollback();
            throw new ProgressionIntrouvableException(id);
        }
    }
}