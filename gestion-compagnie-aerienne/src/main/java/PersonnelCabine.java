/**
 * CLASSE : PersonnelCabine
 * Hérite d'Employe.
 * Représente un membre de l'équipage cabine (hôtesse, steward...).
 * Il peut être affecté à un vol.
 */
public class PersonnelCabine extends Employe {

    // ===================== ATTRIBUTS =====================
    private String qualification;  // Ex: "Hôtesse de l'air", "Steward", "Chef de cabine"

    // Le vol auquel ce membre est affecté
    private Vol volAffecte;

    // ===================== CONSTRUCTEUR =====================
    public PersonnelCabine(int identifiant, String nom, String adresse, String contact,
                           int numeroEmploye, String dateEmbauche, String qualification) {
        super(identifiant, nom, adresse, contact, numeroEmploye, dateEmbauche);
        this.qualification = qualification;
        this.volAffecte = null;
    }

    // ===================== MÉTHODES DU DIAGRAMME =====================

    /**
     * Retourne le rôle de cet employé.
     */
    @Override
    public String obtenirRole() {
        return "Personnel Cabine (" + qualification + ")";
    }

    /**
     * Affiche toutes les infos du membre du personnel cabine.
     */
    @Override
    public void obtenirInfos() {
        System.out.println("=== Informations Personnel Cabine ===");
        System.out.println(afficherInfosBase());
        System.out.println("N° Employé: " + getNumeroEmploye()
                + " | Date embauche: " + getDateEmbauche());
        System.out.println("Qualification: " + qualification);
        if (volAffecte != null) {
            System.out.println("Affecté au vol: " + volAffecte.getNumeroVol());
        } else {
            System.out.println("Non affecté à un vol.");
        }
    }

    /**
     * Affecte ce membre du personnel à un vol.
     */
    public void affecterVol(Vol vol) {
        if (vol == null) {
            System.out.println("Erreur : vol null.");
            return;
        }
        this.volAffecte = vol;
        System.out.println("Personnel cabine " + getNom() + " affecté au vol " + vol.getNumeroVol());
    }

    /**
     * Affiche les infos du vol sur lequel ce membre travaille.
     */
    public void obtenirVol() {
        if (volAffecte != null) {
            System.out.println(getNom() + " travaille sur le vol :");
            volAffecte.afficherInfosVol();
        } else {
            System.out.println(getNom() + " n'est affecté à aucun vol.");
        }
    }

    // ===================== GETTERS ET SETTERS =====================
    public String getQualification() { return qualification; }
    public void setQualification(String qualification) { this.qualification = qualification; }

    public Vol getVolAffecte() { return volAffecte; }
    public void setVolAffecte(Vol vol) { this.volAffecte = vol; }
}
