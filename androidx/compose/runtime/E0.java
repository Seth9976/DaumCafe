package androidx.compose.runtime;

public interface e0 extends a2 {
    static float access$getValue$jd(e0 e00) {
        return (float)e00.super.getValue();
    }

    float getFloatValue();

    default Float getValue() {
        return this.getFloatValue();
    }

    @Override  // androidx.compose.runtime.a2
    default Object getValue() {
        return this.getValue();
    }
}

