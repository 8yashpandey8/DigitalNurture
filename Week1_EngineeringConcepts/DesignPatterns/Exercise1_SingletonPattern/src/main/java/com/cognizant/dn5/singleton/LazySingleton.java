package com.cognizant.dn5.singleton;

public class LazySingleton {
    private static volatile LazySingleton instance;

    private LazySingleton() {
        System.out.println("LazySingleton: instance created on first use");
    }

    public static LazySingleton getInstance() {
        if (instance == null) {
            synchronized (LazySingleton.class) {
                if (instance == null) {
                    instance = new LazySingleton();
                }
            }
        }
        return instance;
    }

    public String getDescription() {
        return "I am the Lazy Singleton instance (hashCode: " + System.identityHashCode(this) + ")";
    }
}
