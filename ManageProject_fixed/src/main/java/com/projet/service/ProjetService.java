package com.projet.service;

import com.projet.classes.Projet;
import com.projet.classes.Tache;
import com.projet.dao.IDao;
import com.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.projet.util.HibernateUtil.sessionFactory;

@Service
public class ProjetService implements IDao<Projet> {

    public HibernateUtil sessionFactory;

    public Session getSession() {
        return sessionFactory.getSession();
    }

    @Override
    public boolean save(Projet entity) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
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
    public boolean update(Projet entity) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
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
    public boolean delete(Projet entity) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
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
    public Projet findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Projet.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<Projet> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Projet", Projet.class).list();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }

    public List<Tache> getTachesPlanifieesByProjet(int projetId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Tache t WHERE t.projet.id = :projetId AND t.dateFin IS NOT NULL";
            return session.createQuery(hql, Tache.class)
                    .setParameter("projetId", projetId)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }

    public List<Tache> getTachesRealiseesWithDates(int projetId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Tache t WHERE t.projet.id = :projetId AND t.dateDebut IS NOT NULL AND t.dateFin IS NOT NULL";
            return session.createQuery(hql, Tache.class)
                    .setParameter("projetId", projetId)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }

    public String afficherProjetAvecTaches(int projetId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Projet projet = session.get(Projet.class, projetId);
            if (projet == null) return "Projet non trouvé";

            StringBuilder result = new StringBuilder();
            result.append("Projet : ").append(projet.getId())
                    .append("\tNom : ").append(projet.getNom())
                    .append("\tDate début : ").append(projet.getDateDebut())
                    .append("\nListe des tâches :\n");

            List<Tache> taches = projet.getTaches();
            for (Tache tache : taches) {
                result.append(tache.getId()).append("\t")
                        .append(tache.getNom()).append("\t")
                        .append(tache.getDateDebut()).append("\t")
                        .append(tache.getDateFin()).append("\n");
            }
            return result.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "Erreur lors de l'affichage du projet";
        }
    }
}
