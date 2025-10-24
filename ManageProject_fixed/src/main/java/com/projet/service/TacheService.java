package com.projet.service;

import com.projet.classes.Tache;
import com.projet.dao.IDao;
import com.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class TacheService implements IDao<Tache> {

    public HibernateUtil sessionFactory;

    // Retourne une session Hibernate ouverte
    public Session getSession() {
        return HibernateUtil.getSessionFactory().openSession();
    }

    @Override
    public boolean save(Tache entity) {
        Transaction tx = null;
        try (Session session = getSession()) {
            tx = session.beginTransaction();
            session.save(entity);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Tache entity) {
        Transaction tx = null;
        try (Session session = getSession()) {
            tx = session.beginTransaction();
            session.update(entity);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(Tache entity) {
        Transaction tx = null;
        try (Session session = getSession()) {
            tx = session.beginTransaction();
            session.delete(entity);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Tache findById(int id) {
        try (Session session = getSession()) {
            return session.get(Tache.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<Tache> findAll() {
        try (Session session = getSession()) {
            return session.createQuery("FROM Tache", Tache.class).list();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }

    public List<Tache> getTachesRealiseesEntreDates() {
        try (Session session = getSession()) {
            String hql = "FROM Tache t WHERE t.dateDebut IS NOT NULL AND t.dateFin IS NOT NULL";
            return session.createQuery(hql, Tache.class).list();
        }
    }

    public List<Tache> getTachesPrixSuperieur1000() {
        try (Session session = getSession()) {
            String hql = "FROM Tache t WHERE t.prix > 1000";
            return session.createQuery(hql, Tache.class).list();
        }
    }
}
