public class Main {
    public static void main(String[] args) {
        Driver driver1 = new Driver("Alihan Serik", "KZ-123456");
        Driver driver2 = new Driver("Bekzat Nur", "KZ-789012");

        Car car = new Car("Toyota Camry", 2022, 4, "Petrol");
        Motorcycle bike = new Motorcycle("Honda CB500", 2020, false);
        Truck truck = new Truck("Volvo FH16", 2019, 18.5, 4);

        // One driver can be assigned to multiple vehicles
        car.setDriver(driver1);
        bike.setDriver(driver1);
        truck.setDriver(driver2);

        Vehicle[] vehicles = {car, bike, truck};

        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            v.displayDriver();
            v.stopEngine();
            System.out.println("---------------------------");
        }
    }
}