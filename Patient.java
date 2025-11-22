/**
 * The Patient class represents an individual receiving remote health monitoring services.
 * It stores basic patient information and supports sending health data
 * and receiving doctor recommendations.
 */
public class Patient {

    /** Unique identifier for the patient */
    private int patientID;

    /** Name of the patient */
    private String name;

    /** Medical condition or diagnosis of the patient */
    private String condition;

    /**
     * Constructs a Patient object with basic identification information.
     *
     * @param patientID Unique patient ID
     * @param name Patient name
     * @param condition Medical condition or diagnosis
     */
    public Patient(int patientID, String name, String condition) {
        this.patientID = patientID;
        this.name = name;
        this.condition = condition;
    }

    public int getPatientID() {
        return patientID;
    }

    public String getName() {
        return name;
    }

    public String getCondition() {
        return condition;
    }

    /**
     * Sends a vital sign measurement to the remote health monitoring system.
     *
     * @param vitalSign Vital sign object containing measurement data
     */
    public void sendData(VitalSign vitalSign) {
        System.out.println("Patient " + name + " sent data to the system.");
    }

    /**
     * Displays a medical recommendation received from a doctor.
     *
     * @param recommendation Recommendation text
     */
    public void showRecommendation(String recommendation) {
        System.out.println("Recommendation for patient " + name + ": " + recommendation);
    }
}