public class Car extends Vehicle {
    private int numberOfDoors;

    public Car(String model, int year, double basePrice, int numberOfDoors) {
        super(model, year, basePrice);
        if (numberOfDoors < 2 || numberOfDoors > 6)
            throw new IllegalArgumentException("Doors must be 2..6");
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public double calculateInsuranceFee() {
        return getBasePrice() * 0.05;
    }

    @Override
    public void performService() {
        System.out.println("Car service completed");
    }

    @Override
    public int getServiceIntervalKm() {
        return 15000;
    }
}
