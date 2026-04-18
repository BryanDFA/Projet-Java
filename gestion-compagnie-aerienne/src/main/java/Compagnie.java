import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Classe centrale représentant la compagnie aérienne.
 * Elle regroupe et gère toutes les ressources :
 *   - la flotte d'avions (FILE : premier disponible = premier affecté)
 *   - la liste des vols (ArrayList)
 *   - la liste des employés (ArrayList)
 *   - la liste des passagers (ArrayList)
 */
public class Compagnie {

    private String nom;

    /**
     * FILE d'avions disponibles.
     * On utilise une Queue car le premier avion entré dans la flotte
     * est le premier à être affecté à un vol (FIFO).
     */
    private Queue<Avion> flotte;

    // Liste des vols de la compagnie
    private ArrayList<Vol> vols;

    // Liste de tous les employés
    private ArrayList<Employe> employes;

    // Liste de tous les passagers enregistrés
    private ArrayList<Passager> passagers;

    public Compagnie(String nom) {
        this.nom = nom;
        this.flotte = new LinkedList<>();
        this.vols = new ArrayList<>();
        this.employes = new ArrayList<>();
        this.passagers = new ArrayList<>();
    }

    /**
     * Ajoute un avion à la FILE de la flotte.
     * @param avion l'avion à ajouter
     */
    public void ajouterAvion(Avion avion) {
        flotte.offer(avion);
        System.out.println("Avion " + avion.getModele() + " ajouté à la flotte de " + nom);
    }

    /**
     * Retourne le premier avion disponible de la flotte (sans le retirer).
     * Parcourt la file jusqu'à trouver un avion libre.
     * @return le premier avion disponible, ou null si aucun
     */
    public Avion obtenirAvionDisponible() {
        for (Avion a : flotte) {
            if (a.verifierDisponibilite("", "")) {
                return a;
            }
        }
        System.out.println("Aucun avion disponible dans la flotte !");
        return null;
    }

    /**
     * Ajoute un vol au planning de la compagnie.
     * @param vol le vol à ajouter
     */
    public void ajouterVol(Vol vol) {
        vols.add(vol);
        System.out.println("Vol #" + vol.getNumeroVol() + " ajouté au planning de " + nom);
    }

    /**
     * Ajoute un employé à la compagnie.
     * @param employe l'employé à enregistrer
     */
    public void ajouterEmploye(Employe employe) {
        employes.add(employe);
        System.out.println("Employé " + employe.getNom() + " ajouté (" + employe.obtenirRole() + ")");
    }

    /**
     * Enregistre un passager dans le système de la compagnie.
     * @param passager le passager à enregistrer
     */
    public void ajouterPassager(Passager passager) {
        passagers.add(passager);
        System.out.println("Passager " + passager.getNom() + " enregistré.");
    }

    /**
     * Affiche le bilan complet de la compagnie.
     */
    public void afficherBilan() {
        System.out.println("===== Compagnie : " + nom + " =====");
        System.out.println("Avions    : " + flotte.size());
        System.out.println("Vols      : " + vols.size());
        System.out.println("Employés  : " + employes.size());
        System.out.println("Passagers : " + passagers.size());
    }

    public String getNom() { return nom; }
}
