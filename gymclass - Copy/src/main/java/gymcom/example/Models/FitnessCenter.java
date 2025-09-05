package gymcom.example.Models;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
/*
 * Yes, your current approach using private static AtomicInteger ID_GENERATOR = new AtomicInteger(); is thread-safe.
AtomicInteger.incrementAndGet() is atomic, so even if two threads create FitnessCenter objects at the same time, each will get a unique, incremented id.
There is no risk of duplicate IDs with this code, even under concurrent object creation.
Summary:
Your ID generation is safe for concurrent use and will not create duplicate IDs.
 */
public class FitnessCenter {

    private static AtomicInteger ID_GENERATOR = new AtomicInteger();

    private ConcurrentHashMap<Integer, FitnessClass> classes = new ConcurrentHashMap<>();

    public int maxCapacity;
    
    private final ReentrantLock lock = new ReentrantLock(true);

    public int id;

    public String name;

    public String address;

    public static AtomicInteger getID_GENERATOR() {
        return ID_GENERATOR;
    }

    public static void setID_GENERATOR(AtomicInteger iD_GENERATOR) {
        ID_GENERATOR = iD_GENERATOR;
    }

    public void setClasses(ConcurrentHashMap<Integer, FitnessClass> classes) {
        this.classes = classes;
    }

    public ReentrantLock getLock() {
        return lock;
    }
    
    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public CenterType getCenterType() {
        return centerType;
    }

    public void setCenterType(CenterType centerType) {
        this.centerType = centerType;
    }

    public CenterType centerType;

    public FitnessCenter(String name, String address, CenterType centerType, int maxCapacity) {
        this.id = ID_GENERATOR.incrementAndGet();
        this.name = name;
        this.address = address;
        this.centerType = centerType;
        this.maxCapacity = maxCapacity;
        this.classes = new ConcurrentHashMap<>();
    }   

    public ConcurrentHashMap<Integer, FitnessClass> getClasses() {
        return classes;
    }   
}
