import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * CLASSE : TestsUnitaires
 * Contient tous les tests unitaires du projet avec JUnit 5.
 *
 * COMMENT ÇA MARCHE :
 *  - @Test       : indique que la méthode qui suit est un test
 *  - @BeforeEach : s'exécute AVANT chaque test (pour préparer les données)
 *  - assertEquals(valeurAttendue, valeurObtenue) : vérifie que deux valeurs sont égales
 *  - assertTrue(condition)  : vérifie qu'une condition est vraie
 *  - assertFalse(condition) : vérifie qu'une condition est fausse
 *  - assertNotNull(objet)   : vérifie qu'un objet n'est pas null
 *
 * Pour lancer les tests dans IntelliJ :
 *  → Clic droit sur ce fichier → "Run TestsUnitaires"
 *  → Ou clique sur le triangle vert à gauche de chaque @Test
 */
class   TestsUnitaires {

    // =====================================================================
    // PRÉPARATION : données réutilisées dans plusieurs tests
    // =====================================================================

    // Ces variables sont disponibles dans tous les tests de cette classe
    private Passager passager;
    private Vol vol;
    private Avion avion;
    private Pilote pilote;
    private PersonnelCabine personnelCabine;
    private Reservation reservation;

    /**
     * @BeforeEach : cette méthode s'exécute AVANT chaque test.
     * Elle recrée des objets frais pour que chaque test parte d'une situation propre.
     * Sans ça, les modifications d'un test pourraient affecter le test suivant.
     */
    @BeforeEach
    void preparerDonnees() {

        // On vide les listes statiques pour éviter les conflits entre tests
        Passager.getTousLesPassagers().clear();
        Vol.getTousLesVols().clear();
        Avion.getTousLesAvions().clear();
        Employe.getTousLesEmployes().clear();
        Reservation.getToutesLesReservations().clear();

        // Création des objets de test
        passager = new Passager(1, "Alice Dubois", "Paris", "alice@email.com", "FR123456");

        vol = new Vol("AF1234", "Paris", "New York",
                "2025-06-01 08:00", "2025-06-01 11:30");

        avion = new Avion("F-GKXA", "Airbus A320", 180);

        pilote = new Pilote(101, "Jean Dupont", "Paris", "0612345678",
                1001, "2010-03-15", "ATPL-A", 8500.0);

        personnelCabine = new PersonnelCabine(201, "Lucie Martin", "Lyon", "0745123456",
                2001, "2018-01-10", "Chef de cabine");
    }

    // =====================================================================
    // TESTS : Gestion des Passagers
    // =====================================================================

    /**
     * Test 1 : Vérifier qu'un passager est bien créé avec le bon nom.
     */
    @Test
    void testCreationPassager_NomCorrect() {
        // On vérifie que le nom enregistré est bien "Alice Dubois"
        assertEquals("Alice Dubois", passager.getNom(),
                "Le nom du passager devrait être 'Alice Dubois'");
    }

    /**
     * Test 2 : Vérifier que le numéro de passeport est bien enregistré.
     */
    @Test
    void testCreationPassager_PasseportCorrect() {
        assertEquals("FR123456", passager.getPasseport(),
                "Le passeport devrait être 'FR123456'");
    }

    /**
     * Test 3 : Vérifier qu'un passager ajouté apparaît dans la liste globale.
     */
    @Test
    void testAjouterPassager_DansLaListe() {
        passager.ajouterPassager();
        // La liste doit contenir 1 passager après l'ajout
        assertEquals(1, Passager.getTousLesPassagers().size(),
                "Il devrait y avoir 1 passager dans la liste");
    }

    /**
     * Test 4 : Vérifier qu'on ne peut pas ajouter deux fois le même passager.
     */
    @Test
    void testAjouterPassager_PasDeDuplicate() {
        passager.ajouterPassager();
        passager.ajouterPassager(); // Deuxième tentative avec le même ID
        // La liste doit toujours contenir 1 seul passager
        assertEquals(1, Passager.getTousLesPassagers().size(),
                "Un passager en double ne devrait pas être ajouté");
    }

    /**
     * Test 5 : Chercher un passager existant.
     */
    @Test
    void testChercherPassager_Existant() {
        passager.ajouterPassager();
        Passager trouve = Passager.chercherPassager(1);
        assertNotNull(trouve, "Le passager avec l'ID 1 devrait être trouvé");
        assertEquals("Alice Dubois", trouve.getNom());
    }

    /**
     * Test 6 : Chercher un passager qui n'existe pas → doit retourner null.
     */
    @Test
    void testChercherPassager_Inexistant() {
        Passager resultat = Passager.chercherPassager(999);
        assertNull(resultat, "Un passager inexistant devrait retourner null");
    }

    // =====================================================================
    // TESTS : Gestion des Vols
    // =====================================================================

    /**
     * Test 7 : Vérifier qu'un vol créé a bien l'état "PLANIFIE" par défaut.
     */
    @Test
    void testCreationVol_EtatInitialPlanifie() {
        assertEquals("PLANIFIE", vol.getEtat(),
                "Un nouveau vol doit avoir l'état 'PLANIFIE'");
    }

    /**
     * Test 8 : Vérifier que planifierVol() ajoute le vol dans la liste globale.
     */
    @Test
    void testPlanifierVol_AjoutDansLaListe() {
        vol.planifierVol();
        assertEquals(1, Vol.getTousLesVols().size(),
                "La liste des vols doit contenir 1 vol après planification");
    }

    /**
     * Test 9 : Vérifier qu'annulerVol() change l'état à "ANNULE".
     */
    @Test
    void testAnnulerVol_EtatAnnule() {
        vol.planifierVol();
        vol.annulerVol();
        assertEquals("ANNULE", vol.getEtat(),
                "Après annulation, l'état doit être 'ANNULE'");
    }

    /**
     * Test 10 : Vérifier que l'origine et la destination sont correctes.
     */
    @Test
    void testCreationVol_OrigineDestination() {
        assertEquals("Paris", vol.getOrigine());
        assertEquals("New York", vol.getDestination());
    }

    /**
     * Test 11 : Vérifier que modifierVol() met bien à jour la destination.
     */
    @Test
    void testModifierVol_NouvelleDestination() {
        vol.planifierVol();
        vol.modifierVol("Londres", "2025-06-01 10:00", "2025-06-01 11:00");
        assertEquals("Londres", vol.getDestination(),
                "La destination devrait être mise à jour à 'Londres'");
    }

    /**
     * Test 12 : On ne peut pas modifier un vol annulé.
     * La destination doit rester inchangée.
     */
    @Test
    void testModifierVol_VolAnnuleImpossible() {
        vol.planifierVol();
        vol.annulerVol();
        vol.modifierVol("Tokyo", "2025-06-01 10:00", "2025-06-01 15:00");
        // La destination ne doit PAS avoir changé
        assertNotEquals("Tokyo", vol.getDestination(),
                "On ne peut pas modifier un vol annulé");
    }

    // =====================================================================
    // TESTS : Gestion des Réservations
    // =====================================================================

    /**
     * Test 13 : Vérifier qu'une réservation a bien le statut "CONFIRMEE" à la création.
     */
    @Test
    void testReserverVol_StatutConfirmee() {
        vol.planifierVol();
        Reservation r = passager.reserverVol(vol, "2025-05-01");
        assertNotNull(r, "La réservation ne doit pas être null");
        assertEquals("CONFIRMEE", r.getStatut(),
                "Une nouvelle réservation doit avoir le statut 'CONFIRMEE'");
    }

    /**
     * Test 14 : Vérifier qu'après réservation, le passager a bien 1 réservation.
     */
    @Test
    void testReserverVol_PassagerAUneReservation() {
        vol.planifierVol();
        passager.reserverVol(vol, "2025-05-01");
        assertEquals(1, passager.getMesReservations().size(),
                "Le passager doit avoir 1 réservation");
    }

    /**
     * Test 15 : Vérifier qu'annulerReservation() change le statut à "ANNULEE".
     */
    @Test
    void testAnnulerReservation_StatutAnnulee() {
        vol.planifierVol();
        Reservation r = passager.reserverVol(vol, "2025-05-01");
        assertNotNull(r);
        r.annulerReservation();
        assertEquals("ANNULEE", r.getStatut(),
                "Après annulation, le statut doit être 'ANNULEE'");
    }

    /**
     * Test 16 : On ne peut pas réserver un vol annulé.
     * La méthode doit retourner null.
     */
    @Test
    void testReserverVol_VolAnnuleRetourneNull() {
        vol.planifierVol();
        vol.annulerVol(); // On annule le vol d'abord
        Reservation r = passager.reserverVol(vol, "2025-05-01");
        assertNull(r, "Réserver un vol annulé doit retourner null");
    }

    /**
     * Test 17 : Vérifier que confirmerReservation() fonctionne sur une réservation en attente.
     */
    @Test
    void testConfirmerReservation() {
        vol.planifierVol();
        Reservation r = new Reservation(99, "2025-05-01", "EN_ATTENTE", passager, vol);
        r.confirmerReservation();
        assertEquals("CONFIRMEE", r.getStatut(),
                "La réservation doit passer à 'CONFIRMEE'");
    }

    // =====================================================================
    // TESTS : Gestion des Avions
    // =====================================================================

    /**
     * Test 18 : Un avion sans vol affecté est disponible.
     */
    @Test
    void testAvionDisponible_SansVolAffecte() {
        boolean disponible = avion.verifierDisponibilite("2025-06-01 08:00", "2025-06-01 11:00");
        assertTrue(disponible, "Un avion sans vol affecté doit être disponible");
    }

    /**
     * Test 19 : Un avion avec un vol actif n'est PAS disponible.
     */
    @Test
    void testAvionNonDisponible_AvecVolActif() {
        vol.planifierVol();
        avion.affecterVol(vol); // On affecte l'avion à un vol
        boolean disponible = avion.verifierDisponibilite("2025-06-01 08:00", "2025-06-01 11:00");
        assertFalse(disponible, "Un avion avec un vol actif ne doit pas être disponible");
    }

    /**
     * Test 20 : Vérifier que l'immatriculation est bien enregistrée.
     */
    @Test
    void testCreationAvion_ImmatriculationCorrecte() {
        assertEquals("F-GKXA", avion.getImmatriculation());
    }

    /**
     * Test 21 : Vérifier que la capacité de l'avion est correcte.
     */
    @Test
    void testCreationAvion_CapaciteCorrecte() {
        assertEquals(180, avion.getCapacite(),
                "La capacité de l'A320 doit être 180");
    }

    // =====================================================================
    // TESTS : Gestion des Employés
    // =====================================================================

    /**
     * Test 22 : Vérifier que le rôle d'un pilote contient bien "Pilote".
     */
    @Test
    void testPilote_RoleContientPilote() {
        String role = pilote.obtenirRole();
        assertTrue(role.contains("Pilote"),
                "Le rôle d'un pilote doit contenir le mot 'Pilote'");
    }

    /**
     * Test 23 : Vérifier que le rôle du personnel cabine contient sa qualification.
     */
    @Test
    void testPersonnelCabine_RoleContientQualification() {
        String role = personnelCabine.obtenirRole();
        assertTrue(role.contains("Chef de cabine"),
                "Le rôle doit contenir la qualification 'Chef de cabine'");
    }

    /**
     * Test 24 : Vérifier qu'un pilote affecté à un vol a bien ce vol enregistré.
     */
    @Test
    void testPilote_AffectationVol() {
        vol.planifierVol();
        pilote.affecterVol(vol);
        assertNotNull(pilote.getVolAffecte(),
                "Le pilote doit avoir un vol affecté");
        assertEquals("AF1234", pilote.getVolAffecte().getNumeroVol());
    }

    /**
     * Test 25 : Vérifier qu'un employé ajouté est bien dans la liste globale.
     */
    @Test
    void testAjouterEmploye_DansLaListe() {
        pilote.ajouterEmploye();
        assertEquals(1, Employe.getTousLesEmployes().size(),
                "Il doit y avoir 1 employé dans la liste");
    }
}
