package ax.ha.pp1.smarthome.capability;

public interface Openable {
    void open();
    void close();
    void setOpenPercentage(int percent);
    int getOpenPercentage();
}
