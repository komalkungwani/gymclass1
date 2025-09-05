package gymcom.Repositories;

import java.util.concurrent.ConcurrentHashMap;

import gymcom.example.Models.FitnessCenter;

public class CenterRepository implements ICenterRepository{
    ConcurrentHashMap<Integer, FitnessCenter> centers = new ConcurrentHashMap<Integer, FitnessCenter>();
    
    private static CenterRepository instance = null;

    public static CenterRepository getInstance() {
        if (instance == null) {
            instance = new CenterRepository();
        }
        return instance;
    }

    public CenterRepository() {
        this.centers = new ConcurrentHashMap<Integer, FitnessCenter>();
    }   

    @Override
    public FitnessCenter saveCenter(FitnessCenter center) {
        this.centers.put(center.id, center);
        return center;
    }

    @Override
    public FitnessCenter getCenterById(int id) {
        return centers.get(id);
    }

    @Override
    public boolean deleteCenterById(int id) {
        if (centers.containsKey(id)) {
            centers.remove(id);
            return true;
        }
        return false;
    }

    @Override
    public java.util.Collection<FitnessCenter> listAllCenters() {
        return centers.values();
    }
}
