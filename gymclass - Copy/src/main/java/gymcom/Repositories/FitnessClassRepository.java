package gymcom.Repositories;

import java.util.concurrent.ConcurrentHashMap;

import gymcom.example.Models.FitnessClass;

public class FitnessClassRepository implements IFitnessClassRepository {
    
    ConcurrentHashMap<Integer, FitnessClass> fitnessClasses ;
    private static FitnessClassRepository instance = null;

    public static FitnessClassRepository getInstance() {
        if (instance == null) {
            instance = new FitnessClassRepository();
        }
        return instance;
    }

    public FitnessClassRepository() {
        this.fitnessClasses = new ConcurrentHashMap<Integer, FitnessClass>();
    }

    @Override
    public FitnessClass saveClass(FitnessClass fitnessClass) {
        // Implementation for saving a fitness class
        this.fitnessClasses.put(fitnessClass.id, fitnessClass);
        return null;
    }

    @Override
    public boolean deleteClassById(int centerId, int classId) {
        // Implementation for deleting a fitness class by ID
        return false;
    }

    @Override
    public FitnessClass updateClassById(int centerId, int classId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateClassById'");
    }

    @Override
    public FitnessClass getClassById(int centerId, int classId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getClassById'");
    }

}
