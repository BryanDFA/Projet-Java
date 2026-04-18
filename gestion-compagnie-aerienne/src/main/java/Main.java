import java.util.Arrays;

/**
 * CLASSE PRINCIPALE : Main
 * Version mise à jour avec :
 *  - Import de vols depuis un fichier CSV (GestionFichiers)
 *  - Sauvegarde des réservations dans un fichier CSV
 *  - Affichage du contenu des fichiers pour vérification
 */
public class Main {

    public static void main(String[] args) {

        // Affiche le dossier courant pour savoir où chercher les fichiers CSV
        System.out.println("Dossier courant : " + System.getProperty("user.dir"));

        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║   SYSTÈME DE RÉSERVATION DE COMPAGNIE AÉRIENNE EN JAVA  ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");

        // ============================================================
        // ÉTAPE 1 : Import des vols depuis le fichier CSV
        // ============================================================
        System.out.println("══════════ ÉTAPE 1 : IMPORT DES VOLS DEPUIS LE FICHIER ══════════");

        GestionFichiers.importerVols("data/vols.csv");
        System.out.println("Vols dans le système après import : " + Vol.getTousLesVols().size());
        Vol.listerTousLesVols();

        // ============================================================
        // ÉTAPE 2 : Affichage du contenu brut du fichier CSV
        // ============================================================
        System.out.println("══════════ ÉTAPE 2 : CONTENU BRUT DU FICHIER VOLS.CSV ══════════");
        GestionFichiers.afficherContenuFichier("data/vols.csv");

        // ============================================================
        // ÉTAPE 3 : Création des données
        // ============================================================
        System.out.println("══════════ ÉTAPE 3 : CRÉATION DES DONNÉES ══════════");

        Aeroport cdg = new Aeroport("Charles de Gaulle", "Paris", "Terminal 2E");
        Aeroport jfk = new Aeroport("JFK International", "New York", "Terminal 4");
        cdg.ajouterAeroport();
        jfk.ajouterAeroport();

        Avion avion1 = new Avion("F-GKXA", "Airbus A320", 180);
        Avion avion2 = new Avion("F-HBNI", "Boeing 777", 350);
        avion1.ajouterAvion();
        avion2.ajouterAvion();

        Pilote pilote1 = new Pilote(101, "Jean Dupont", "Paris", "0612345678",
                1001, "2010-03-15", "ATPL-A", 8500.0);
        PersonnelCabine steward1 = new PersonnelCabine(201, "Lucie Martin", "Marseille",
                "0745123456", 2001, "2018-01-10", "Chef de cabine");
        pilote1.ajouterEmploye();
        steward1.ajouterEmploye();

        // ============================================================
        // ÉTAPE 4 : Affectation équipage sur les vols importés
        // ============================================================
        System.out.println("══════════ ÉTAPE 4 : AFFECTATION ÉQUIPAGE ══════════");

        Vol vol1 = Vol.chercherVol("AF1234");
        Vol vol2 = Vol.chercherVol("AF5678");

        if (vol1 != null) {
            vol1.setAvion(avion2);
            vol1.setAeroDepart(cdg);
            vol1.setAeroArrivee(jfk);
            vol1.affecterVol(pilote1, Arrays.asList(steward1));
        }

        // ============================================================
        // ÉTAPE 5 : Passagers et réservations
        // ============================================================
        System.out.println("══════════ ÉTAPE 5 : PASSAGERS ET RÉSERVATIONS ══════════");

        Passager passager1 = new Passager(301, "Alice Dubois", "Paris", "alice@email.com", "FR123456");
        Passager passager2 = new Passager(302, "Bob Wilson", "New York", "bob@email.com", "US789012");
        passager1.ajouterPassager();
        passager2.ajouterPassager();

        Reservation r1 = null, r2 = null;
        if (vol1 != null) {
            r1 = passager1.reserverVol(vol1, "2025-05-10");
            r2 = passager2.reserverVol(vol1, "2025-05-12");
            if (r1 != null) vol1.ajouterReservation(r1);
            if (r2 != null) vol1.ajouterReservation(r2);
        }
        if (vol2 != null) {
            Reservation r3 = passager1.reserverVol(vol2, "2025-05-15");
            if (r3 != null) vol2.ajouterReservation(r3);
        }

        if (r2 != null) {
            System.out.println("Bob annule sa réservation...");
            passager2.annulerReservation(r2.getNumeroReservation());
        }

        // ============================================================
        // ÉTAPE 6 : Sauvegarde des réservations dans un fichier CSV
        // ============================================================
        System.out.println("══════════ ÉTAPE 6 : SAUVEGARDE DES RÉSERVATIONS ══════════");
        GestionFichiers.sauvegarderReservations("data/reservations.csv");
        GestionFichiers.afficherContenuFichier("data/reservations.csv");

        System.out.println("\n✔ Programme terminé avec succès !");
        System.out.println("→ Fichier vols importé        : data/vols.csv");
        System.out.println("→ Fichier réservations généré : data/reservations.csv");
    }
}
