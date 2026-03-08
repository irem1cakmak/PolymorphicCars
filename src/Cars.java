public class Cars {
    public final String brand;
    public final String model;
    public final String series;
    public int year;
    public String fuelType;
    public int enginePower;
    public double engineCapacity;
    public final String transmission;

    public Cars(String brand, String model,
                String series, int year, String fuelType, int enginePower, double engineCapacity, String transmission) {
        this.cars();
        this.brand = brand;
        this.model = model;
        this.series = series;
        this.year = year;
        this.fuelType = fuelType;
        this.enginePower = enginePower;
        this.engineCapacity = engineCapacity;
        this.transmission = transmission;
    }

    public String cars() {
        return "Cars's Classes";
    }

    public final void display() {
        System.out.println(getClass().getSimpleName() + " Which car: " + cars() + " brand: " + brand +
                " model: " + model + " series: " + series + " year: " + year + " fuelType: " + fuelType +
                " enginePower: " + enginePower + " engineCapacity: " + engineCapacity + " transmission: " + transmission);
    }


}
