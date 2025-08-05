//Group 2 Section 47399
public class Process {

    int id;
    int arrivalTime;
    int burstTime;
    int remainingTime;
    double turnaroundTime;
    int arrivalTime1;

    public Process(int id, int arrivalTime, int burstTime) {
        this.id = id;
        this.arrivalTime = arrivalTime;
        this.arrivalTime1 = arrivalTime;
        this.burstTime = burstTime;
        this.remainingTime = burstTime;
        this.turnaroundTime = 0;
    }

    // Getters and setters (in case they are needed)

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(int arrivalTime) {
        this.arrivalTime = arrivalTime;

    }

    public int getBurstTime() {
        return burstTime;
    }

    public void setBurstTime(int burstTime) {
        this.burstTime = burstTime;
    }

    public int getRemainingTime() {
        return remainingTime;
    }

    public void setRemainingTime(int remainingTime) {
        this.remainingTime = remainingTime;
    }
    
} //end class

