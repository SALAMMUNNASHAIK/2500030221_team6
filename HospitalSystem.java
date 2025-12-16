import java.util.Scanner;

public class HospitalSystem {
    public static void main(String[] args) {
        Hospital hospital = new Hospital();
        String patientsCsv = "patients.csv";
        String ratesCsv = "ward_rates.csv";

        hospital.loadWardRates(ratesCsv);
        hospital.loadPatients(patientsCsv);

        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== Hospital Patient Record System ===");
            System.out.println("1. Admit Patient");
            System.out.println("2. Discharge Patient");
            System.out.println("3. List Patient Details");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            String choice = sc.nextLine();

            try {
                switch (choice) {
                    case "1":
    System.out.print("Enter patient name: ");
    String name = sc.nextLine();
    System.out.print("Enter contact number: ");
    String contact = sc.nextLine();
    System.out.print("Enter ward (GENERAL/ICU/PRIVATE): ");
    String ward = sc.nextLine().toUpperCase();
    System.out.print("Enter admit date (yyyy-mm-dd): ");
    String admit = sc.nextLine();
    System.out.print("Does patient have insurance? (y/n): ");
    String ins = sc.nextLine();
    boolean hasIns = ins.equalsIgnoreCase("y");

    hospital.admitPatient(name, contact, ward, admit, hasIns);
    hospital.savePatients(patientsCsv);

    System.out.println("Patient admitted and saved to CSV.");
    break;


                    case "2":
                        System.out.println("---- Discharge Patient ----");
                        System.out.print("Enter patient name to discharge: ");
                        String dname = sc.nextLine();
                        System.out.print("Enter number of days stayed: ");
                        int days = Integer.parseInt(sc.nextLine());

                        double bill = hospital.dischargePatient(dname, days);
                        System.out.println("Final bill after insurance (if any): " + bill);
                        break;

                    case "3":
                        hospital.listPatients();
                        break;

                    case "4":
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (BedUnavailableException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (InvalidPatientStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        hospital.savePatients(patientsCsv);
        sc.close();
        System.out.println("Exiting Hospital Record System. Goodbye!");
    }
}
