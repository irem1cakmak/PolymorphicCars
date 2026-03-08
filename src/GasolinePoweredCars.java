public class GasolinePoweredCars extends Cars{

    public GasolinePoweredCars(String brand, String model, String series, int year, String fuelType,
                               int enginePower, double engineCapacity, String transmission) {

        super(brand, model, series, year, fuelType, enginePower, engineCapacity, transmission);
        this.cars();
    }

    @Override
    public String cars() {
        return "Gasoline Powered Cars";
    }

}
