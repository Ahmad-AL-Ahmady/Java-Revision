public class Car {
    String make;
    String model;
    int year;
    double price;
    boolean isRunning;

    public Car(String make, String model, int year, double price, boolean isRunning) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.price = price;
        this.isRunning = isRunning;
    }

    public void intro() {
        System.out.printf("This Car is a %s %s" +
                " from the year %d." +
                " Its Price is %,.2f and the car %s\n"
                , this.make, this.model, this.year, this.price, this.isRunning? "is running": "is not running");
    }

    public void start() {
        System.out.println("Starting Car");
        isRunning = true;
    }

    public void stop() {
        System.out.println("Stopping Car");
        isRunning = false;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isRunning() {
        return isRunning;
    }

    public void setRunning(boolean running) {
        isRunning = running;
    }
}
