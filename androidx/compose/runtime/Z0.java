package androidx.compose.runtime;

import U7.l;

public interface z0 extends D0, e0 {
    static float access$getValue$jd(z0 z00) {
        return (float)z00.super.getValue();
    }

    static void access$setValue$jd(z0 z00, float f) {
        z00.super.setValue(f);
    }

    @Override  // androidx.compose.runtime.D0
    Object component1();

    @Override  // androidx.compose.runtime.D0
    l component2();

    @Override  // androidx.compose.runtime.e0
    float getFloatValue();

    @Override  // androidx.compose.runtime.e0
    default Float getValue() {
        return this.getFloatValue();
    }

    @Override  // androidx.compose.runtime.e0, androidx.compose.runtime.D0
    default Object getValue() {
        return this.getValue();
    }

    void setFloatValue(float arg1);

    default void setValue(float f) {
        this.setFloatValue(f);
    }

    @Override  // androidx.compose.runtime.D0
    default void setValue(Object object0) {
        this.setValue(((Number)object0).floatValue());
    }
}

