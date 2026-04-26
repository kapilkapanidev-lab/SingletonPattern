public class Singleton {
    //Private constructor
    //Single instance that is static
    //One get instance method only that is static

    private Singleton() {

    }

    private static Singleton instance;

    public static synchronized Singleton getInstance() {
        if(instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}
