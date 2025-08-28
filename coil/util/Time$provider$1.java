package coil.util;

import U7.a;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class Time.provider.1 extends FunctionReferenceImpl implements a {
    public static final Time.provider.1 INSTANCE;

    static {
        Time.provider.1.INSTANCE = new Time.provider.1();
    }

    public Time.provider.1() {
        super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
    }

    public final Long invoke() {
        return System.currentTimeMillis();
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

