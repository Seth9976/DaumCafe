package androidx.compose.runtime;

public interface b0 extends a2 {
    static double access$getValue$jd(b0 b00) {
        return (double)b00.super.getValue();
    }

    double getDoubleValue();

    default Double getValue() {
        return this.getDoubleValue();
    }

    @Override  // androidx.compose.runtime.a2
    default Object getValue() {
        return this.getValue();
    }
}

