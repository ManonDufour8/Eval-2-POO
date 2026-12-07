package Classes;
/**
 * PersonnelMedical
 */
public abstract class PersonnelMedical {
  protected String matricule;
  protected String nom;
  protected double heuresTravaillees;
  protected static int effectifTotal = 0;

  public PersonnelMedical(String matricule, String nom) {
    this.matricule = matricule;
    this.nom = nom;
    this.heuresTravaillees = 0;
    effectifTotal = effectifTotal + 1;
    new BadgeAcces();
  }
  
  public PersonnelMedical(String matricule, String nom, double heuresTravaillees) {
    this.matricule = matricule;
    this.nom = nom;
    this.heuresTravaillees = heuresTravaillees;
    effectifTotal = effectifTotal + 1;
    new BadgeAcces();
  }

  public void enregistrerGarde(double heures) {
    if (heures > 0) {
      this.heuresTravaillees = this.heuresTravaillees + heures;
    }
    else {
      System.err.println("La valeur ne peut pas être négative ou nulle");
    }
  }

  public abstract void calculerSalaireMensuel();

  public static int getEffectifTotal() {
    return effectifTotal;
  }
}