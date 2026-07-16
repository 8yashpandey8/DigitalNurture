package com.cognizant.dn5.singleton;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SingletonTest {

    @Test
    void eagerSingleton_returnsSameInstance() {
        EagerSingleton i1 = EagerSingleton.getInstance();
        EagerSingleton i2 = EagerSingleton.getInstance();
        assertSame(i1, i2, "EagerSingleton must return the same instance");
    }

    @Test
    void lazySingleton_returnsSameInstance() {
        LazySingleton i1 = LazySingleton.getInstance();
        LazySingleton i2 = LazySingleton.getInstance();
        assertSame(i1, i2, "LazySingleton must return the same instance");
    }

    @Test
    void enumSingleton_returnsSameInstance() {
        EnumSingleton i1 = EnumSingleton.INSTANCE;
        EnumSingleton i2 = EnumSingleton.INSTANCE;
        assertSame(i1, i2, "EnumSingleton must return the same instance");
    }

    @Test
    void lazySingleton_isThreadSafe() throws InterruptedException {
        LazySingleton[] results = new LazySingleton[2];
        Thread t1 = new Thread(() -> results[0] = LazySingleton.getInstance());
        Thread t2 = new Thread(() -> results[1] = LazySingleton.getInstance());
        t1.start(); t2.start();
        t1.join(); t2.join();
        assertSame(results[0], results[1], "LazySingleton must be thread-safe");
    }
}
