public class Bike implements drivadle{
    private String model;

    public Bike(String model) {
        this.model = model;
    }
    @Override
    public void drive() {
        System.out.println(model+"go");
    }

    @Override
    public void stop() {
        System.out.println(model+"stop");

    }
}
