package com.cognizant.dn5.singleton;

public enum EnumSingleton {
    INSTANCE;

    public String getDescription() {
        return "I am the Enum Singleton instance (hashCode: " + System.identityHashCode(this) + ")";
    }

    public void doWork() {
        System.out.println("EnumSingleton doing work...");
    }
}
