package Classes;

import java.util.ArrayList;

/**
 * ServiceHospitalier
 */
public class ServiceHospitalier {

	protected String nomService;
	protected ArrayList<PersonnelMedical> PersonnelMedical;

	public ServiceHospitalier(String nomService){
	  this.nomService = nomService;
	}


	public void affecterPersonnel(PersonnelMedical p) {
	  this.PersonnelMedical.add(p);
	}
}
