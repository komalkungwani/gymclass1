package gymcom.example.Models;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.util.concurrent.atomic.AtomicInteger;

public class FitnessClass {

    private static final AtomicInteger ID_GENERATOR = new AtomicInteger();

    public int id;

    public int instructorId;

    public String name;

    public static AtomicInteger getIdGenerator() {
        return ID_GENERATOR;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getInstructorId() {
        return instructorId;
    }

    public void setInstructorId(int instructorId) {
        this.instructorId = instructorId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDayofweek() {
        return dayofweek;
    }

    public void setDayofweek(int dayofweek) {
        this.dayofweek = dayofweek;
    }

    public LocalDateTime getStarthour() {
        return starthour;
    }

    public void setStarthour(LocalDateTime starthour) {
        this.starthour = starthour;
    }

    public LocalDateTime getEndhour() {
        return endhour;
    }

    public void setEndhour(LocalDateTime endhour) {
        this.endhour = endhour;
    }

    public int getFitnessCenterId() {
        return fitnessCenterId;
    }

    public void setFitnessCenterId(int fitnessCenterId) {
        this.fitnessCenterId = fitnessCenterId;
    }

    public int getMaxParticipants() {
        return maxParticipants;
    }

    public void setMaxParticipants(int maxParticipants) {
        this.maxParticipants = maxParticipants;
    }

    public int getCurrentParticipants() {
        return currentParticipants;
    }

    public void setCurrentParticipants(int currentParticipants) {
        this.currentParticipants = currentParticipants;
    }

    // 0=Sunday, 1=Monday, ..., 6=Saturday
    public int dayofweek;

    public LocalDateTime starthour;

    public LocalDateTime endhour;

    public int fitnessCenterId;

    public int maxParticipants;

    private int currentParticipants;

    public FitnessClass(int fitnessCenterId, int instructorId, String name, int duration, int maxParticipants,
        LocalDateTime starthour, LocalDateTime endhour, int dayofweek) {
        this.id = ID_GENERATOR.incrementAndGet();
        this.instructorId = instructorId;
        this.name = name;
        this.maxParticipants = maxParticipants;
        this.fitnessCenterId = fitnessCenterId;
        this.starthour = starthour;
        this.endhour = endhour; 
        this.dayofweek = dayofweek;
        this.currentParticipants = 0;
    }

    // not recommended for production use, just for demo purposes
    // as here we are checking a condition and then updating the value based on that
    // condition so between the check and the update if another thread comes in
    // then it can cause issues
    // so ideally we should use locks or synchronized blocks    
    // we can use atomic integer when there is just a single operation like
    // incrementing or decrementing a value
    // currentParticipants as atomic integer
    // public boolean addParticipantUsingAtomicInteger() {
    //     if (currentParticipants.get() < maxParticipants) {
    //         currentParticipants.incrementAndGet();
    //         return true;
    //     }
    //     return false; // Class is full
    // }

    public boolean addParticipant() {
        synchronized (this) {
            if (this.currentParticipants < this.maxParticipants) {
                this.currentParticipants++;
                return true;
            }
            return false; // Class is full
        }
    }
}
