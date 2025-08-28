package o8;

import kotlin.jvm.internal.s;

public abstract class f {
    public f(s s0) {
        super();
    }

    public abstract String asString();

    public abstract String getDesc();

    public abstract String getName();

    @Override
    public final String toString() {
        return this.asString();
    }
}

