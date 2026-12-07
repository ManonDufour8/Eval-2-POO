package Classes;

/**
 * Infirmier
 */
public class Infirmier extends PersonnelMedical implements Certifiable{
  protected int indiceGrade;
  protected double heuresNuit = 0;

  public Infirmier(String matricule, String nom, double heuresTravaillees, int indiceGrade) {
    super(matricule, nom, heuresTravaillees);
    this.indiceGrade = indiceGrade;
  }

  @Override 
  public void enregistrerGarde(double heures) {
    if (heures > 0) {
      this.heuresNuit = this.heuresNuit + 2;
    }
  }

  public void calculerSalaireMensuel() {
    double salaire = (this.heuresTravaillees * 22 * indiceGrade) + (heuresNuit * 15);
    System.out.println("Votre salaire mensuel est de " + salaire + "€.");
  }

  public boolean verifierConformite(){
    return true;
  };
  
  public void renouvelerCertification(){
    if (verifierConformite() == true) {
      System.out.println("Confirmation de la mise à jour de l'habilitation.");
    }
    else {
      System.out.println("L'habilitation doit être mise à jour.");
    }
  };
	
}