package clinic.programming.training;

public interface MyInterface {
    private void helper() { // Fails on Java 8
        System.out.println("Java 9 feature");
    }
}
