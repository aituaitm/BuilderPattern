public class Main {
    public static void main(String[] args) {
        Car sportsCar = new Car.Builder()
                .engine("V8 Turbo")
                .seats(2)
                .gps(true)
                .build();

        Car familyCar = new Car.Builder()
                .engine("V4 Economy")
                .seats(5)
                .gps(false)
                .build();

        System.out.println(sportsCar);
        System.out.println(familyCar);
    }
}
