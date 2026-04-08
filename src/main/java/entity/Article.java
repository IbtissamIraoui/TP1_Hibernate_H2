package entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entité JPA mappée sur la table T_Articles de la base de données.
 */
@Entity
@Table(name = "T_Articles")
public class Article {

    // Clé primaire auto-incrémentée
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idArticle;

    // Colonne non nulle
    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private String brand;

    // Colonne dont le nom en base diffère du nom de l'attribut Java
    @Column(name = "UnitaryPrice", nullable = false)
    private double price;

    // ── Constructeurs ────────────────────────────────────────────────────────

    /** Constructeur sans argument requis par JPA. */
    public Article() {
        super();
    }

    /** Constructeur pratique pour créer rapidement un article. */
    public Article(String description, String brand, double price) {
        this.description = description;
        this.brand        = brand;
        this.price        = price;
    }

    // ── Getters & Setters ────────────────────────────────────────────────────

    public int getIdArticle() {
        return idArticle;
    }

    public void setIdArticle(int idArticle) {
        this.idArticle = idArticle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // ── toString ─────────────────────────────────────────────────────────────

    @Override
    public String toString() {
        return "Article{" +
               "id="          + idArticle    +
               ", desc='"     + description  + '\'' +
               ", brand='"    + brand        + '\'' +
               ", price="     + price        +
               '}';
    }
}