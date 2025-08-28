package kotlin.random;

import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0002\u0018\u0000 \u001C2\u00020\u0001:\u0001\u001CB\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001A\u00020\t2\u0006\u0010\n\u001A\u00020\tH\u0014J\b\u0010\u000B\u001A\u00020\tH\u0016J\u0010\u0010\u000B\u001A\u00020\t2\u0006\u0010\f\u001A\u00020\tH\u0016J\b\u0010\r\u001A\u00020\u000EH\u0016J\b\u0010\u000F\u001A\u00020\u0010H\u0016J\b\u0010\u0011\u001A\u00020\u0012H\u0016J\b\u0010\u0013\u001A\u00020\u0014H\u0016J\u0010\u0010\u0015\u001A\u00020\u00162\u0006\u0010\u0017\u001A\u00020\u0018H\u0016J\u0010\u0010\u001A\u001A\u00020\u00162\u0006\u0010\u001B\u001A\u00020\u0010H\u0016R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007R\u000E\u0010\u0019\u001A\u00020\u000EX\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\u001D"}, d2 = {"Lkotlin/random/KotlinRandom;", "Ljava/util/Random;", "impl", "Lkotlin/random/Random;", "<init>", "(Lkotlin/random/Random;)V", "getImpl", "()Lkotlin/random/Random;", "next", "", "bits", "nextInt", "bound", "nextBoolean", "", "nextLong", "", "nextFloat", "", "nextDouble", "", "nextBytes", "", "bytes", "", "seedInitialized", "setSeed", "seed", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
final class KotlinRandom extends Random {
    private static final d Companion;
    private final g impl;
    private boolean seedInitialized;
    private static final long serialVersionUID;

    static {
        KotlinRandom.Companion = new d(null);
    }

    public KotlinRandom(g g0) {
        A.checkNotNullParameter(g0, "impl");
        super();
        this.impl = g0;
    }

    public final g getImpl() {
        return this.impl;
    }

    @Override
    public int next(int v) {
        return this.impl.nextBits(v);
    }

    @Override
    public boolean nextBoolean() {
        return this.impl.nextBoolean();
    }

    @Override
    public void nextBytes(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "bytes");
        this.impl.nextBytes(arr_b);
    }

    @Override
    public double nextDouble() {
        return this.impl.nextDouble();
    }

    @Override
    public float nextFloat() {
        return this.impl.nextFloat();
    }

    @Override
    public int nextInt() {
        return this.impl.nextInt();
    }

    @Override
    public int nextInt(int v) {
        return this.impl.nextInt(v);
    }

    @Override
    public long nextLong() {
        return this.impl.nextLong();
    }

    @Override
    public void setSeed(long v) {
        if(this.seedInitialized) {
            throw new UnsupportedOperationException("Setting seed is not supported.");
        }
        this.seedInitialized = true;
    }
}

