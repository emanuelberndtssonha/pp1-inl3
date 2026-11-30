package ax.ha.pp1.smarthome.capability;

public interface Lockable{
    void lock();
    void unlock();
    boolean isLocked();
}
