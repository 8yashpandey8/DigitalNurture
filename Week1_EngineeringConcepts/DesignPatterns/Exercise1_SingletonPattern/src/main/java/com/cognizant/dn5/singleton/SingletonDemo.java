package com.cognizant.dn5.singleton;

public class SingletonDemo {
    public static void main(String[] args) {
        System.out.println("=== Singleton Pattern Demo ===");

        // Eager Singleton
        EagerSingleton e1 = EagerSingleton.getInstance();
        EagerSingleton e2 = EagerSingleton.getInstance();
        System.out.println(e1.getDescription());
        System.out.println("Same instance? " + (e1 == e2));

        System.out.println();

        // Lazy Singleton
        LazySingleton l1 = LazySingleton.getInstance();
        LazySingleton l2 = LazySingleton.getInstance();
        System.out.println(l1.getDescription());
        System.out.println("Same instance? " + (l1 == l2));

        System.out.println();

        // Enum Singleton
        EnumSingleton en1 = EnumSingleton.INSTANCE;
        EnumSingleton en2 = EnumSingleton.INSTANCE;
        System.out.println(en1.getDescription());
        System.out.println("Same instance? " + (en1 == en2));
        en1.doWork();
    }
}
