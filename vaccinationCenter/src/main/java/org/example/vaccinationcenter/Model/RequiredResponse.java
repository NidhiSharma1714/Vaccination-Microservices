package org.example.vaccinationcenter.Model;

import org.example.vaccinationcenter.Entity.VaccinationCenter;
import java.util.List;

public class RequiredResponse {

    private VaccinationCenter center;
    private List<Citizen> citizens;

    public VaccinationCenter getCenter() {
        return center;
    }

    public void setCenter(VaccinationCenter center) {
        this.center = center;
    }

    public List<Citizen> getCitizens() {
        return citizens;
    }

    public void setCitizens(List<Citizen> citizens) {
        this.citizens = citizens;
    }
}
