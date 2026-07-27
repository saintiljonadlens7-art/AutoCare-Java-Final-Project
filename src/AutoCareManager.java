import java.util.ArrayList;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

public class AutoCareManager {

    private ArrayList<Vehicle> vehicles;
    private ArrayList<MaintenanceRecord> records;

    public AutoCareManager() {
        vehicles = new ArrayList<>();
        records = new ArrayList<>();

        if (!loadData()) {
            loadSampleData();
        }
    }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
        saveData();
    }

    public void removeVehicle(Vehicle vehicle) {
        vehicles.remove(vehicle);

        // Remove maintenance records connected to the vehicle
        records.removeIf(record -> record.getVehicle() == vehicle);

        saveData();
    }

    public void saveChanges() {
        saveData();
    }

    public ArrayList<Vehicle> getVehicles() {
        return vehicles;
    }

    public void addMaintenanceRecord(MaintenanceRecord record) {
        records.add(record);
        saveData();
    }

    public void removeMaintenanceRecord(MaintenanceRecord record) {
        records.remove(record);
        saveData();
    }

    public ArrayList<MaintenanceRecord> getRecords() {
        return records;
    }

    public double getTotalMaintenanceCost() {
        double total = 0;

        for (MaintenanceRecord record : records) {
            total += record.getCost();
        }

        return total;
    }

    public ArrayList<MaintenanceRecord> searchRecords(String searchText) {

        ArrayList<MaintenanceRecord> results = new ArrayList<>();

        String search = searchText.toLowerCase();

        for (MaintenanceRecord record : records) {

            String vehicleName =
                    record.getVehicle().getFullName().toLowerCase();

            String service =
                    record.getServiceType().toLowerCase();

            if (vehicleName.contains(search) ||
                    service.contains(search)) {

                results.add(record);
            }
        }

        return results;
    }

    private void loadSampleData() {

        Vehicle camry =
                new Vehicle("Toyota", "Camry", 2021, 34210);

        Vehicle civic =
                new Vehicle("Honda", "Civic", 2019, 62850);

        Vehicle ford =
                new Vehicle("Ford", "F-150", 2022, 18440);

        vehicles.add(camry);
        vehicles.add(civic);
        vehicles.add(ford);

        records.add(new MaintenanceRecord(
                ford, "Tire Rotation",
                "2025-01-08", 18000,
                40.00, "Regular tire rotation"));

        records.add(new MaintenanceRecord(
                ford, "Oil Change",
                "2024-12-01", 17500,
                79.00, "Synthetic oil change"));

        records.add(new MaintenanceRecord(
                camry, "Oil Change",
                "2024-11-14", 33000,
                65.00, "Oil and filter change"));

        records.add(new MaintenanceRecord(
                civic, "Tire Rotation",
                "2024-10-02", 61000,
                35.00, "Rotated all four tires"));

        records.add(new MaintenanceRecord(
                camry, "Brake Service",
                "2024-09-20", 32000,
                320.00, "Front brake service"));
    }
    @SuppressWarnings("unchecked")
    private boolean loadData() {

        try (ObjectInputStream input =
                     new ObjectInputStream(new FileInputStream("autocare.dat"))) {

            vehicles = (ArrayList<Vehicle>) input.readObject();
            records = (ArrayList<MaintenanceRecord>) input.readObject();

            return true;

        } catch (Exception e) {
            return false;
        }
    }
    private void saveData() {

        try (ObjectOutputStream output =
                     new ObjectOutputStream(new FileOutputStream("autocare.dat"))) {

            output.writeObject(vehicles);
            output.writeObject(records);

        } catch (IOException e) {
            System.out.println("Could not save AutoCare data.");
        }
    }
}

