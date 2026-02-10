import java.util.ArrayList;

/*
Bryan Cordero
CEN3024C
2/7/2026
LMS
This class manages the collection of patrons in the Library Management System.
It is used to add, remove, and display patrons.
*/

public class LMS {

    private ArrayList<Patron> patrons;

    public LMS() {
        patrons = new ArrayList<>();
    }

    /*
     addPatron
     Adds a new patron to the LMS if the ID is unique.
     Parameters:
     patron: Patron object
     Return Value:
     boolean indicating success or failure
    */
    public boolean addPatron(Patron patron) {
        for (Patron p : patrons) {
            if (p.getId() == patron.getId()) {
                return false;
            }
        }
        patrons.add(patron);
        return true;
    }

    /*
     removePatron
     Removes a patron using their unique ID number.
     Parameters:
     id: 7-digit patron ID
     Return Value:
     boolean indicating whether removal was successful
    */
    public boolean removePatron(int id) {
        for (Patron p : patrons) {
            if (p.getId() == id) {
                patrons.remove(p);
                return true;
            }
        }
        return false;
    }

    /*
     displayPatrons
     Prints all patrons currently stored in the LMS.
    */
    public void displayPatrons() {
        if (patrons.isEmpty()) {
            System.out.println("No patrons currently in the system.");
            return;
        }

        for (Patron p : patrons) {
            System.out.println(p);
        }
    }
}
