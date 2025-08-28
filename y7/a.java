package Y7;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.jvm.internal.A;

public final class a extends kotlin.random.a {
    public a() {
        super();
    }

    @Override  // kotlin.random.a
    public Random getImpl() {
        Random random0 = ThreadLocalRandom.current();
        A.checkNotNullExpressionValue(random0, "current(...)");
        return random0;
    }

    @Override  // kotlin.random.g
    public double nextDouble(double f) {
        return ThreadLocalRandom.current().nextDouble(f);
    }

    @Override  // kotlin.random.g
    public int nextInt(int v, int v1) {
        return ThreadLocalRandom.current().nextInt(v, v1);
    }

    @Override  // kotlin.random.g
    public long nextLong(long v) {
        return ThreadLocalRandom.current().nextLong(v);
    }

    @Override  // kotlin.random.g
    public long nextLong(long v, long v1) {
        return ThreadLocalRandom.current().nextLong(v, v1);
    }
}

