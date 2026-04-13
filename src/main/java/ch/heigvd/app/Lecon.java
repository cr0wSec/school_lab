package ch.heigvd.app;

public class Lecon {
  private static final int JOURS_SEMAINE = 5;
  private static final int PERIODES_PAR_JOUR = 11;
  private static final String[] PERIODES = { "8:30", "9:15", "10:25", "11:15", "12:00", "13:15", "14:00", "14:55",
      "15:45", "16:35", "17:20" };
  private static final String[] JOURS = { "Lun", "Mar", "Mer", "Jeu", "Ven" };

  private static final int TAILLE_JOUR = 13;
  private static final int TAILLE_PERIODE = 5;

  private final String _matiere;
  private final int _jourSemaine;
  private final int _periodeDebut;
  private final int _duree;
  private final String _salle;
  private Professeur _enseignant;

  public Lecon(String matiere, int jourSemaine, int periodeDebut, int duree, String salle) {
    _matiere = matiere;
    _jourSemaine = jourSemaine;
    _periodeDebut = periodeDebut;
    _duree = duree;
    _salle = salle;
  }

  public Lecon(String matiere, int jourSemaine, int periodeDebut, int duree, String salle, Professeur enseignant) {
    this(matiere, jourSemaine, periodeDebut, duree, salle);
    _enseignant = enseignant;
    enseignant.ajouterLecon(this);
  }

  public static String horaire(Lecon[] lecons) {
    int[][] etatsPeriodes = new int[PERIODES_PAR_JOUR][JOURS_SEMAINE];
    String[][] titresPeriodes = new String[PERIODES_PAR_JOUR][JOURS_SEMAINE];
    for (Lecon lecon : lecons) {
      titresPeriodes[lecon._periodeDebut][lecon._jourSemaine] = String.format("%-" + (TAILLE_JOUR - 8) + "s %3s %3s",
          lecon._matiere, lecon._salle, (lecon._enseignant != null ? lecon._enseignant.abreviation() : ""));
      for (int i = 0; i < lecon._duree; i++) {
        etatsPeriodes[lecon._periodeDebut + i][lecon._jourSemaine] = lecon._duree - i;
      }
    }

    StringBuilder horaire = new StringBuilder(" ".repeat(TAILLE_PERIODE));
    horaire.append('|');
    for (String jour : JOURS) {
      horaire.append(String.format(" %-" + (TAILLE_JOUR - 1) + "s|", jour));
    }
    horaire.append('\n').append(separateur(new int[JOURS_SEMAINE]));

    for (int p = 0; p < PERIODES_PAR_JOUR; p++) {
      horaire.append(String.format("%" + TAILLE_PERIODE + "s", PERIODES[p])).append('|');
      for (int j = 0; j < JOURS_SEMAINE; j++) {
        if (titresPeriodes[p][j] != null)
          horaire.append(titresPeriodes[p][j]);
        else
          horaire.append(" ".repeat(TAILLE_JOUR));
        horaire.append('|');
      }
      horaire.append('\n');
      horaire.append(separateur(etatsPeriodes[p]));
    }
    return horaire.toString();
  }

  private static String separateur(int[] etatsPeriodeP) {
    StringBuilder separator = new StringBuilder();
    separator.append(" ".repeat(TAILLE_PERIODE)).append('|');
    for (int j = 0; j < JOURS_SEMAINE; j++) {
      if (etatsPeriodeP[j] <= 1)
        separator.append("-".repeat(TAILLE_JOUR));
      else
        separator.append(" ".repeat(TAILLE_JOUR));
      separator.append('|');
    }
    return separator.append('\n').toString();
  }
}
