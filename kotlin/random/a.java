package kotlin.random;

import java.util.Random;
import kotlin.jvm.internal.A;

public abstract class a extends g {
    public a() {
        super();
    }

    public abstract Random getImpl();

    @Override  // kotlin.random.g
    public int nextBits(int v) {
        return h.takeUpperBits(this.getImpl().nextInt(), v);
    }

    @Override  // kotlin.random.g
    public boolean nextBoolean() {
        return this.getImpl().nextBoolean();
    }

    @Override  // kotlin.random.g
    public byte[] nextBytes(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "array");
        this.getImpl().nextBytes(arr_b);
        return arr_b;
    }

    @Override  // kotlin.random.g
    public double nextDouble() {
        return this.getImpl().nextDouble();
    }

    @Override  // kotlin.random.g
    public float nextFloat() {
        return this.getImpl().nextFloat();
    }

    @Override  // kotlin.random.g
    public int nextInt() {
        return this.getImpl().nextInt();
    }

    @Override  // kotlin.random.g
    public int nextInt(int v) {
        return this.getImpl().nextInt(v);
    }

    @Override  // kotlin.random.g
    public long nextLong() {
        return this.getImpl().nextLong();
    }
}

