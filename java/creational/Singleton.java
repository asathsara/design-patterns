public class Singleton {

    // Holds the single instance of the class
    private static Singleton instance;

    // Private constructor prevents creating objects with "new"
    private Singleton() {
    }

    // Provides global access to the single instance
    public static Singleton getInstance() {
        if (instance == null) {
            // Create the instance only the first time
            instance = new Singleton();
        }

        return instance;
    }
}

class Main {

    public static void main(String[] args) {

        // Both variables refer to the same Singleton instance
        Singleton a = Singleton.getInstance();
        Singleton b = Singleton.getInstance();

        System.out.println(a == b); // true
    }
}