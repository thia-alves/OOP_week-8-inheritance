package ie.atu.oop.week2;

public class Main {
    public static void main(String[] args) {

        Ticket standard = new Ticket("Summer Concert", "Alice", 50);

        StudentTicket student = new StudentTicket("Summer Concert", "Bob", 50, "S12345");

        VIPTicket vip = new VIPTicket("Summer Concert", "Charlie", 50);

        System.out.println("Event: " + standard.getEventName());

        System.out.printf("Standard Ticket - %s: €%.2f%n",
                standard.getHolderName(), standard.calculatePrice());

        System.out.printf("Student Ticket - %s: €%.2f%n",
                student.getHolderName(), student.calculatePrice());

        System.out.printf("VIP Ticket - %s: €%.2f%n",
                vip.getHolderName(), vip.calculatePrice());

        System.out.println("Student ID: " + student.getStudentId());
        System.out.println("Benefits: " + vip.getBenefits());

        // Task 5 - Test with a base price of €80

        Ticket standard80 = new Ticket("Summer Concert", "Alice", 80);

        StudentTicket student80 = new StudentTicket("Summer Concert", "Bob", 80, "S12345");

        VIPTicket vip80 = new VIPTicket("Summer Concert", "Charlie", 80);

        System.out.println();
        System.out.println("Testing with a base price of €80");

        System.out.printf("Standard Ticket - %s: €%.2f%n",
                standard80.getHolderName(), standard80.calculatePrice());

        System.out.printf("Student Ticket - %s: €%.2f%n",
                student80.getHolderName(), student80.calculatePrice());

        System.out.printf("VIP Ticket - %s: €%.2f%n",
                vip80.getHolderName(), vip80.calculatePrice());
    }
}