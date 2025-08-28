package kotlin.random;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0001#B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0007\u001A\u00020\bH\u0002J\u0019\u0010\t\u001A\u00020\n2\n\u0010\u000B\u001A\u00060\fj\u0002`\rH\u0002¢\u0006\u0002\u0010\u000EJ\u0010\u0010\u000F\u001A\u00020\u00102\u0006\u0010\u0011\u001A\u00020\u0010H\u0016J\b\u0010\u0012\u001A\u00020\u0010H\u0016J\u0010\u0010\u0012\u001A\u00020\u00102\u0006\u0010\u0013\u001A\u00020\u0010H\u0016J\u0018\u0010\u0012\u001A\u00020\u00102\u0006\u0010\u0014\u001A\u00020\u00102\u0006\u0010\u0013\u001A\u00020\u0010H\u0016J\b\u0010\u0015\u001A\u00020\u0016H\u0016J\u0010\u0010\u0015\u001A\u00020\u00162\u0006\u0010\u0013\u001A\u00020\u0016H\u0016J\u0018\u0010\u0015\u001A\u00020\u00162\u0006\u0010\u0014\u001A\u00020\u00162\u0006\u0010\u0013\u001A\u00020\u0016H\u0016J\b\u0010\u0017\u001A\u00020\u0018H\u0016J\b\u0010\u0019\u001A\u00020\u001AH\u0016J\u0010\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u0013\u001A\u00020\u001AH\u0016J\u0018\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u0014\u001A\u00020\u001A2\u0006\u0010\u0013\u001A\u00020\u001AH\u0016J\b\u0010\u001B\u001A\u00020\u001CH\u0016J\u0010\u0010\u001D\u001A\u00020\u001E2\u0006\u0010\u001F\u001A\u00020\u001EH\u0016J\u0010\u0010\u001D\u001A\u00020\u001E2\u0006\u0010 \u001A\u00020\u0010H\u0016J \u0010\u001D\u001A\u00020\u001E2\u0006\u0010\u001F\u001A\u00020\u001E2\u0006\u0010!\u001A\u00020\u00102\u0006\u0010\"\u001A\u00020\u0010H\u0016R\u000E\u0010\u0006\u001A\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lkotlin/random/Random$Default;", "Lkotlin/random/Random;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "<init>", "()V", "defaultRandom", "writeReplace", "", "readObject", "", "input", "Ljava/io/ObjectInputStream;", "Lkotlin/internal/ReadObjectParameterType;", "(Ljava/io/ObjectInputStream;)V", "nextBits", "", "bitCount", "nextInt", "until", "from", "nextLong", "", "nextBoolean", "", "nextDouble", "", "nextFloat", "", "nextBytes", "", "array", "size", "fromIndex", "toIndex", "Serialized", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Random.Default extends g implements Serializable {
    @Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0000\bÂ\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0007\u001A\u00020\bH\u0002R\u000E\u0010\u0005\u001A\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lkotlin/random/Random$Default$Serialized;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "<init>", "()V", "serialVersionUID", "", "readResolve", "", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class Serialized implements Serializable {
        public static final Serialized INSTANCE;
        private static final long serialVersionUID;

        static {
            Serialized.INSTANCE = new Serialized();
        }

        private Serialized() {
            super();
        }

        private final Object readResolve() {
            return g.Default;
        }
    }

    private Random.Default() {
        super();
    }

    public Random.Default(s s0) {
        this();
    }

    @Override  // kotlin.random.g
    public int nextBits(int v) {
        return g.defaultRandom.nextBits(v);
    }

    @Override  // kotlin.random.g
    public boolean nextBoolean() {
        return g.defaultRandom.nextBoolean();
    }

    @Override  // kotlin.random.g
    public byte[] nextBytes(int v) {
        return g.defaultRandom.nextBytes(v);
    }

    @Override  // kotlin.random.g
    public byte[] nextBytes(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "array");
        return g.defaultRandom.nextBytes(arr_b);
    }

    @Override  // kotlin.random.g
    public byte[] nextBytes(byte[] arr_b, int v, int v1) {
        A.checkNotNullParameter(arr_b, "array");
        return g.defaultRandom.nextBytes(arr_b, v, v1);
    }

    @Override  // kotlin.random.g
    public double nextDouble() {
        return g.defaultRandom.nextDouble();
    }

    @Override  // kotlin.random.g
    public double nextDouble(double f) {
        return g.defaultRandom.nextDouble(f);
    }

    @Override  // kotlin.random.g
    public double nextDouble(double f, double f1) {
        return g.defaultRandom.nextDouble(f, f1);
    }

    @Override  // kotlin.random.g
    public float nextFloat() {
        return g.defaultRandom.nextFloat();
    }

    @Override  // kotlin.random.g
    public int nextInt() {
        return g.defaultRandom.nextInt();
    }

    @Override  // kotlin.random.g
    public int nextInt(int v) {
        return g.defaultRandom.nextInt(v);
    }

    @Override  // kotlin.random.g
    public int nextInt(int v, int v1) {
        return g.defaultRandom.nextInt(v, v1);
    }

    @Override  // kotlin.random.g
    public long nextLong() {
        return g.defaultRandom.nextLong();
    }

    @Override  // kotlin.random.g
    public long nextLong(long v) {
        return g.defaultRandom.nextLong(v);
    }

    @Override  // kotlin.random.g
    public long nextLong(long v, long v1) {
        return g.defaultRandom.nextLong(v, v1);
    }

    private final void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return Serialized.INSTANCE;
    }
}

