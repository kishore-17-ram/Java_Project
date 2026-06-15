package Project;

import java.util.Scanner;

public class ParcelTrackingMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ParcelDAO dao = new ParcelDAO();
        int choice;

        do {
            System.out.println("\n--- PARCEL TRACKING SYSTEM ---");
            System.out.println("1. Enter Parcel Details");
            System.out.println("2. Show Status");
            System.out.println("3. Update Status");
            System.out.println("4. Delivery Estimation");
            System.out.println("5. View All Parcel Details");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Parcel ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Source: ");
                    String src = sc.nextLine();

                    System.out.print("Enter Destination: ");
                    String dest = sc.nextLine();

                    System.out.print("Enter Delivery Days: ");
                    int days = sc.nextInt();

                    dao.addParcel(id, src, dest, days);
                    break;

                case 2:
                    dao.showStatus();
                    break;

                case 3:
                    sc.nextLine();
                    System.out.print("Enter New Status: ");
                    String status = sc.nextLine();
                    dao.updateStatus(status);
                    break;

                case 4:
                    dao.estimateDelivery();
                    break;

                case 5:
                    dao.viewParcel();
                    break;

                case 6:
                    System.out.println("Exiting System...");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        } while (choice != 6);

        sc.close();
    }
}


