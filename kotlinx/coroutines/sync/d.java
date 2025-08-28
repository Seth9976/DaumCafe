package kotlinx.coroutines.sync;

public interface d {
    Object acquire(kotlin.coroutines.d arg1);

    int getAvailablePermits();

    void release();

    boolean tryAcquire();
}

