public class MaintenanceRecord implements java.io.Serializable {

    private Vehicle vehicle;
    private String serviceType;
    private String date;
    private int mileage;
    private double cost;
    private String notes;

    public MaintenanceRecord(Vehicle vehicle, String serviceType,
                             String date, int mileage,
                             double cost, String notes) {

        this.vehicle = vehicle;
        this.serviceType = serviceType;
        this.date = date;
        this.mileage = mileage;
        this.cost = cost;
        this.notes = notes;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public String getServiceType() {
        return serviceType;
    }

    public String getDate() {
        return date;
    }

    public int getMileage() {
        return mileage;
    }

    public double getCost() {
        return cost;
    }

    public String getNotes() {
        return notes;
    }

    @Override
    public String toString() {
        return serviceType + " - " +
                vehicle.getFullName() +
                " - $" + String.format("%.2f", cost);
    }
}
