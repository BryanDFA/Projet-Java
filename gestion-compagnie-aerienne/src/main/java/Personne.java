/**
 * CLASSE ABSTRAITE : Personne
 * C'est la classe "parent" dont héritent Employe et Passager.
 * Elle contient les informations communes à toutes les personnes.
 * "abstract" signifie qu'on ne peut pas créer directement un objet Personne,
 * il faut passer par une de ses sous-classes.
 */
public abstract class Personne {

    // ===================== ATTRIBUTS (données de la classe) =====================
    private int identifiant;   // Numéro unique qui identifie la personne
    private String nom;        // Nom complet de la personne
    private String adresse;    // Adresse postale
    private String contact;    // Numéro de téléphone ou email

    // ===================== CONSTRUCTEUR =====================
    /**
     * Constructeur : permet de créer une nouvelle Personne avec ses informations de base.
     */
    public Personne(int identifiant, String nom, String adresse, String contact) {
        this.identifiant = identifiant;
        this.nom = nom;
        this.adresse = adresse;
        this.contact = contact;
    }

    // ===================== MÉTHODES DU DIAGRAMME =====================

    /**
     * Affiche toutes les informations de la personne.
     * Le mot-clé "abstract" signifie que chaque sous-classe DOIT
     * redéfinir cette méthode à sa façon.
     */
    public abstract void obtenirInfos();

    // ===================== MÉTHODES CRUD =====================

    /**
     * LIRE : Retourne les infos sous forme de texte (utile pour affichage ou logs).
     */
    public String afficherInfosBase() {
        return "ID: " + identifiant + " | Nom: " + nom
                + " | Adresse: " + adresse + " | Contact: " + contact;
    }

    /**
     * MODIFIER : Met à jour le nom de la personne.
     */
    public void modifierNom(String nouveauNom) {
        this.nom = nouveauNom;
        System.out.println("Nom mis à jour : " + nouveauNom);
    }

    /**
     * MODIFIER : Met à jour l'adresse de la personne.
     */
    public void modifierAdresse(String nouvelleAdresse) {
        this.adresse = nouvelleAdresse;
        System.out.println("Adresse mise à jour : " + nouvelleAdresse);
    }

    /**
     * MODIFIER : Met à jour le contact de la personne.
     */
    public void modifierContact(String nouveauContact) {
        this.contact = nouveauContact;
        System.out.println("Contact mis à jour : " + nouveauContact);
    }

    // ===================== GETTERS ET SETTERS =====================
    // Les getters permettent de lire les attributs privés depuis l'extérieur.
    // Les setters permettent de les modifier.

    public int getIdentifiant() { return identifiant; }
    public void setIdentifiant(int identifiant) { this.identifiant = identifiant; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }
}
