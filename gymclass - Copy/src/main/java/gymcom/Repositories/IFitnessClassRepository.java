package gymcom.Repositories;

import gymcom.example.Models.FitnessClass;

public interface IFitnessClassRepository {

    // Define methods for managing fitness classes
    // e.g., saveClass, getClassById, deleteClassById, listAllClasses, etc.

    public FitnessClass saveClass(FitnessClass fitnessClass);

    public boolean deleteClassById(int classId);

    public FitnessClass updateClassById(int classId, FitnessClass fitnessClass);

    public FitnessClass getClassById(int classId);

}
