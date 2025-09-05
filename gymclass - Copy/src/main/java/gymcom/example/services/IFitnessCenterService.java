package gymcom.example.services;

import java.time.LocalDateTime;

import gymcom.example.Models.FitnessClass;

public interface IFitnessCenterService {

    public FitnessClass addClass(int centerId, int instructorId, String className, int dayofweek, LocalDateTime starthour, LocalDateTime endhour, int maxCapacity);

    public boolean removeClass(int centerId, int classId);

    public boolean updateClass(int centerId, int classId, String className, FitnessClass updatedClass);
}
