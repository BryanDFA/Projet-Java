import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * CLASSE : GestionFichiers
 * Cette classe s'occupe de toute la communication entre
 * l'application Java et les fichiers externes (CSV).
 *
 * Elle contient deux grandes fonctionnalités :
 *  1. LIRE un fichier CSV de vols → créer des objets Vol dans la liste du programme
 *  2. ÉCRIRE les réservations dans un fichier CSV → sauvegarder les données
 *
 * On utilise BufferedReader pour lire et BufferedWriter pour écrire,
 * comme indiqué dans le cours.
 */
public class GestionFichiers {

    // =====================================================================
    // PARTIE 1 : LECTURE — Importer les vols depuis un fichier CSV
    // =====================================================================

    /**
     * Lit le fichier vols.csv et crée des objets Vol pour chaque ligne.
     * Les vols créés sont automatiquement planifiés (ajoutés à la liste globale).
     *
     * Format attendu du fichier CSV :
     * numeroVol|origine|destination|dateDepart|dateArrivee
     * AF1234|Paris|New York|2025-06-01 08:00|2025-06-01 11:30
     *
     * @param cheminFichier Le chemin vers le fichier CSV (ex: "data/vols.csv")
     * @return La liste des vols importés
     */
    public static List<Vol> importerVols(String cheminFichier) {

        // On prépare une liste pour stocker les vols qu'on va créer
        List<Vol> volsImportes = new ArrayList<>();

        // "try-with-resources" : Java ferme automatiquement le fichier à la fin
        try (BufferedReader reader = new BufferedReader(new FileReader(cheminFichier))) {

            String ligne;
            int numeroLigne = 0;

            // On lit le fichier ligne par ligne jusqu'à la fin (null = fin du fichier)
            while ((ligne = reader.readLine()) != null) {

                numeroLigne++;

                // On saute la première ligne car c'est l'en-tête (titres des colonnes)
                if (numeroLigne == 1) {
                    System.out.println("En-tête ignorée : " + ligne);
                    continue; // Passe à la ligne suivante
                }

                // On ignore les lignes vides
                if (ligne.trim().isEmpty()) {
                    continue;
                }

                // On découpe la ligne en parties séparées par "|"
                // Ex: "AF1234|Paris|New York|2025-06-01 08:00|2025-06-01 11:30"
                // devient : ["AF1234", "Paris", "New York", "2025-06-01 08:00", "2025-06-01 11:30"]
                String[] parties = ligne.split("\\|");

                // Vérification : il faut exactement 5 colonnes
                if (parties.length != 5) {
                    System.out.println("Ligne " + numeroLigne + " ignorée (format incorrect) : " + ligne);
                    continue;
                }

                // On récupère chaque colonne en supprimant les espaces inutiles
                String numeroVol   = parties[0].trim();
                String origine     = parties[1].trim();
                String destination = parties[2].trim();
                String dateDepart  = parties[3].trim();
                String dateArrivee = parties[4].trim();

                // On crée l'objet Vol avec ces données
                Vol vol = new Vol(numeroVol, origine, destination, dateDepart, dateArrivee);

                // On planifie le vol (l'ajoute à la liste globale de Vol)
                vol.planifierVol();

                // On l'ajoute aussi à notre liste locale de retour
                volsImportes.add(vol);
            }

            System.out.println("\n✔ Import terminé : " + volsImportes.size() + " vol(s) importé(s) depuis " + cheminFichier);

        } catch (FileNotFoundException e) {
            // Le fichier n'existe pas à l'emplacement indiqué
            System.err.println("Erreur : fichier introuvable → " + cheminFichier);
        } catch (IOException e) {
            // Problème lors de la lecture du fichier
            System.err.println("Erreur lors de la lecture du fichier : " + e.getMessage());
        }

        return volsImportes;
    }

    // =====================================================================
    // PARTIE 2 : ÉCRITURE — Sauvegarder les réservations dans un fichier CSV
    // =====================================================================

    /**
     * Écrit toutes les réservations de la liste globale dans un fichier CSV.
     * Si le fichier n'existe pas, il est créé automatiquement.
     * Si le fichier existe déjà, il est écrasé (remplacé).
     *
     * Format du fichier généré :
     * numeroReservation|dateReservation|statut|nomPassager|passeport|numeroVol
     *
     * @param cheminFichier Le chemin où sauvegarder (ex: "data/reservations.csv")
     */
    public static void sauvegarderReservations(String cheminFichier) {

        // On récupère la liste de toutes les réservations
        List<Reservation> reservations = Reservation.getToutesLesReservations();

        if (reservations.isEmpty()) {
            System.out.println("Aucune réservation à sauvegarder.");
            return;
        }

        // "false" en 2ème paramètre de FileWriter = on écrase le fichier à chaque fois
        // Si on voulait ajouter à la fin du fichier, on mettrait "true"
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(cheminFichier, false))) {

            // On écrit d'abord la ligne d'en-tête (titres des colonnes)
            writer.write("numeroReservation|dateReservation|statut|nomPassager|passeport|numeroVol");
            writer.newLine(); // Retour à la ligne

            // On parcourt toutes les réservations et on écrit chacune sur une ligne
            for (Reservation r : reservations) {

                // On récupère les infos du passager et du vol liés à cette réservation
                String nomPassager = (r.getPassager() != null) ? r.getPassager().getNom() : "Inconnu";
                String passeport   = (r.getPassager() != null) ? r.getPassager().getPasseport() : "N/A";
                String numeroVol   = (r.getVol() != null) ? r.getVol().getNumeroVol() : "N/A";

                // On assemble la ligne avec "|" comme séparateur
                String ligneCSV = r.getNumeroReservation() + "|"
                        + r.getDateReservation() + "|"
                        + r.getStatut() + "|"
                        + nomPassager + "|"
                        + passeport + "|"
                        + numeroVol;

                writer.write(ligneCSV);
                writer.newLine(); // Retour à la ligne après chaque réservation
            }

            System.out.println("✔ " + reservations.size() + " réservation(s) sauvegardée(s) dans " + cheminFichier);

        } catch (IOException e) {
            System.err.println("Erreur lors de l'écriture dans le fichier : " + e.getMessage());
        }
    }

    // =====================================================================
    // PARTIE 3 : LECTURE — Lire et afficher un fichier quelconque (utilitaire)
    // =====================================================================

    /**
     * Méthode utilitaire : lit n'importe quel fichier texte et affiche son contenu.
     * Utile pour vérifier ce qui a été sauvegardé.
     *
     * @param cheminFichier Le chemin du fichier à lire
     */
    public static void afficherContenuFichier(String cheminFichier) {

        System.out.println("\n=== Contenu du fichier : " + cheminFichier + " ===");

        try (BufferedReader reader = new BufferedReader(new FileReader(cheminFichier))) {

            String ligne;
            int numeroLigne = 0;

            while ((ligne = reader.readLine()) != null) {
                numeroLigne++;
                System.out.println("Ligne " + numeroLigne + " : " + ligne);
            }

            System.out.println("=== Fin du fichier (" + numeroLigne + " ligne(s)) ===\n");

        } catch (FileNotFoundException e) {
            System.err.println("Fichier introuvable : " + cheminFichier);
        } catch (IOException e) {
            System.err.println("Erreur de lecture : " + e.getMessage());
        }
    }
}
