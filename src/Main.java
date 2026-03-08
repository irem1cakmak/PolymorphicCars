
public class Main {
    public  static void createProject(Cars cars2){
        System.out.println(" Which car: " + cars2.cars());
    }

    public static void main(String[] args) {
        Cars cars=new Cars("Toyota", "Corolla", "XLE", 2022,
                "Petrol", 140, 1.8, "Automatic");
        cars.display();


        Cars car3=new GasolinePoweredCars("Fiat", "Egea",
                "Pop", 2021, "LPG", 110, 1.4, "Manual");
        car3.display();


        Cars car4=new GasPoweredCars("Honda", "Civic", "EX", 2023,
                "Petrol", 158, 2.0, "CVT");
        car4.display();

        createProject(cars);
        createProject(car3);
        createProject(car4);


    }
}
