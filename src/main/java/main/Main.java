package main;

import dao.ArticleDao;
import entity.Article;

import java.util.List;

/**
 * Point d'entrée de l'application.
 * Démontre les quatre opérations CRUD via JPA/Hibernate.
 */
public class Main {

    public static void main(String[] args) {

        ArticleDao articleDAO = new ArticleDao();

        // ── 1. CREATE : Ajouter des articles ─────────────────────────────────
        System.out.println("\n===== CREATE =====");

        Article a1 = new Article("Laptop Dell XPS 13", "Dell", 12999.99);
        Article a2 = new Article("Clavier mécanique", "Logitech", 799.00);
        Article a3 = new Article("Souris sans fil",    "HP",      299.50);

        articleDAO.save(a1);
        articleDAO.save(a2);
        articleDAO.save(a3);

        // ── 2. READ : Lire tous les articles ─────────────────────────────────
        System.out.println("\n===== READ (tous les articles) =====");

        List<Article> articles = articleDAO.getAll();
        articles.forEach(art ->
            System.out.printf("  [%d] %-30s | %-12s | %.2f MAD%n",
                art.getIdArticle(), art.getDescription(),
                art.getBrand(), art.getPrice())
        );

        // ── 3. UPDATE : Modifier le premier article trouvé ───────────────────
        System.out.println("\n===== UPDATE =====");

        if (!articles.isEmpty()) {
            Article toUpdate = articles.get(0);
            System.out.println("Avant : " + toUpdate);
            toUpdate.setPrice(toUpdate.getPrice() * 0.9);  // -10 %
            toUpdate.setDescription(toUpdate.getDescription() + " [PROMO]");
            articleDAO.update(toUpdate);
            System.out.println("Après : " + articleDAO.findById(toUpdate.getIdArticle()));
        }

        // ── 4. DELETE : Supprimer le dernier article ──────────────────────────
        System.out.println("\n===== DELETE =====");

        if (articles.size() > 1) {
            int lastId = articles.get(articles.size() - 1).getIdArticle();
            articleDAO.delete(lastId);
        }

        // ── 5. READ final : Vérification ──────────────────────────────────────
        System.out.println("\n===== READ final (après modifications) =====");
        articleDAO.getAll().forEach(System.out::println);

        // Libérer les ressources
        articleDAO.close();
        System.out.println("\n✔ Programme terminé.");
    }
}