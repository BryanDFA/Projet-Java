import java.util.ArrayList;
import java.util.List;

/**
 * CLASSE : Passager
 * Hérite de Personne.
 * Un passager est un client de la compagnie qui peut réserver des vols.
 * Il a un passeport et une liste de réservations.
 */
public class Passager extends Personne {

    // ===================== ATTRIBUTS =====================
    private String passeport;  // Numéro de passeport du passager

    // Liste de toutes les réservations faites par CE passager
    private List<Reservation> mesReservations;

    // ===================== LISTE STATIQUE (base de données des passagers) =====================
    private static List<Passager> tousLesPassagers = new ArrayList<>();

    // Compteur pour générer automatiquement des numéros de réservation uniques
    private static int compteurReservation = 1;

    // ===================== CONSTRUCTEUR =====================
    public Passager(int identifiant, String nom, String adresse, String contact, String passeport) {
        super(identifiant, nom, adresse, contact);
        this.passeport = passeport;
        this.mesReservations = new ArrayList<>(); // Liste vide au départ
    }

    // ===================== MÉTHODES DU DIAGRAMME =====================

    /**
     * Affiche les informations du passager.
     */
    @Override
    public void obtenirInfos() {
        System.out.println("=== Informations Passager ===");
        System.out.println(afficherInfosBase());
        System.out.println("Passeport: " + passeport);
        System.out.println("Nombre de réservations: " + mesReservations.size());
    }

    /**
     * Réserve un vol pour ce passager.
     * Crée une nouvelle Reservation et l'ajoute à la liste du passager.
     *
     * @param vol         Le vol que le passager veut réserver
     * @param dateAujourdhui  La date du jour où la réservation est faite
     * @return La réservation créée (ou null en cas d'erreur)
     */
    public Reservation reserverVol(Vol vol, String dateAujourdhui) {
        // Vérification : le vol existe-t-il ?
        if (vol == null) {
            System.out.println("Erreur : vol introuvable.");
            return null;
        }

        // Vérification : le vol est-il disponible (pas annulé) ?
        if (vol.getEtat().equals("ANNULE")) {
            System.out.println("Impossible de réserver : le vol " + vol.getNumeroVol() + " est annulé.");
            return null;
        }

        // Génération d'un numéro de réservation unique
        int numReservation = compteurReservation++;

        // Création de la réservation
        Reservation reservation = new Reservation(numReservation, dateAujourdhui, "CONFIRMEE", this, vol);

        // Ajout dans la liste personnelle du passager
        mesReservations.add(reservation);

        // Ajout dans la liste globale des réservations
        Reservation.ajouterReservation(reservation);

        System.out.println("Réservation n°" + numReservation + " créée pour "
                + getNom() + " sur le vol " + vol.getNumeroVol());

        return reservation;
    }

    /**
     * Annule une réservation du passager par son numéro.
     */
    public void annulerReservation(int numeroReservation) {
        // On cherche la réservation dans la liste personnelle du passager
        Reservation r = null;
        for (Reservation res : mesReservations) {
            if (res.getNumeroReservation() == numeroReservation) {
                r = res;
                break;
            }
        }

        if (r == null) {
            System.out.println("Réservation n°" + numeroReservation + " introuvable pour ce passager.");
            return;
        }

        // On appelle la méthode d'annulation sur la réservation
        r.annulerReservation();
    }

    /**
     * Affiche les détails d'une réservation du passager par son numéro.
     */
    public void obtenirReservations(int numeroReservation) {
        for (Reservation r : mesReservations) {
            if (r.getNumeroReservation() == numeroReservation) {
                r.afficherInfosReservation();
                return;
            }
        }
        System.out.println("Réservation n°" + numeroReservation + " introuvable.");
    }

    /**
     * Affiche TOUTES les réservations de ce passager.
     */
    public void afficherToutesLesReservations() {
        System.out.println("\n=== Réservations de " + getNom() + " ===");
        if (mesReservations.isEmpty()) {
            System.out.println("Aucune réservation.");
        } else {
            for (Reservation r : mesReservations) {
                r.afficherInfosReservation();
            }
        }
    }

    // ===================== MÉTHODES CRUD (gestion des passagers) =====================

    /**
     * AJOUTER : Enregistre ce passager dans la liste globale.
     */
    public void ajouterPassager() {
        for (Passager p : tousLesPassagers) {
            if (p.getIdentifiant() == this.getIdentifiant()) {
                System.out.println("Un passager avec cet ID existe déjà.");
                return;
            }
        }
        tousLesPassagers.add(this);
        System.out.println("Passager enregistré : " + getNom());
    }

    /**
     * CHERCHER : Trouve un passager par son identifiant.
     */
    public static Passager chercherPassager(int identifiant) {
        for (Passager p : tousLesPassagers) {
            if (p.getIdentifiant() == identifiant) {
                return p;
            }
        }
        System.out.println("Passager ID " + identifiant + " introuvable.");
        return null;
    }

    /**
     * SUPPRIMER : Supprime un passager de la liste globale.
     */
    public static void supprimerPassager(int identifiant) {
        Passager p = chercherPassager(identifiant);
        if (p != null) {
            tousLesPassagers.remove(p);
            System.out.println("Passager " + p.getNom() + " supprimé.");
        }
    }

    /**
     * LISTER : Affiche tous les passagers enregistrés.
     */
    public static void listerTousLesPassagers() {
        System.out.println("\n=== Liste de tous les passagers ===");
        if (tousLesPassagers.isEmpty()) {
            System.out.println("Aucun passager.");
        } else {
            for (Passager p : tousLesPassagers) {
                p.obtenirInfos();
            }
        }
    }

    // ===================== GETTERS ET SETTERS =====================
    public String getPasseport() { return passeport; }
    public void setPasseport(String passeport) { this.passeport = passeport; }

    public List<Reservation> getMesReservations() { return mesReservations; }

    public static List<Passager> getTousLesPassagers() { return tousLesPassagers; }
}
