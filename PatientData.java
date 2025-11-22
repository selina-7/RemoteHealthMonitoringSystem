import java.util.Date;

/**
 * Stores patient vital sign history along with related alerts.
 */
public class PatientData {

    /** String representation of the patient's vital measurements */
    private String vitalSigns;

    /** Timestamp of the recorded data */
    private Date timestamp;

    /** Alert associated with this data record (if any) */
    private Alert alert;

    public PatientData(String vitalSigns, Date timestamp, Alert alert) {
        this.vitalSigns = vitalSigns;
        this.timestamp = timestamp;
        this.alert = alert;
    }

    public String getVitalSigns() { return vitalSigns; }
    public Date getTimestamp() { return timestamp; }
    public Alert getAlert() { return alert; }
}