public class Patient extends Person {
    private String ward;
    private int assignedBed;
    private String admitDate;
    private String dischargeDate;
    private boolean hasInsurance;

    public Patient(String name, String contact, String ward,
                   int assignedBed, String admitDate, boolean hasInsurance) {
        super(name, contact);
        this.ward = ward;
        this.assignedBed = assignedBed;
        this.admitDate = admitDate;
        this.dischargeDate = "";
        this.hasInsurance = hasInsurance;
    }

    public String getWard() { return ward; }
    public int getAssignedBed() { return assignedBed; }
    public String getAdmitDate() { return admitDate; }
    public String getDischargeDate() { return dischargeDate; }
    public boolean hasInsurance() { return hasInsurance; }

    public void setDischargeDate(String date) {
        this.dischargeDate = date;
    }

    public boolean isAdmitted() {
        return dischargeDate.equals("");
    }

    @Override
    public String toString() {
        return name + " | " + ward + " | Bed " + assignedBed +
               " | Admit: " + admitDate +
               (isAdmitted() ? " | In hospital" : " | Discharge: " + dischargeDate) +
               (hasInsurance ? " | Insurance: YES" : " | Insurance: NO");
    }
}
