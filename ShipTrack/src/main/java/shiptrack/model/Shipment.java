package shiptrack.model;

public class Shipment {
    public String shipmentId;
    public String customerId;
    public String driverId;
    public String destination;
    public String status;

    // Save to file:shipmentId|customerId|driverId|destination|status
    public String toLine() {
        return shipmentId + "|" + customerId + "|" + driverId + "|" + destination + "|" + status;
    }

  
    public static Shipment fromLine(String line) {
        try {
            String[] p = line.split("\\|");
            Shipment s = new Shipment();
            s.shipmentId  = p[0];
            s.customerId  = p[1];
            s.driverId    = p[2];
            s.destination = p[3];
            s.status      = p[4];
            return s;
        } catch (Exception e) {
            System.out.println("Warning: could not parse shipment line: " + line);
            return null; 
        }
    }
}
