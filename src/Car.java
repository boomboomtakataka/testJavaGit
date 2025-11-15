public class Car implements drivadle,Music{
    private String model;

    public Car(String model) {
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
    @Override
    public void playMusic() {
        System.out.println(model+" music play");

    }
}
