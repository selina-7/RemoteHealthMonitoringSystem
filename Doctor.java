/**
 * The Doctor class represents a healthcare professional who monitors
 * patient alerts and provides medical recommendations.
 */
public class Doctor {

    /** Unique doctor identifier */
    private int doctorID;

    /** Name of the doctor */
    private String name;

    /** Medical specialty of the doctor */
    private String specialty;

    /**
     * Constructs a Doctor object.
     *
     * @param doctorID Unique ID
     * @param name Doctor name
     * @param specialty Medical specialty field
     */
    public Doctor(int doctorID, String name, String specialty) {
        this.doctorID = doctorID;
        this.name = name;
        this.specialty = specialty;
    }

    public int getDoctorID() { return doctorID; }
    public String getName() { return name; }
    public String getSpecialty() { return specialty; }

    /**
     * Reviews an incoming alert.
     *
     * @param alert Medical alert to be reviewed
     */
    public void reviewAlert(Alert alert) {
        System.out.println("Doctor " + name + " is reviewing alert: " + alert.getMessage());
    }

    /**
     * Generates a medical recommendation based on patient condition.
     *
     * @return A recommendation message
     */
    public String giveRecommendation() {
        return "Patient should rest and drink fluids.";
    }

    /** Schedules a follow-up appointment for the patient. */
    public void scheduleFollowUp() {
        System.out.println("Doctor " + name + " scheduled a follow-up appointment.");
    }
}