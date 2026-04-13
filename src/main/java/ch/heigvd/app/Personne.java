package ch.heigvd.app;

/**
 * Classe définissant une personne
 */
public class Personne {
  private final String _nom;
  private final String _prenom;

  /**
   * Constructeur avec paramètres
   * @param nom le nom de la personne
   * @param prenom le prénom de la personne
   */
  public Personne(String nom, String prenom) {
    _nom = nom;
    _prenom = prenom;
  }

  /**
   * Retourne la personne représentée par une String
   * @return une String formatée
   */
  public String toString() {
    return String.format("%s %s", _prenom, _nom);
  }
}
