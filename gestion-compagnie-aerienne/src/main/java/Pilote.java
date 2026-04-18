/**
 * CLASSE : Pilote
 * Hérite d'Employe (qui lui-même hérite de Personne).
 * Un pilote a une licence et des heures de vol.
 * Il peut être affecté à un vol.
 */
public class Pilote extends Employe {

    // ===================== ATTRIBUTS =====================
    private String licence;         // Numéro ou type de licence (ex: ATPL, CPL...)
    private double heuresDeVol;     // Nombre total d'heures de vol effectuées

    // Le vol auquel le pilote est affecté (peut être null si pas encore affecté)
    private Vol volAffecte;

    // ===================== CONSTRUCTEUR =====================
    public Pilote(int identifiant, String nom, String adresse, String contact,
                  int numeroEmploye, String dateEmbauche,
                  String licence, double heuresDeVol) {
        // On appelle le constructeur d'Employe
        super(identifiant, nom, adresse, contact, numeroEmploye, dateEmbauche);
        this.licence = licence;
        this.heuresDeVol = heuresDeVol;
        this.volAffecte = null; // Pas encore affecté à un vol au départ
    }

    // ===================== MÉTHODES DU DIAGRAMME =====================

    /**
     * Retourne le rôle "Pilote" — implémentation obligatoire car obtenirRole() est abstract dans Employe.
     */
    @Override
    public String obtenirRole() {
        return "Pilote (Licence: " + licence + ", Heures de vol: " + heuresDeVol + "h)";
    }

    /**
     * Affiche les informations complètes du pilote.
     */
    @Override
    public void obtenirInfos() {
        System.out.println("=== Informations Pilote ===");
        System.out.println(afficherInfosBase());
        System.out.println("N° Employé: " + getNumeroEmploye()
                + " | Date embauche: " + getDateEmbauche());
        System.out.println("Licence: " + licence + " | Heures de vol: " + heuresDeVol + "h");
        if (volAffecte != null) {
            System.out.println("Affecté au vol: " + volAffecte.getNumeroVol());
        } else {
            System.out.println("Non affecté à un vol.");
        }
    }

    /**
     * Affecte ce pilote à un vol donné.
     * Un pilote ne peut être affecté qu'à un seul vol à la fois.
     */
    public void affecterVol(Vol vol) {
        if (vol == null) {
            System.out.println("Erreur : le vol est null.");
            return;
        }
        this.volAffecte = vol;
        System.out.println("Pilote " + getNom() + " affecté au vol " + vol.getNumeroVol());
    }

    /**
     * Retourne les informations du vol auquel le pilote est affecté.
     */
    public void obtenirVol() {
        if (volAffecte != null) {
            System.out.println("Le pilote " + getNom() + " est affecté au vol :");
            volAffecte.afficherInfosVol();
        } else {
            System.out.println("Le pilote " + getNom() + " n'est pas affecté à un vol.");
        }
    }

    // ===================== GETTERS ET SETTERS =====================
    public String getLicence() { return licence; }
    public void setLicence(String licence) { this.licence = licence; }

    public double getHeuresDeVol() { return heuresDeVol; }
    public void setHeuresDeVol(double heuresDeVol) { this.heuresDeVol = heuresDeVol; }

    public Vol getVolAffecte() { return volAffecte; }
    public void setVolAffecte(Vol vol) { this.volAffecte = vol; }
}
