import java.util.ArrayList;
import java.util.List;

/**
 * CLASSE : Vol
 * Représente un vol de la compagnie aérienne.
 * C'est la classe centrale du système :
 *  - Elle est associée à un Avion
 *  - Elle est associée à des Aéroports (départ et arrivée)
 *  - Elle a une liste de Réservations (passagers)
 *  - Elle a un équipage (un Pilote + plusieurs PersonnelCabine)
 *
 * États possibles d'un vol : "PLANIFIE", "EN_COURS", "TERMINE", "ANNULE"
 */
public class Vol {

    // ===================== ATTRIBUTS =====================
    private String numeroVol;          // Ex: "AF1234"
    private String origine;            // Ville de départ (ex: "Paris")
    private String destination;        // Ville d'arrivée (ex: "New York")
    private String dateHeureDepart;    // Ex: "2025-06-01 08:00"
    private String dateHeureArrivee;   // Ex: "2025-06-01 11:30"
    private String etat;               // "PLANIFIE", "EN_COURS", "TERMINE", "ANNULE"

    // Associations avec les autres classes
    private Avion avion;                           // L'avion affecté à ce vol
    private Aeroport aeroDepart;                   // Aéroport de départ
    private Aeroport aeroArrivee;                  // Aéroport d'arrivée
    private Pilote pilote;                         // Le pilote affecté
    private List<PersonnelCabine> equipageCabine;  // L'équipe cabine
    private List<Reservation> reservations;        // Les réservations des passagers

    // ===================== LISTE STATIQUE =====================
    private static List<Vol> tousLesVols = new ArrayList<>();

    // ===================== CONSTRUCTEUR =====================
    public Vol(String numeroVol, String origine, String destination,
               String dateHeureDepart, String dateHeureArrivee) {
        this.numeroVol = numeroVol;
        this.origine = origine;
        this.destination = destination;
        this.dateHeureDepart = dateHeureDepart;
        this.dateHeureArrivee = dateHeureArrivee;
        this.etat = "PLANIFIE"; // Par défaut, un vol est planifié
        this.equipageCabine = new ArrayList<>();
        this.reservations = new ArrayList<>();
        this.avion = null;
        this.pilote = null;
        this.aeroDepart = null;
        this.aeroArrivee = null;
    }

    // ===================== MÉTHODES DU DIAGRAMME =====================

    /**
     * Planifie ce vol en l'ajoutant au planning global (liste des vols).
     * Vérifie qu'un vol avec ce numéro n'existe pas déjà.
     */
    public void planifierVol() {
        for (Vol v : tousLesVols) {
            if (v.getNumeroVol().equalsIgnoreCase(this.numeroVol)) {
                System.out.println("Un vol " + numeroVol + " est déjà planifié.");
                return;
            }
        }
        tousLesVols.add(this);
        this.etat = "PLANIFIE";
        System.out.println("Vol " + numeroVol + " (" + origine + " → " + destination + ") planifié.");
    }

    /**
     * Annule ce vol et informe tous les passagers réservés.
     * Passe toutes les réservations liées en "ANNULEE".
     */
    public void annulerVol() {
        if (etat.equals("ANNULE")) {
            System.out.println("Le vol " + numeroVol + " est déjà annulé.");
            return;
        }
        if (etat.equals("TERMINE")) {
            System.out.println("Impossible d'annuler un vol terminé.");
            return;
        }

        this.etat = "ANNULE";

        // On annule automatiquement toutes les réservations associées
        for (Reservation r : reservations) {
            if (!r.getStatut().equals("ANNULEE")) {
                r.annulerReservation();
            }
        }

        // On libère l'avion
        if (avion != null) {
            avion.setVolAffecte(null);
        }

        System.out.println("Vol " + numeroVol + " annulé. " + reservations.size() + " réservation(s) concernée(s).");
    }

    /**
     * Modifie les horaires et/ou la destination d'un vol.
     */
    public void modifierVol(String nouvelleDestination, String nouvelleDateDepart, String nouvelleDateArrivee) {
        if (etat.equals("ANNULE") || etat.equals("TERMINE")) {
            System.out.println("Impossible de modifier un vol " + etat + ".");
            return;
        }
        this.destination = nouvelleDestination;
        this.dateHeureDepart = nouvelleDateDepart;
        this.dateHeureArrivee = nouvelleDateArrivee;
        System.out.println("Vol " + numeroVol + " modifié → Destination: " + destination
                + " | Départ: " + dateHeureDepart + " | Arrivée: " + dateHeureArrivee);
    }

    /**
     * Affecte un équipage au vol : un pilote obligatoire + au moins un membre cabine.
     * (Méthode complète d'affectation d'équipage)
     */
    public void affecterVol(Pilote pilote, List<PersonnelCabine> cabine) {
        if (pilote == null) {
            System.out.println("Erreur : un pilote est obligatoire.");
            return;
        }
        if (cabine == null || cabine.isEmpty()) {
            System.out.println("Erreur : au moins un membre de personnel cabine est requis.");
            return;
        }

        // On affecte le pilote
        this.pilote = pilote;
        pilote.affecterVol(this); // On met à jour le côté pilote aussi

        // On affecte le personnel cabine
        this.equipageCabine = new ArrayList<>(cabine);
        for (PersonnelCabine pc : cabine) {
            pc.affecterVol(this); // Mise à jour côté personnel aussi
        }

        System.out.println("Équipage affecté au vol " + numeroVol + " : Pilote "
                + pilote.getNom() + " + " + cabine.size() + " membre(s) cabine.");
    }

    /**
     * Affiche la liste des passagers ayant une réservation sur ce vol.
     */
    public void listingPassager() {
        System.out.println("\n=== Passagers du vol " + numeroVol + " ===");
        if (reservations.isEmpty()) {
            System.out.println("Aucun passager réservé.");
        } else {
            int i = 1;
            for (Reservation r : reservations) {
                if (!r.getStatut().equals("ANNULEE")) {
                    System.out.println(i + ". " + r.getPassager().getNom()
                            + " | Passeport: " + r.getPassager().getPasseport()
                            + " | Réservation n°" + r.getNumeroReservation());
                    i++;
                }
            }
        }
    }

    /**
     * Ajoute une réservation à ce vol (appelé automatiquement lors de reserverVol()).
     */
    public void ajouterReservation(Reservation r) {
        reservations.add(r);
    }

    /**
     * Affiche toutes les informations du vol.
     */
    public void afficherInfosVol() {
        System.out.println("--- Vol: " + numeroVol + " ---");
        System.out.println("Trajet: " + origine + " → " + destination);
        System.out.println("Départ: " + dateHeureDepart + " | Arrivée: " + dateHeureArrivee);
        System.out.println("État: " + etat);
        System.out.println("Avion: " + (avion != null ? avion.getImmatriculation() + " (" + avion.getModele() + ")" : "Non affecté"));
        System.out.println("Pilote: " + (pilote != null ? pilote.getNom() : "Non affecté"));
        System.out.println("Équipage cabine: " + equipageCabine.size() + " membre(s)");
        System.out.println("Réservations actives: " + getNombrePassagersActifs());
    }

    /**
     * Retourne le nombre de passagers avec une réservation non annulée.
     */
    public int getNombrePassagersActifs() {
        int count = 0;
        for (Reservation r : reservations) {
            if (!r.getStatut().equals("ANNULEE")) {
                count++;
            }
        }
        return count;
    }

    // ===================== MÉTHODES CRUD =====================

    /**
     * CHERCHER : Trouve un vol par son numéro.
     */
    public static Vol chercherVol(String numeroVol) {
        for (Vol v : tousLesVols) {
            if (v.getNumeroVol().equalsIgnoreCase(numeroVol)) {
                return v;
            }
        }
        System.out.println("Vol '" + numeroVol + "' introuvable.");
        return null;
    }

    /**
     * AFFICHER (obtenirVol) : Affiche les infos d'un vol par son numéro.
     */
    public static void obtenirVol(String numeroVol) {
        Vol v = chercherVol(numeroVol);
        if (v != null) {
            v.afficherInfosVol();
        }
    }

    /**
     * SUPPRIMER : Supprime un vol du planning.
     */
    public static void supprimerVol(String numeroVol) {
        Vol v = chercherVol(numeroVol);
        if (v != null) {
            tousLesVols.remove(v);
            System.out.println("Vol " + numeroVol + " supprimé du planning.");
        }
    }

    /**
     * LISTER : Affiche tous les vols planifiés.
     */
    public static void listerTousLesVols() {
        System.out.println("\n=== Planning de tous les vols ===");
        if (tousLesVols.isEmpty()) {
            System.out.println("Aucun vol planifié.");
        } else {
            for (Vol v : tousLesVols) {
                v.afficherInfosVol();
                System.out.println(); // Ligne vide pour séparer
            }
        }
    }

    /**
     * Affiche les vols planifiés pour une journée donnée (filtre par date).
     */
    public static void planifierVolJournee(String date) {
        System.out.println("\n=== Vols planifiés pour le " + date + " ===");
        boolean trouve = false;
        for (Vol v : tousLesVols) {
            // On vérifie si la date de départ commence par la date donnée
            if (v.getDateHeureDepart().startsWith(date)) {
                v.afficherInfosVol();
                System.out.println();
                trouve = true;
            }
        }
        if (!trouve) {
            System.out.println("Aucun vol prévu ce jour.");
        }
    }

    // ===================== GETTERS ET SETTERS =====================
    public String getNumeroVol() { return numeroVol; }
    public void setNumeroVol(String n) { this.numeroVol = n; }

    public String getOrigine() { return origine; }
    public void setOrigine(String o) { this.origine = o; }

    public String getDestination() { return destination; }
    public void setDestination(String d) { this.destination = d; }

    public String getDateHeureDepart() { return dateHeureDepart; }
    public void setDateHeureDepart(String d) { this.dateHeureDepart = d; }

    public String getDateHeureArrivee() { return dateHeureArrivee; }
    public void setDateHeureArrivee(String d) { this.dateHeureArrivee = d; }

    public String getEtat() { return etat; }
    public void setEtat(String e) { this.etat = e; }

    public Avion getAvion() { return avion; }
    public void setAvion(Avion a) {
        this.avion = a;
        if (a != null) a.setVolAffecte(this); // Synchronisation bidirectionnelle
    }

    public Aeroport getAeroDepart() { return aeroDepart; }
    public void setAeroDepart(Aeroport a) {
        this.aeroDepart = a;
        if (a != null) a.affecterVol(this);
    }

    public Aeroport getAeroArrivee() { return aeroArrivee; }
    public void setAeroArrivee(Aeroport a) {
        this.aeroArrivee = a;
        if (a != null) a.affecterVol(this);
    }

    public Pilote getPilote() { return pilote; }
    public void setPilote(Pilote p) { this.pilote = p; }

    public List<PersonnelCabine> getEquipageCabine() { return equipageCabine; }
    public List<Reservation> getReservations() { return reservations; }

    public static List<Vol> getTousLesVols() { return tousLesVols; }
}
