public class classstudent {
    int id;
    String name;
    double fees;

    // Constructor
     classstudent(int id, String name, double fees) {
        this.id = id;
        this.name = name;
        this.fees = fees;
    }

    // Method to display details
    void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Fees: " + fees);
    }

    public static void main(String[] args) {

        classstudent s1 = new classstudent(1, "Kiran", 1000);
        classstudent s2 = new classstudent(2, "shashi", 1200);
        classstudent s3 = new classstudent(3, "Bob", 1500);

        s1.display();
        s2.display();
        s3.display();
    }
}
