/**
 * Represents a wearable medical device used to collect patient vital data.
 */
public class Wearable {

    /** Device identifier */
    private int deviceId;

    /** Type of wearable device (e.g., smartwatch, ECG patch) */
    private String deviceType;

    public Wearable(int deviceId, String deviceType) {
        this.deviceId = deviceId;
        this.deviceType = deviceType;
    }

    public int getDeviceId() { return deviceId; }
    public String getDeviceType() { return deviceType; }
}