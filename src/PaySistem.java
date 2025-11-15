public interface PaySistem {
    default void pay(double amount) {
        System.out.println("Payment of $" + amount+ "."+ "прошла");
    }

}
