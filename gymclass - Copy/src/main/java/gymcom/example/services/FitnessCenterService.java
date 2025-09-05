package gymcom.example.services;

import java.time.LocalDateTime;

import gymcom.Repositories.ICenterRepository;
import gymcom.Repositories.IFitnessClassRepository;
import gymcom.example.Exceptions.InvalidException;
import gymcom.example.Helpers.ClassValidator;
import gymcom.example.Models.FitnessCenter;
import gymcom.example.Models.FitnessClass;

public class FitnessCenterService implements IFitnessCenterService {
    private final ICenterRepository centerRepository;
    private final IFitnessClassRepository classRepository;
    public FitnessCenterService(ICenterRepository centerRepository, IFitnessClassRepository classRepository) {
        this.centerRepository = centerRepository;
        this.classRepository = classRepository;
    }

    @Override
    public FitnessClass addClass(int centerId, int instructorId, String className, int dayofweek, LocalDateTime starthour,
            LocalDateTime endhour, int maxCapacity) 
    {

        if(this.centerRepository.getCenterById(centerId) == null) 
        {
            throw new InvalidException("Center does not exist");
        }

        FitnessCenter center = this.centerRepository.getCenterById(centerId);

        synchronized (center) 
        {
        
            if(!ClassValidator.isValidClassSchedule(starthour, endhour))
        {
            throw new InvalidException("Invalid class schedule");
        }

        FitnessClass newClass = new FitnessClass(centerId, instructorId, className, maxCapacity, maxCapacity, starthour, endhour, dayofweek);
        return this.classRepository.saveClass(newClass);
        }
       
    }

    @Override
    public boolean removeClass(int centerId, int classId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'removeClass'");
    }

    @Override
    public boolean updateClass(int centerId, int classId, String className, FitnessClass updatedClass) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateClass'");
    }

}
