public class Bus extends Vehicle {
    private int capacity;

    public Bus(String model, int year, double basePrice, int capacity) {
        super(model, year, basePrice);
        if (capacity <= 0)
            throw new IllegalArgumentException("Invalid capacity");
        this.capacity = capacity;
    }

    @Override
    public double calculateInsuranceFee() {
        return getBasePrice() * 0.04;
    }

    @Override
    public void performService() {
        System.out.println("Bus service completed");
    }

    @Override
    public int getServiceIntervalKm() {
        return 10000;
    }
}
