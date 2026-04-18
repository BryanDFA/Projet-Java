import java.util.ArrayList;
import java.util.List;

/**
 * CLASSE : Avion
 * Représente un avion de la flotte de la compagnie.
 * Un avion est affecté à un vol à la fois.
 *
 * Composition : un Avion appartient à la compagnie (il ne peut pas
 * exister sans elle dans un vrai système), mais ici on le simplifie.
 */
public class Avion {

    // ===================== ATTRIBUTS =====================
    private String immatriculation;  // Numéro d'identification unique de l'avion (ex: "F-GKXA")
    private String modele;           // Modèle de l'avion (ex: "Airbus A320")
    private int capacite;            // Nombre maximum de passagers

    // L'avion peut être affecté à un vol (ou null si disponible)
    private Vol volAffecte;

    // ===================== LISTE STATIQUE =====================
    private static List<Avion> tousLesAvions = new ArrayList<>();

    // ===================== CONSTRUCTEUR =====================
    public Avion(String immatriculation, String modele, int capacite) {
        this.immatriculation = immatriculation;
        this.modele = modele;
        this.capacite = capacite;
        this.volAffecte = null; // Disponible au départ
    }

    // ===================== MÉTHODES DU DIAGRAMME =====================

    /**
     * Affecte cet avion à un vol.
     * Vérifie d'abord que l'avion est disponible.
     */
    public void affecterVol(Vol vol) {
        if (vol == null) {
            System.out.println("Erreur : vol null.");
            return;
        }

        // On vérifie la disponibilité avant d'affecter
        if (!verifierDisponibilite(vol.getDateHeureDepart(), vol.getDateHeureArrivee())) {
            System.out.println("Impossible d'affecter l'avion " + immatriculation
                    + " : déjà occupé sur cette période.");
            return;
        }

        this.volAffecte = vol;
        System.out.println("Avion " + immatriculation + " (" + modele + ") affecté au vol " + vol.getNumeroVol());
    }

    /**
     * Vérifie si l'avion est disponible pour un créneau horaire donné.
     * Pour simplifier, on vérifie juste s'il n'est pas déjà affecté à un vol actif.
     *
     * @return true si disponible, false sinon
     */
    public boolean verifierDisponibilite(String dateDepart, String dateArrivee) {
        // Si l'avion n'est affecté à aucun vol, il est disponible
        if (volAffecte == null) {
            System.out.println("Avion " + immatriculation + " disponible.");
            return true;
        }

        // Si l'avion est affecté à un vol ANNULÉ, il est quand même disponible
        if (volAffecte.getEtat().equals("ANNULE")) {
            System.out.println("Avion " + immatriculation + " disponible (vol précédent annulé).");
            return true;
        }

        // Sinon l'avion est occupé
        System.out.println("Avion " + immatriculation + " NON disponible (affecté au vol "
                + volAffecte.getNumeroVol() + ").");
        return false;
    }

    /**
     * Affiche les informations de l'avion.
     */
    public void afficherInfosAvion() {
        System.out.println("--- Avion: " + immatriculation + " | Modèle: " + modele
                + " | Capacité: " + capacite + " passagers ---");
        if (volAffecte != null) {
            System.out.println("Affecté au vol: " + volAffecte.getNumeroVol());
        } else {
            System.out.println("Statut: DISPONIBLE");
        }
    }

    // ===================== MÉTHODES CRUD =====================

    /**
     * AJOUTER : Ajoute cet avion dans la flotte.
     */
    public void ajouterAvion() {
        for (Avion a : tousLesAvions) {
            if (a.getImmatriculation().equalsIgnoreCase(this.immatriculation)) {
                System.out.println("Un avion avec l'immatriculation " + immatriculation + " existe déjà.");
                return;
            }
        }
        tousLesAvions.add(this);
        System.out.println("Avion ajouté : " + immatriculation + " (" + modele + ")");
    }

    /**
     * CHERCHER : Trouve un avion par son immatriculation.
     */
    public static Avion chercherAvion(String immatriculation) {
        for (Avion a : tousLesAvions) {
            if (a.getImmatriculation().equalsIgnoreCase(immatriculation)) {
                return a;
            }
        }
        System.out.println("Avion '" + immatriculation + "' introuvable.");
        return null;
    }

    /**
     * MODIFIER : Met à jour la capacité d'un avion.
     */
    public static void modifierCapacite(String immatriculation, int nouvelleCapacite) {
        Avion a = chercherAvion(immatriculation);
        if (a != null) {
            a.setCapacite(nouvelleCapacite);
            System.out.println("Capacité de " + immatriculation + " mise à jour : " + nouvelleCapacite);
        }
    }

    /**
     * SUPPRIMER : Retire un avion de la flotte.
     */
    public static void supprimerAvion(String immatriculation) {
        Avion a = chercherAvion(immatriculation);
        if (a != null) {
            tousLesAvions.remove(a);
            System.out.println("Avion " + immatriculation + " retiré de la flotte.");
        }
    }

    /**
     * LISTER : Affiche tous les avions de la flotte.
     */
    public static void listerTousLesAvions() {
        System.out.println("\n=== Flotte d'avions ===");
        if (tousLesAvions.isEmpty()) {
            System.out.println("Aucun avion.");
        } else {
            for (Avion a : tousLesAvions) {
                a.afficherInfosAvion();
            }
        }
    }

    // ===================== GETTERS ET SETTERS =====================
    public String getImmatriculation() { return immatriculation; }
    public void setImmatriculation(String i) { this.immatriculation = i; }

    public String getModele() { return modele; }
    public void setModele(String m) { this.modele = m; }

    public int getCapacite() { return capacite; }
    public void setCapacite(int c) { this.capacite = c; }

    public Vol getVolAffecte() { return volAffecte; }
    public void setVolAffecte(Vol v) { this.volAffecte = v; }

    public static List<Avion> getTousLesAvions() { return tousLesAvions; }
}
