import java.io.*;
import java.util.ArrayList;

public class Hospital {

    private ArrayList<Patient> patients = new ArrayList<Patient>();
    private int generalBeds = 0;
    private int icuBeds = 0;
    private int privateBeds = 0;

    private double generalRate = 1000;
    private double icuRate = 3000;
    private double privateRate = 5000;

    public void loadWardRates(String fileName) {
        try {
            File f = new File(fileName);
            if (!f.exists()) return;

            BufferedReader br = new BufferedReader(new FileReader(f));
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().length() == 0) continue;
                // ward,rate
                String[] parts = line.split(",");
                String ward = parts[0];
                double rate = Double.parseDouble(parts[1]);
                if (ward.equalsIgnoreCase("GENERAL")) generalRate = rate;
                if (ward.equalsIgnoreCase("ICU")) icuRate = rate;
                if (ward.equalsIgnoreCase("PRIVATE")) privateRate = rate;
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Cannot load ward rates: " + e.getMessage());
        }
    }

    // patients.csv : name,contact,ward,bed,admitDate,dischargeDate,hasInsurance
    public void loadPatients(String fileName) {
        try {
            File f = new File(fileName);
            if (!f.exists()) return;

            BufferedReader br = new BufferedReader(new FileReader(f));
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().length() == 0) continue;
                String[] p = line.split(",");
                String name = p[0];
                String contact = p[1];
                String ward = p[2];
                int bed = Integer.parseInt(p[3]);
                String admit = p[4];
                String discharge = p[5];
                boolean hasIns = Boolean.parseBoolean(p[6]);

                Patient patient = new Patient(name, contact, ward, bed, admit, hasIns);
                if (!discharge.equals("")) {
                    patient.setDischargeDate(discharge);
                }
                patients.add(patient);

                if (ward.equalsIgnoreCase("GENERAL") && bed > generalBeds) generalBeds = bed;
                if (ward.equalsIgnoreCase("ICU") && bed > icuBeds) icuBeds = bed;
                if (ward.equalsIgnoreCase("PRIVATE") && bed > privateBeds) privateBeds = bed;
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Cannot load patients: " + e.getMessage());
        }
    }

    public void savePatients(String fileName) {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(fileName));
            for (Patient p : patients) {
                pw.println(p.getName() + "," + p.getContact() + "," +
                           p.getWard() + "," + p.getAssignedBed() + "," +
                           p.getAdmitDate() + "," + p.getDischargeDate() + "," +
                           p.hasInsurance());
            }
            pw.close();
        } catch (Exception e) {
            System.out.println("Cannot save patients: " + e.getMessage());
        }
    }

    // ---------- core operations ----------

    public void admitPatient(String name, String contact, String ward,
                             String admitDate, boolean hasInsurance)
            throws BedUnavailableException {

        int used = 0;
        int capacity = 0;

        if (ward.equalsIgnoreCase("GENERAL")) {
            used = generalBeds; capacity = 10;
        } else if (ward.equalsIgnoreCase("ICU")) {
            used = icuBeds; capacity = 5;
        } else if (ward.equalsIgnoreCase("PRIVATE")) {
            used = privateBeds; capacity = 3;
        }

        if (used >= capacity) {
            throw new BedUnavailableException("No beds available in " + ward);
        }

        int bedNo = used + 1;
        if (ward.equalsIgnoreCase("GENERAL")) generalBeds = bedNo;
        if (ward.equalsIgnoreCase("ICU")) icuBeds = bedNo;
        if (ward.equalsIgnoreCase("PRIVATE")) privateBeds = bedNo;

        Patient p = new Patient(name, contact, ward.toUpperCase(), bedNo, admitDate, hasInsurance);
        patients.add(p);
    }

    public Patient findPatient(String name) {
        for (Patient p : patients) {
            if (p.getName().equalsIgnoreCase(name)) return p;
        }
        return null;
    }

    public double dischargePatient(String name, int daysStayed)
            throws InvalidPatientStateException {

        Patient p = findPatient(name);
        if (p == null) {
            throw new InvalidPatientStateException("Patient not found");
        }
        if (!p.isAdmitted()) {
            throw new InvalidPatientStateException("Already discharged");
        }

        p.setDischargeDate("2025-01-02"); // simple value

        double rate = 0;
        if (p.getWard().equals("GENERAL")) rate = generalRate;
        if (p.getWard().equals("ICU")) rate = icuRate;
        if (p.getWard().equals("PRIVATE")) rate = privateRate;

        BillingStrategy strategy;
        if (p.hasInsurance()) {
            strategy = new InsuranceBillingStrategy();
        } else {
            strategy = new StandardBillingStrategy();
        }

        return strategy.calculateBill(rate, daysStayed, p.hasInsurance());
    }

    public void listPatients() {
        System.out.println("--- Patient Details ---");
        for (Patient p : patients) {
            System.out.println(p);
        }
    }
}
