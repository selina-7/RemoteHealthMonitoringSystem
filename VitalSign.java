import java.util.Date;

/**
 * The VitalSign class stores physiological measurements collected
 * from a patient during remote monitoring.
 */
public class VitalSign {

    /** Patient heart rate in beats per minute */
    private float heartRate;

    /** Blood pressure represented as a string (e.g., "120/80") */
    private String bloodPressure;

    /** Body temperature in Celsius */
    private float temperature;

    /** Timestamp when the measurements were taken */
    private Date timestamp;

    /**
     * Constructs a VitalSign object with measurement values.
     *
     * @param heartRate Heart rate value
     * @param bloodPressure Blood pressure reading
     * @param temperature Body temperature
     * @param timestamp Time of measurement
     */
    public VitalSign(float heartRate, String bloodPressure, float temperature, Date timestamp) {
        this.heartRate = heartRate;
        this.bloodPressure = bloodPressure;
        this.temperature = temperature;
        this.timestamp = timestamp;
    }

    public float getHeartRate() { return heartRate; }
    public String getBloodPressure() { return bloodPressure; }
    public float getTemperature() { return temperature; }
    public Date getTimestamp() { return timestamp; }

    /**
     * Analyzes the measurement values to determine if they exceed medical thresholds.
     *
     * @return true if abnormal values are detected, false otherwise
     */
    public boolean analyzeData() {
        return heartRate > 120 || temperature > 38.5;
    }
}