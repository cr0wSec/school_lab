package ch.heigvd.app;

/**
 * Classe définissant un étudiant et héritant de Personne
 */
public class Etudiant extends Personne {
  private final int _matricule;
  private Groupe _groupe;

  /**
   * Constructeur avec paramètres
   * @param nom le nom de l'étudiant
   * @param prenom le prénom de l'étudiant
   * @param matricule le matricule de l'étudiant
   */
  public Etudiant(String nom, String prenom, int matricule) {
    super(nom, prenom);
    _matricule = matricule;
    _groupe = null;
  }

  /**
   * Permet de définir le groupe auxquel appartient l'étudiant
   * @param groupe le groupe de l'étudiant
   */
  public void definirGroupe(Groupe groupe) {
    _groupe = groupe;
  }

  /**
   * Retourne l'étudiant au format String
   * @return une String représentant l'étudiant
   */
  public String toString() {
    if (_groupe == null)
      return String.format("Etud. %s (#%d)", super.toString(), _matricule);
    else
      return String.format("Etud. %s (#%d) - %s", super.toString(), _matricule, _groupe.nom());
  }
}
