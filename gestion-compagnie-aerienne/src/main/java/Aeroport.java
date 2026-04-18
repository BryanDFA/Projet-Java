import java.util.ArrayList;
import java.util.List;

/**
 * CLASSE : Aeroport
 * Représente un aéroport (départ ou arrivée d'un vol).
 * Un vol peut avoir jusqu'à 1 aéroport de départ et 1 d'arrivée.
 */
public class Aeroport {

    // ===================== ATTRIBUTS =====================
    private String nom;          // Nom de l'aéroport (ex: "Charles de Gaulle")
    private String ville;        // Ville où se trouve l'aéroport (ex: "Paris")
    private String description;  // Infos complémentaires (ex: "Terminal 2E")

    // Liste des vols qui partent ou arrivent à cet aéroport
    private List<Vol> vols;

    // ===================== LISTE STATIQUE =====================
    private static List<Aeroport> tousLesAeroports = new ArrayList<>();

    // ===================== CONSTRUCTEUR =====================
    public Aeroport(String nom, String ville, String description) {
        this.nom = nom;
        this.ville = ville;
        this.description = description;
        this.vols = new ArrayList<>();
    }

    // ===================== MÉTHODES DU DIAGRAMME =====================

    /**
     * Associe un vol à cet aéroport.
     */
    public void affecterVol(Vol vol) {
        if (vol == null) {
            System.out.println("Erreur : vol null.");
            return;
        }
        vols.add(vol);
        System.out.println("Vol " + vol.getNumeroVol() + " associé à l'aéroport " + nom);
    }

    /**
     * Affiche les informations de l'aéroport.
     */
    public void afficherInfosAeroport() {
        System.out.println("--- Aéroport: " + nom + " | Ville: " + ville + " | " + description + " ---");
        System.out.println("Nombre de vols associés : " + vols.size());
    }

    // ===================== MÉTHODES CRUD =====================

    /**
     * AJOUTER : Enregistre cet aéroport.
     */
    public void ajouterAeroport() {
        for (Aeroport a : tousLesAeroports) {
            if (a.getNom().equalsIgnoreCase(this.nom) && a.getVille().equalsIgnoreCase(this.ville)) {
                System.out.println("Cet aéroport existe déjà.");
                return;
            }
        }
        tousLesAeroports.add(this);
        System.out.println("Aéroport ajouté : " + nom + " (" + ville + ")");
    }

    /**
     * CHERCHER : Trouve un aéroport par son nom.
     */
    public static Aeroport chercherAeroport(String nom) {
        for (Aeroport a : tousLesAeroports) {
            if (a.getNom().equalsIgnoreCase(nom)) {
                return a;
            }
        }
        System.out.println("Aéroport '" + nom + "' introuvable.");
        return null;
    }

    /**
     * MODIFIER : Met à jour la description de l'aéroport.
     */
    public static void modifierDescription(String nom, String nouvelleDescription) {
        Aeroport a = chercherAeroport(nom);
        if (a != null) {
            a.setDescription(nouvelleDescription);
            System.out.println("Description de " + nom + " mise à jour.");
        }
    }

    /**
     * SUPPRIMER : Retire un aéroport de la liste.
     */
    public static void supprimerAeroport(String nom) {
        Aeroport a = chercherAeroport(nom);
        if (a != null) {
            tousLesAeroports.remove(a);
            System.out.println("Aéroport " + nom + " supprimé.");
        }
    }

    /**
     * LISTER : Affiche tous les aéroports.
     */
    public static void listerTousLesAeroports() {
        System.out.println("\n=== Liste des aéroports ===");
        if (tousLesAeroports.isEmpty()) {
            System.out.println("Aucun aéroport.");
        } else {
            for (Aeroport a : tousLesAeroports) {
                a.afficherInfosAeroport();
            }
        }
    }

    // ===================== GETTERS ET SETTERS =====================
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<Vol> getVols() { return vols; }

    public static List<Aeroport> getTousLesAeroports() { return tousLesAeroports; }
}
