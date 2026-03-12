import java.util.*;

class Complaint {
    long id;
    String user;
    String category;
    String description;
    String status;

    Complaint(long id, String user, String category, String description) {
        this.id = id;
        this.user = user;
        this.category = category;
        this.description = description;
        this.status = "Pending";
    }
}

public class IssueReportingSystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Complaint> complaints = new ArrayList<>();
    static String currentUser = "";
    static String role = "";

    public static void main(String[] args) {

        System.out.println("===== Digital Platform for Issue Reporting =====");

        login();

        if(role.equals("student")) {
            studentDashboard();
        }
        else if(role.equals("admin")) {
            adminDashboard();
        }

    }

    static void login() {

        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        System.out.print("Role (student/admin): ");
        String r = sc.nextLine();

        if(r.equalsIgnoreCase("admin") && username.equals("abhiram") && password.equals("admin123")) {
            currentUser = username;
            role = "admin";
        }
        else if(r.equalsIgnoreCase("student") && username.equals("student1") && password.equals("123")) {
            currentUser = username;
            role = "student";
        }
        else {
            System.out.println("Invalid Credentials");
            System.exit(0);
        }

    }

    static void studentDashboard() {

        while(true) {

            System.out.println("\n--- Student Dashboard ---");
            System.out.println("1. Submit Complaint");
            System.out.println("2. Track Complaints");
            System.out.println("3. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:
                    submitComplaint();
                    break;

                case 2:
                    trackComplaints();
                    break;

                case 3:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");

            }
        }

    }

    static void submitComplaint() {

        System.out.println("\nEnter Category:");
        System.out.println("Water / Internet / Hostel / Cleanliness / Bullying / Food / Electricity / Other");

        String category = sc.nextLine();

        System.out.print("Describe Problem: ");
        String desc = sc.nextLine();

        Complaint c = new Complaint(System.currentTimeMillis(), currentUser, category, desc);

        complaints.add(c);

        System.out.println("Complaint Submitted Successfully");

    }

    static void trackComplaints() {

        System.out.println("\n--- Your Complaints ---");

        for(Complaint c : complaints) {
            if(c.user.equals(currentUser)) {
                System.out.println("ID: " + c.id);
                System.out.println("Category: " + c.category);
                System.out.println("Status: " + c.status);
                System.out.println("----------------------");
            }
        }

    }

    static void adminDashboard() {

        while(true) {

            System.out.println("\n--- Admin Dashboard ---");
            System.out.println("1. View Complaints");
            System.out.println("2. Update Status");
            System.out.println("3. Delete Complaint");
            System.out.println("4. Exit");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:
                    viewComplaints();
                    break;

                case 2:
                    updateStatus();
                    break;

                case 3:
                    deleteComplaint();
                    break;

                case 4:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }

        }

    }

    static void viewComplaints() {

        for(Complaint c : complaints) {

            System.out.println("\nID: " + c.id);
            System.out.println("User: " + c.user);
            System.out.println("Category: " + c.category);
            System.out.println("Description: " + c.description);
            System.out.println("Status: " + c.status);

        }

    }

    static void updateStatus() {

        System.out.print("Enter Complaint ID: ");
        long id = sc.nextLong();
        sc.nextLine();

        for(Complaint c : complaints) {

            if(c.id == id) {

                System.out.println("Enter New Status (Pending / In Progress / Resolved): ");
                String s = sc.nextLine();

                c.status = s;

                System.out.println("Status Updated");
                return;
            }
        }

        System.out.println("Complaint not found");

    }

    static void deleteComplaint() {

        System.out.print("Enter Complaint ID: ");
        long id = sc.nextLong();

        for(int i=0;i<complaints.size();i++) {

            if(complaints.get(i).id == id) {

                complaints.remove(i);

                System.out.println("Complaint Deleted");
                return;

            }

        }

        System.out.println("Complaint not found");

    }

}