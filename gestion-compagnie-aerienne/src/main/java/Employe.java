import java.util.ArrayList;
import java.util.List;

/**
 * CLASSE : Employe
 * Hérite de Personne (extends Personne).
 * Un employé est une personne qui travaille pour la compagnie aérienne.
 * Pilote et PersonnelCabine héritent eux-mêmes d'Employe.
 */
public abstract class Employe extends Personne {

    // ===================== ATTRIBUTS =====================
    private int numeroEmploye;       // Numéro interne de l'employé
    private String dateEmbauche;     // Date à laquelle l'employé a été recruté

    // ===================== LISTE STATIQUE (comme une mini base de données) =====================
    // "static" signifie que cette liste est partagée par TOUTES les instances d'Employe.
    // Elle sert à stocker tous les employés créés (CRUD).
    private static List<Employe> tousLesEmployes = new ArrayList<>();

    // ===================== CONSTRUCTEUR =====================
    public Employe(int identifiant, String nom, String adresse, String contact,
                   int numeroEmploye, String dateEmbauche) {
        // On appelle le constructeur de Personne avec "super"
        super(identifiant, nom, adresse, contact);
        this.numeroEmploye = numeroEmploye;
        this.dateEmbauche = dateEmbauche;
    }

    // ===================== MÉTHODES DU DIAGRAMME =====================

    /**
     * Retourne le rôle de l'employé (Pilote, Personnel Cabine, etc.).
     * "abstract" car chaque sous-classe définit son propre rôle.
     */
    public abstract String obtenirRole();

    /**
     * Implémentation de obtenirInfos() héritée de Personne.
     * Affiche les infos générales + infos spécifiques à l'employé.
     */
    @Override
    public void obtenirInfos() {
        System.out.println("=== Informations Employé ===");
        System.out.println(afficherInfosBase());
        System.out.println("N° Employé: " + numeroEmploye
                + " | Date embauche: " + dateEmbauche
                + " | Rôle: " + obtenirRole());
    }

    // ===================== MÉTHODES CRUD (gestion des employés) =====================

    /**
     * AJOUTER : Ajoute cet employé dans la liste globale.
     */
    public void ajouterEmploye() {
        // On vérifie qu'il n'existe pas déjà (grâce au numéro employé)
        for (Employe e : tousLesEmployes) {
            if (e.getNumeroEmploye() == this.numeroEmploye) {
                System.out.println("Erreur : un employé avec le numéro " + numeroEmploye + " existe déjà.");
                return;
            }
        }
        tousLesEmployes.add(this);
        System.out.println("Employé ajouté : " + getNom());
    }

    /**
     * CHERCHER : Recherche un employé par son numéro dans la liste globale.
     * Retourne l'employé trouvé, ou null si introuvable.
     */
    public static Employe chercherEmploye(int numeroEmploye) {
        for (Employe e : tousLesEmployes) {
            if (e.getNumeroEmploye() == numeroEmploye) {
                return e;
            }
        }
        System.out.println("Employé n°" + numeroEmploye + " introuvable.");
        return null;
    }

    /**
     * MODIFIER : Modifie la date d'embauche d'un employé.
     */
    public static void modifierDateEmbauche(int numeroEmploye, String nouvelleDateEmbauche) {
        Employe e = chercherEmploye(numeroEmploye);
        if (e != null) {
            e.setDateEmbauche(nouvelleDateEmbauche);
            System.out.println("Date d'embauche mise à jour pour " + e.getNom());
        }
    }

    /**
     * SUPPRIMER : Supprime un employé de la liste globale par son numéro.
     */
    public static void supprimerEmploye(int numeroEmploye) {
        Employe e = chercherEmploye(numeroEmploye);
        if (e != null) {
            tousLesEmployes.remove(e);
            System.out.println("Employé " + e.getNom() + " supprimé.");
        }
    }

    /**
     * LISTER : Affiche tous les employés enregistrés.
     */
    public static void listerTousLesEmployes() {
        System.out.println("\n=== Liste de tous les employés ===");
        if (tousLesEmployes.isEmpty()) {
            System.out.println("Aucun employé enregistré.");
        } else {
            for (Employe e : tousLesEmployes) {
                e.obtenirInfos();
            }
        }
    }

    // ===================== GETTERS ET SETTERS =====================
    public int getNumeroEmploye() { return numeroEmploye; }
    public void setNumeroEmploye(int numeroEmploye) { this.numeroEmploye = numeroEmploye; }

    public String getDateEmbauche() { return dateEmbauche; }
    public void setDateEmbauche(String dateEmbauche) { this.dateEmbauche = dateEmbauche; }

    public static List<Employe> getTousLesEmployes() { return tousLesEmployes; }
}
