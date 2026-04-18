import java.util.ArrayList;
import java.util.List;

/**
 * CLASSE : Reservation
 * Représente une réservation faite par un passager pour un vol précis.
 * Elle fait le lien entre un Passager et un Vol.
 *
 * Association : un Passager peut avoir PLUSIEURS réservations (1 → *)
 *               une Réservation est liée à UN seul Vol.
 */
public class Reservation {

    // ===================== ATTRIBUTS =====================
    private int numeroReservation;   // Identifiant unique de la réservation
    private String dateReservation;  // Date à laquelle la réservation a été faite
    private String statut;           // "CONFIRMEE", "ANNULEE", "EN_ATTENTE"

    // Association : la réservation est liée à un passager et un vol
    private Passager passager;       // Le passager qui a réservé
    private Vol vol;                 // Le vol réservé

    // ===================== LISTE STATIQUE (toutes les réservations) =====================
    private static List<Reservation> toutesLesReservations = new ArrayList<>();

    // ===================== CONSTRUCTEUR =====================
    public Reservation(int numeroReservation, String dateReservation,
                       String statut, Passager passager, Vol vol) {
        this.numeroReservation = numeroReservation;
        this.dateReservation = dateReservation;
        this.statut = statut;
        this.passager = passager;
        this.vol = vol;
    }

    // ===================== MÉTHODES DU DIAGRAMME =====================

    /**
     * Confirme la réservation (passe le statut à "CONFIRMEE").
     */
    public void confirmerReservation() {
        if (statut.equals("ANNULEE")) {
            System.out.println("Impossible de confirmer : la réservation est déjà annulée.");
            return;
        }
        this.statut = "CONFIRMEE";
        System.out.println("Réservation n°" + numeroReservation + " confirmée.");
    }

    /**
     * Annule cette réservation (change son statut à "ANNULEE").
     */
    public void annulerReservation() {
        if (statut.equals("ANNULEE")) {
            System.out.println("La réservation n°" + numeroReservation + " est déjà annulée.");
            return;
        }
        this.statut = "ANNULEE";
        System.out.println("Réservation n°" + numeroReservation + " annulée.");
    }

    /**
     * Modifie le vol associé à cette réservation.
     */
    public void modifierReservation(Vol nouveauVol, String nouvelleDateReservation) {
        if (statut.equals("ANNULEE")) {
            System.out.println("Impossible de modifier une réservation annulée.");
            return;
        }
        this.vol = nouveauVol;
        this.dateReservation = nouvelleDateReservation;
        System.out.println("Réservation n°" + numeroReservation + " modifiée — nouveau vol : " + nouveauVol.getNumeroVol());
    }

    /**
     * Affiche toutes les informations de cette réservation.
     */
    public void afficherInfosReservation() {
        System.out.println("--- Réservation n°" + numeroReservation + " ---");
        System.out.println("Date: " + dateReservation + " | Statut: " + statut);
        System.out.println("Passager: " + (passager != null ? passager.getNom() : "N/A"));
        System.out.println("Vol réservé: " + (vol != null ? vol.getNumeroVol()
                + " (" + vol.getOrigine() + " → " + vol.getDestination() + ")" : "N/A"));
    }

    // ===================== MÉTHODES CRUD (gestion des réservations) =====================

    /**
     * AJOUTER : Ajoute une réservation dans la liste globale.
     */
    public static void ajouterReservation(Reservation r) {
        toutesLesReservations.add(r);
    }

    /**
     * CHERCHER : Trouve une réservation par son numéro.
     */
    public static Reservation chercherReservation(int numeroReservation) {
        for (Reservation r : toutesLesReservations) {
            if (r.getNumeroReservation() == numeroReservation) {
                return r;
            }
        }
        System.out.println("Réservation n°" + numeroReservation + " introuvable.");
        return null;
    }

    /**
     * SUPPRIMER : Supprime une réservation de la liste globale.
     */
    public static void supprimerReservation(int numeroReservation) {
        Reservation r = chercherReservation(numeroReservation);
        if (r != null) {
            toutesLesReservations.remove(r);
            System.out.println("Réservation n°" + numeroReservation + " supprimée.");
        }
    }

    /**
     * LISTER : Affiche toutes les réservations enregistrées.
     */
    public static void listerToutesLesReservations() {
        System.out.println("\n=== Toutes les réservations ===");
        if (toutesLesReservations.isEmpty()) {
            System.out.println("Aucune réservation.");
        } else {
            for (Reservation r : toutesLesReservations) {
                r.afficherInfosReservation();
            }
        }
    }

    // ===================== GETTERS ET SETTERS =====================
    public int getNumeroReservation() { return numeroReservation; }
    public void setNumeroReservation(int n) { this.numeroReservation = n; }

    public String getDateReservation() { return dateReservation; }
    public void setDateReservation(String d) { this.dateReservation = d; }

    public String getStatut() { return statut; }
    public void setStatut(String s) { this.statut = s; }

    public Passager getPassager() { return passager; }
    public void setPassager(Passager p) { this.passager = p; }

    public Vol getVol() { return vol; }
    public void setVol(Vol v) { this.vol = v; }

    public static List<Reservation> getToutesLesReservations() { return toutesLesReservations; }
}
