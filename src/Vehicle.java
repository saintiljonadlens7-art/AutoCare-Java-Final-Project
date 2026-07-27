public class Vehicle implements java.io.Serializable {

    private String make;
    private String model;
    private int year;
    private int mileage;

    public Vehicle(String make, String model, int year, int mileage) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.mileage = mileage;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    public String getFullName() {
        return year + " " + make + " " + model;
    }

    @Override
    public String toString() {
        return getFullName() + " - " + mileage + " miles";
    }
}