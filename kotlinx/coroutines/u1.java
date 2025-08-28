package kotlinx.coroutines;

public abstract class u1 {
    public static final A0 newSingleThreadContext(String s) {
        return t1.newFixedThreadPoolContext(1, s);
    }
}

