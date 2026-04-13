package ch.heigvd.app;

import java.util.Arrays;

/**
 * Classe définissant un groupe
 */
public class Groupe {
  private final int _numero;
  private final String _orientation;
  private final int _semestre;
  private final Etudiant[] _etudiants;
  private Lecon[] _lecons;

  /**
   * Constructeur avec paramètres
   * @param numero le numéro du groupe
   * @param orientation le nom de l'orientation
   * @param semestre le semestre
   * @param etudiants un tableau d'étudiants
   */
  public Groupe(int numero, String orientation, int semestre, Etudiant... etudiants) {
    _numero = numero;
    _orientation = orientation;
    _semestre = semestre;
    _etudiants = etudiants;
    _lecons = new Lecon[0];
    for (Etudiant e : _etudiants)
      e.definirGroupe(this);
  }

  /**
   * Retourne l'horaire du groupe sous forme de String
   * @return l'horaire au format String
   */
  public String horaire() {
    return Lecon.horaire(_lecons);
  }

  /**
   * Retourne le nom du groupe avec un certain format
   * @return le nom du groupe formaté
   */
  public String nom() {
    return String.format("%s%d-%d", _orientation, _semestre, _numero);
  }

  /**
   * Retourne le nombre d'étudiants dans le groupe
   * @return le nombre d'étudiants
   */
  public int nombreEtudiants() {
    return _etudiants.length;
  }

  /**
   * Permet de définir les leçons auxquelles participe le groupe
   * @param lecons un tableau de leçons
   */
  public void definirLecons(Lecon... lecons) {
    _lecons = Arrays.copyOf(lecons, lecons.length);
  }

}
