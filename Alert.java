/**
 * The Alert class represents a medical warning generated when
 * abnormal physiological data is detected.
 */
public class Alert {

    /** Unique identifier for the alert */
    private int alertID;

    /** The alert message describing the issue */
    private String message;

    /** Status of the alert (e.g., active, resolved) */
    private String status;

    /**
     * Constructs an Alert object.
     *
     * @param alertID Unique alert identifier
     * @param message Description of the alert
     * @param status Alert state
     */
    public Alert(int alertID, String message, String status) {
        this.alertID = alertID;
        this.message = message;
        this.status = status;
    }

    public int getAlertID() { return alertID; }
    public String getMessage() { return message; }
    public String getStatus() { return status; }

    /**
     * Notifies a doctor about the alert.
     *
     * @param doctor The doctor who will receive the alert
     */
    public void notifyDoctor(Doctor doctor) {
        System.out.println("Doctor " + doctor.getName() + " has been notified: " + message);
    }

    /** Marks the alert as resolved in the system. */
    public void resolveAlert() {
        this.status = "resolved";
        System.out.println("Alert " + alertID + " is resolved.");
    }
}