package kotlinx.coroutines.internal;

public abstract class t {
    public static final void checkParallelism(int v) {
        if(v < 1) {
            throw new IllegalArgumentException(("Expected positive parallelism level, but got " + v).toString());
        }
    }
}

