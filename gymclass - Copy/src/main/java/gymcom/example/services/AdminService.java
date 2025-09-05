package gymcom.example.services;

import java.util.List;

import gymcom.Repositories.ICenterRepository;
import gymcom.example.Models.CenterType;
import gymcom.example.Models.FitnessCenter;

public class AdminService implements IAdminService 
{
    private final ICenterRepository centerRepository;
    public AdminService(ICenterRepository centerRepository) {
        this.centerRepository = centerRepository;
    }   

    @Override
    public boolean AddCenter(String name, String location, int maxAccommodation, CenterType type) {
        FitnessCenter center = new FitnessCenter(name, location, type, maxAccommodation);
        this.centerRepository.saveCenter(center);
        return true;
    }

    @Override
    public boolean RemoveCenter(int centerId) {
        return this.centerRepository.deleteCenterById(centerId); 
    }

    @Override
    public FitnessCenter GetCenter(int centerId) {
        return this.centerRepository.getCenterById(centerId);
    }

    @Override
    public List<FitnessCenter> ListAllCenters() {
        return this.centerRepository.listAllCenters().stream().toList();
    }

}
