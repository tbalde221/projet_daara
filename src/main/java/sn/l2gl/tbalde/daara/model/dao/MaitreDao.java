package sn.l2gl.tbalde.daara.model.dao;

import java.util.List;
import java.util.Optional;

import org.hibernate.Session;
import org.hibernate.Transaction;

import sn.l2gl.tbalde.daara.exception.MaitreDejaExistantException;
import sn.l2gl.tbalde.daara.exception.MaitreIntrouvableException;
import sn.l2gl.tbalde.daara.model.models.Maitre;

public class MaitreDao implements IDao<Maitre, String> {
    private Session session;

    public MaitreDao(Session session) {
        this.session = session;
    }

    @Override
    public Maitre inserer(Maitre entity) {
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.persist(entity);
            tx.commit();
            return entity;
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw new MaitreDejaExistantException(entity.getMatricule());
        }

    }

    @Override
    public Optional<Maitre> trouver(String id) {

        try {

            Maitre entity = session.find(Maitre.class, id);

            return Optional.ofNullable(entity);

        } catch (Exception e) {
            throw new MaitreIntrouvableException(id);
        }
    }

    @Override
    public List<Maitre> listerTous() {
        try {
            List<Maitre> maitres = session.createQuery("FROM Maitre", Maitre.class).getResultList();
            return maitres;
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la recherche dans Maitre", e);
        }
    }

    @Override
    public Optional<Maitre> modifier(Maitre entity) {
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.merge(entity);
            tx.commit();
            return Optional.ofNullable(entity);
        } catch (Exception e) {
            throw new MaitreIntrouvableException(entity.getMatricule());
        }
    }

    @Override
    public boolean supprimer(String id) {
        Transaction tx = null;

        try {

            tx = session.beginTransaction();

            Maitre entity = session.find(Maitre.class, id);

            if (entity != null) {
                session.remove(entity);
            }

            tx.commit();
            return true;
        } catch (Exception e) {

            if (tx != null)
                tx.rollback();

            throw new MaitreIntrouvableException(id);
        }
    }

    public List<Maitre> findByName(String name) {

        try {

            return session.createQuery(
                    "FROM Maitre WHERE LOWER(nomComplet) LIKE LOWER(:nom)",
                    Maitre.class)
                    .setParameter("nom", "%" + name + "%")
                    .getResultList();

        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la recherche du Maitre", e);
        }
    }

}
