package com.cognizant.dn5.singleton;

public class EagerSingleton {
    private static final EagerSingleton INSTANCE = new EagerSingleton();

    private EagerSingleton() {
        System.out.println("EagerSingleton: instance created at class load time");
    }

    public static EagerSingleton getInstance() {
        return INSTANCE;
    }

    public String getDescription() {
        return "I am the Eager Singleton instance (hashCode: " + System.identityHashCode(this) + ")";
    }
}
