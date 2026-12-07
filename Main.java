import Classes.DirectionClinique;
import Classes.Infirmier;
import Classes.Medecin;
import Classes.PersonnelMedical;
import Classes.ServiceHospitalier;

/**
 * Main
 */
public class Main {
  public static void main(String[] args) {
  DirectionClinique direction = new DirectionClinique();
  Medecin medecin = new Medecin("m", "nom1", 230, "specialite", 65);
	Infirmier infirmier = new Infirmier("i", "nom2", 40, 2);
	direction.recruter(medecin);
	direction.recruter(infirmier);
	ServiceHospitalier service = new ServiceHospitalier("Urgences");
	service.affecterPersonnel(medecin);
	service.affecterPersonnel(infirmier);
	System.out.println(PersonnelMedical.getEffectifTotal());
	medecin.emettreOrdonnance("nomPatient", "medicament");
	direction.auditerCertifications();
	direction.calculerMasseSalariale();
	direction.calculerMasseSalariale(40);

  }

}
