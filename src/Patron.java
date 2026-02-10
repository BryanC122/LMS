/*
Bryan Cordero
CEN3024C
2/7/2026
Patron
This class is meant to represent a single library patron.
It stores information for one individual who is registered in the system.
*/

public class Patron {

    private int id;
    private String name;
    private String address;
    private double overdueFine;

    public Patron(int id, String name, String address, double overdueFine) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.overdueFine = overdueFine;
    }

    public int getId() {
        return id;
    }

    public double getOverdueFine() {
        return overdueFine;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + address + " | Fine: $" + overdueFine;
    }
}
