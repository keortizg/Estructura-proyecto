package application;

import java.io.Serializable;

public class Course implements Serializable {

    private static final long serialVersionUID = 1L;

    private String name;
    private String period;
    private double rating;
    private int pendingTasks;
    private int completeTask;
    private int cutoffs;

    private Task head;
    private Task tail;

    // constructor
    public Course(String name, String period, int cutoffs) {
        this.name = name;
        this.period = period;
        this.cutoffs = cutoffs;
        this.rating = 0.0;
        this.pendingTasks = 0;
        this.completeTask = 0;
        this.head = null;
        this.tail = null;
    }

    public String getName() { return name; }
    public String getPeriod() { return period; }
    public double getRating() { return rating; }
    public int getPendingTasks() { return pendingTasks; }
    public int getCompleteTask() { return completeTask; }
    public int getCutoffs() { return cutoffs; }
    public Task getHead() { return head; }

    public void setName(String name) { this.name = name; }
    public void setPeriod(String period) { this.period = period; }
    public void setCutoffs(int c) { this.cutoffs = c; }

    public void addTask(Task t) {

        if (head == null) {
            head = t;
            tail = t;
        } else {
            tail.next = t;
            t.prev = tail;
            tail = t;
        }

        // Actualiza contadores
        if (t.isStatus())
            completeTask++;
        else
            pendingTasks++;

        calculateRating();
    }

    public void removeTask(Task t) {

        // Actualizar contadores
        if (t.isStatus()) {
            completeTask--;
        } else {
            pendingTasks--;
        }

        // Eliminar de la lista enlazada
        if (t == head) {
            head = t.next;
            if (head != null)
                head.prev = null;
        } else {
            if (t.prev != null)
                t.prev.next = t.next;
            if (t.next != null)
                t.next.prev = t.prev;
        }

        // Si eliminaste la cola
        if (t == tail) {
            tail = t.prev;
        }

        calculateRating();
    }

    public void calculateRating() {
        double weightedSum = 0;
        double totalWeight = 0;

        Task t = head;

        while (t != null) {
            double w = t.getWeith();   // entre 1–100
            totalWeight += w;

            if (t.isStatus()) { // si está entregada
                weightedSum += t.getRating() * (w / 100.0);
            }

            t = t.next;
        }

        // Resultado final
        this.rating = (totalWeight > 0) ? weightedSum : 0;
    }

}
