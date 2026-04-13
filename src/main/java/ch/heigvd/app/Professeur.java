package ch.heigvd.app;

import java.util.Arrays;

/**
 * Classe définissant un professeur et héritant de Personne
 */
public class Professeur extends Personne {
  private final String _abreviation;
  private Lecon[] _lecons;

  /**
   * Constructeur avec paramètres
   * @param nom le nom du professeur
   * @param prenom le prénom du professeur
   * @param abreviation l'abréviation du professeur
   */
  public Professeur(String nom, String prenom, String abreviation) {
    super(nom, prenom);
    _abreviation = abreviation;
    _lecons = new Lecon[0];
  }

  /**
   * Permet d'ajouter une leçon au professeur
   * @param lecon la leçon à ajouter
   */
  void ajouterLecon(Lecon lecon) {
    _lecons = Arrays.copyOf(_lecons, _lecons.length + 1);
    _lecons[_lecons.length - 1] = lecon;
  }

  /**
   * Retourne l'abréviation du professeur
   * @return une String qui contient l'abréviation
   */
  public String abreviation() {
    return _abreviation;
  }

  /**
   * Retourne l'horaire du professeur sous forme de String
   * @return une String représentant l'horaire
   */
  public String horaire() {
    return Lecon.horaire(_lecons);
  }

  /**
   * Retourne le professeur représenté par une String
   * @return une String formatée
   */
  public String toString() {
    return String.format("Prof. %s (%s)", super.toString(), _abreviation);
  }
}
