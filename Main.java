/**
 * Demonstrates the workflow of the remote health monitoring system.
 * Simulates a patient generating vital data, triggering an alert,
 * and receiving a doctor's recommendation.
 */
public class Main {

    public static void main(String[] args) {

        Patient p = new Patient(1, "John Doe", "Cardiac");
        Doctor d = new Doctor(1, "Dr. Smith", "Cardiology");

        VitalSign v = new VitalSign(130, "150/100", 38.9f, new java.util.Date());
        boolean abnormal = v.analyzeData();

        if (abnormal) {
            Alert alert = new Alert(10, "High heart rate detected!", "active");
            alert.notifyDoctor(d);
            d.reviewAlert(alert);

            String rec = d.giveRecommendation();
            p.showRecommendation(rec);

            alert.resolveAlert();
        } else {
            System.out.println("Data normal. Stored.");
        }
    }
}