public interface drivadle {
    void drive();
    void stop();
    default void startEngine() {
        System.out.println("Engine work");
    }
}
