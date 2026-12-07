package Classes;

import java.util.ArrayList;

/**
 * DirectionClinique
 */
public class DirectionClinique {

  protected ArrayList<PersonnelMedical>  PersonnelMedical;

  public void recruter(PersonnelMedical p) {
    this.PersonnelMedical.add(p);
  }

  public void calculerMasseSalariale(){
    // double salaireTotal;
    // return salaireTotal;
  }
  public void calculerMasseSalariale(int tauxChargesPatronales){
    // salaireTotal * 1 + (tauxChargesPatronales/100);
  }

  public void auditerCertifications(){
    for (PersonnelMedical personnel : PersonnelMedical) {
      // if (verifierConformite() == false) {
      //    personnel = renouvelerCertification();
      // }
    }
  }
  
	
}