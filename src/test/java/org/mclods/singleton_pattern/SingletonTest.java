package org.mclods.singleton_pattern;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;

public class SingletonTest {
    @Test
    @DisplayName("Test only one instance of singleton is created")
    void testOnlyOneInstanceOfSingletonIsCreated() {
        Singleton instance1 = Singleton.getInstance();
        Singleton instance2 = Singleton.getInstance();

        assertThat(instance1.getValue()).isEqualTo(instance2.getValue());
    }

    @Test
    @DisplayName("Test only one instance of singleton multi threaded is created")
    void testOnlyOneInstanceOfSingletonMultiThreadedIsCreated() throws InterruptedException {
        AtomicInteger a1 = new AtomicInteger(), a2 = new AtomicInteger();

        Thread t1 = new Thread(() -> {
            SingletonMultiThreaded singleton = SingletonMultiThreaded.getInstance();
            a1.set(singleton.getValue());
        });
        Thread t2 = new Thread(() -> {
            SingletonMultiThreaded singleton = SingletonMultiThreaded.getInstance();
            a2.set(singleton.getValue());
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        assertThat(a1.get()).isEqualTo(a2.get());
    }
}
