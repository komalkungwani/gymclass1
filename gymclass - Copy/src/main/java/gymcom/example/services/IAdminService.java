package gymcom.example.services;

import java.util.List;

import gymcom.example.Models.CenterType;
import gymcom.example.Models.FitnessCenter;

public interface IAdminService {

    public boolean AddCenter(String name, String location, int max_accommodation, CenterType type);

    public boolean RemoveCenter(int centerId);

    public FitnessCenter GetCenter(int centerId);

    public List<FitnessCenter> ListAllCenters();

}
