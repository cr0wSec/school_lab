package ch.heigvd.app;

/**
 * Classe de test
 *
 */
public class App {
  public static void main(String[] args) {
    /** Déclaration variables */
    Professeur pdo = new Professeur("Donini", "Pier", "PDO");
    Professeur cez = new Professeur("Evequoz", "Claude", "CEZ");

    Etudiant jlennon = new Etudiant("Lennon", "John", 1234);
    Etudiant pmccartney = new Etudiant("Mc Cartney", "Paul", 2341);
    Etudiant rstarr = new Etudiant("Starr", "Ringo", 3241);
    Etudiant gharisson = new Etudiant("Harisson", "George", 4321);
    Etudiant rwaters = new Etudiant("Waters", "Roger", 1324);
    Etudiant dgilmour = new Etudiant("Gilmour", "David", 4312);

    Personne[] membres = { pdo, cez, jlennon, pmccartney, rstarr, gharisson, rwaters, dgilmour };

    Lecon tic = new Lecon("TIC", 1, 9, 1, "F06");
    Lecon poo1_1 = new Lecon("POO1", 2, 2, 2, "G02", pdo);
    Lecon poo1_2 = new Lecon("POO1", 2, 5, 2, "H01", pdo);
    Lecon poo1_3 = new Lecon("POO1", 3, 2, 2, "G03", pdo);
    Lecon plp_1 = new Lecon("PLP", 2, 7, 2, "H01", cez);
    Lecon plp_2 = new Lecon("PLP", 3, 8, 3, "H01", cez);

    Groupe il6_1 = new Groupe(1, "IL", 6, jlennon, pmccartney, rstarr, gharisson);
    Groupe ts6_1 = new Groupe(1, "TS", 6, rwaters, dgilmour);

    il6_1.definirLecons(tic, poo1_1, poo1_2, poo1_3, plp_1, plp_2);
    ts6_1.definirLecons(poo1_1, poo1_2, poo1_3);

    /** Affichage */
    System.out.println("-- Membres de l'ecole" + "\n");
    for (Personne personne : membres)
      System.out.println(personne);

    System.out.println("\n-- Horaire du groupe " + il6_1.nom() + " (" + il6_1.nombreEtudiants() + " etudiants)\n");
    System.out.println(il6_1.horaire());

    System.out.println("\n-- Horaire " + pdo + "\n");
    System.out.println(pdo.horaire());
  }
}
