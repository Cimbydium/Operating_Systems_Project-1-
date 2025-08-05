//Group 2 Section 47399
import java.util.*;
import javax.swing.JTextPane;

class ProcessSimulation {

    private static final int TIME_QUANTUM = 2;
    private static double totalTime = 0;

    public ArrayList<String> scheduleProcesses(ArrayList<Process> processes) {
        Queue<Process> readyQueue = new PriorityQueue<>(Comparator.comparingInt(p -> p.arrivalTime1));
        ArrayList<String> timeline = new ArrayList<>();
        int currentTime = 0;
        int completedProcesses = 0;

        while (completedProcesses < processes.size()) {
            for (Process process : processes) {
                if (process.arrivalTime <= currentTime && process.remainingTime > 0 && !readyQueue.contains(process)) {
                    readyQueue.add(process);
                }
            }

            if (readyQueue.isEmpty()) {
                currentTime++;
                continue;
            }

            Process currentProcess = readyQueue.poll();
            int executionTime = Math.min(currentProcess.remainingTime, TIME_QUANTUM);
            currentProcess.remainingTime -= executionTime;
            currentTime += executionTime;

            if (currentProcess.remainingTime == 0) { // finish
                currentProcess.turnaroundTime = currentTime - currentProcess.arrivalTime;
                //  timeline.add((currentTime - executionTime) + "-" + currentTime + "    P" + currentProcess.id + "ed");
                timeline.add(String.format("%-10s %5s", (currentTime - executionTime) + "-" + currentTime, "P" + currentProcess.id + (currentProcess.remainingTime == 0 ? "ed" : "")));

                completedProcesses++;
            } else {
                // timeline.add((currentTime - executionTime) + "-" + currentTime + "    P" + currentProcess.id);
                timeline.add(String.format("%-10s %-5s", (currentTime - executionTime) + "-" + currentTime, "P" + currentProcess.id));

                currentProcess.arrivalTime1 = currentTime;
            }
        }

        totalTime = (double) currentTime;
        return timeline;
    }


    
    
    public void DisplayResults(ArrayList<String> timeline, ArrayList<Process> processes, JTextPane jTextPane) {

        StringBuilder output = new StringBuilder();

        // Print number of processes
        output.append("\nNumber of processes = " + processes.size() + "\n");

        // Print process names
        output.append(" (");
        for (int i = 0; i < processes.size(); i++) {
            output.append("P" + (i + 1));
            if (i < processes.size() - 1) {
                output.append(", ");
            }
        }
        output.append(")\n");

        // Print arrival and burst times
        output.append("Arrival times and burst times as follows:\n");
        for (Process process : processes) {
            output.append("P" + process.id + ": Arrival time = " + process.arrivalTime + ", Burst time = " + process.burstTime + "\n");
        }

        // Print scheduling algorithm details
        output.append("\nScheduling Algorithm: Round Robin (Time Quantum = " + TIME_QUANTUM + ")\n");
        output.append("Time  Process\n");
        for (String timeEntry : timeline) {
            output.append(timeEntry + "\n");
        }

        // Calculate performance metrics
        double totalTurnaroundTime = 0;
        double totalBurstTime = 0;
        for (Process process : processes) {
            totalTurnaroundTime += process.turnaroundTime;
            totalBurstTime += process.burstTime;
        }
        double averageTurnaroundTime = totalTurnaroundTime / processes.size();

        double totalWaitingTime = 0;
        for (Process process : processes) {
            totalWaitingTime += (process.turnaroundTime - process.burstTime);
        }
        double averageWaitingTime = totalWaitingTime / processes.size();
        double cpuUtilization = (totalBurstTime / totalTime) * 100;

        // Append performance metrics to output
        output.append("\nPerformance Metrics:\n");
        output.append(String.format("Average Turnaround Time: %.2f\n", averageTurnaroundTime));
        output.append(String.format("Average Waiting Time: %.2f\n", averageWaitingTime));
        output.append(String.format("CPU Utilization: %.2f%%\n", cpuUtilization));

        // Set the text of JTextPane
        jTextPane.setText(output.toString());
    }
}