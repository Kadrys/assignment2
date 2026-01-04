public abstract class Vehicle implements Servicable {
    protected int id;
    protected static int idGen = 1;
    private String model;
    private int year;
    private double basePrice;

    public Vehicle(String model, int year, double basePrice) {
        this.id = idGen++;
        setModel(model);
        setYear(year);
        setBasePrice(basePrice);
    }

    public int getId() { return id; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public double getBasePrice() { return basePrice; }

    public void setModel(String model) {
        if (model == null || model.trim().isEmpty())
            throw new IllegalArgumentException("Model must not be empty");
        this.model = model.trim();
    }

    public void setYear(int year) {
        if (year < 1886 || year > 2100)
            throw new IllegalArgumentException("Invalid year");
        this.year = year;
    }

    public void setBasePrice(double basePrice) {
        if (basePrice <= 0)
            throw new IllegalArgumentException("Base price must be > 0");
        this.basePrice = basePrice;
    }

    public int getAge(int currentYear) {
        return Math.max(0, currentYear - year);
    }

    public abstract double calculateInsuranceFee();
}
