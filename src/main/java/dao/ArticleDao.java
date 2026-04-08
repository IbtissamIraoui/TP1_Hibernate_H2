package dao;

import entity.Article;
import jakarta.persistence.*;

import java.util.List;

/**
 * Couche d'accès aux données (DAO) pour l'entité Article.
 * Implémente les quatre opérations CRUD via JPA/Hibernate.
 */
public class ArticleDao {

    // Factory partagée — coûteuse à créer, on l'initialise une seule fois
    private EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("exemple");

    // ─────────────────────────────────────────────────────────────────────────
    // CREATE
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Persiste un nouvel article en base de données.
     */
    public void save(Article art) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.persist(art);          // INSERT INTO T_Articles ...
            transaction.commit();
            System.out.println("✔ Article sauvegardé : " + art);
        } catch (Exception e) {
            if (transaction.isActive()) transaction.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // READ
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Retourne tous les articles présents en base.
     */
    public List<Article> getAll() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT a FROM Article a", Article.class)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Recherche un article par son identifiant.
     * Retourne null si l'article n'existe pas.
     */
    public Article findById(int id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Article.class, id);   // SELECT ... WHERE id = ?
        } finally {
            em.close();
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // UPDATE
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Met à jour un article existant en base.
     */
    public void update(Article art) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.merge(art);            // UPDATE T_Articles SET ... WHERE id = ?
            transaction.commit();
            System.out.println("✔ Article mis à jour : " + art);
        } catch (Exception e) {
            if (transaction.isActive()) transaction.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // DELETE
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Supprime l'article identifié par son id.
     */
    public void delete(int id) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            Article art = em.find(Article.class, id);
            if (art != null) {
                em.remove(art);       // DELETE FROM T_Articles WHERE id = ?
                System.out.println("✔ Article supprimé (id=" + id + ")");
            } else {
                System.out.println("⚠ Article introuvable (id=" + id + ")");
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction.isActive()) transaction.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Libération des ressources
    // ─────────────────────────────────────────────────────────────────────────

    /** Ferme la factory en fin d'utilisation. */
    public void close() {
        if (emf != null && emf.isOpen()) emf.close();
    }
}