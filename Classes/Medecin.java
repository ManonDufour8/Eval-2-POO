package Classes;

/**
 * Medecin
 */
public class Medecin extends PersonnelMedical implements Prescripteur, Certifiable {
  protected String specialite;
  protected double tauxHoraire;

  public Medecin(String matricule, String nom, double heuresTravaillees, String specialite, double tauxHoraire) {
    super(matricule, nom, heuresTravaillees);
    this.specialite = specialite;
    this.tauxHoraire = tauxHoraire;
  }

  public void calculerSalaireMensuel() {
    double salaire = this.heuresTravaillees * this.tauxHoraire;

    if (this.heuresTravaillees > 160) {
      salaire = salaire + 500;
      System.out.println("Votre salaire mensuel est de " + salaire + "€.");
    }
    else {
      System.out.println("Votre salaire mensuel est de " + salaire + "€.");
    }
  }

  public void emettreOrdonnance(String nomPatient, String medicament) {
    System.out.println("Patient: " + nomPatient);
    System.out.println("Medicament: " + medicament);
    System.out.println("Medecin: " + this.nom);
  };
  
  public boolean verifierConformite(){
    if (this.heuresTravaillees <= 220) {
      return true;
    }
    else {
      return false;
    }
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