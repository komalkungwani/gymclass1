package gymcom.Repositories;

import java.util.Collection;

import gymcom.example.Models.FitnessCenter;

public interface ICenterRepository {

    public FitnessCenter saveCenter(FitnessCenter center);

    public FitnessCenter getCenterById(int id);

    public boolean deleteCenterById(int id);

    public Collection<FitnessCenter> listAllCenters();
}
