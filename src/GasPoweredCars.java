public class GasPoweredCars extends  Cars{
    public GasPoweredCars(String brand, String model, String series, int year, String fuelType, int enginePower,
                          double engineCapacity, String transmission) {
        super(brand, model, series, year, fuelType, enginePower, engineCapacity, transmission);
    }

    @Override
    public String cars() {
        return "Gas Powered Cars";
    }
}
