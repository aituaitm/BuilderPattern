public class Car {
    private String engine;
    private int seats;
    private boolean gps;

    private Car(Builder builder) {
        this.engine = builder.engine;
        this.seats = builder.seats;
        this.gps = builder.gps;
    }

    @Override
    public String toString() {
        return "Car {" +
                "Engine='" + engine + '\'' +
                ", Seats=" + seats +
                ", GPS=" + gps +
                '}';
    }

    public void setEngine(String engine) {
        this.engine = engine;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public void setGps(boolean gps) {
        this.gps = gps;
    }

    public static class Builder {
        private String engine;
        private int seats;
        private boolean gps;

        public Builder engine(String engine) {
            this.engine = engine;
            return this;
        }

        public Builder seats(int seats) {
            this.seats = seats;
            return this;
        }

        public Builder gps(boolean gps) {
            this.gps = gps;
            return this;
        }

        public Car build() {
            return new Car(this);
        }
    }
}
