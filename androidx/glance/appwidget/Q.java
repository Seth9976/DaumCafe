package androidx.glance.appwidget;

import d1.a;
import kotlin.jvm.internal.A;

public final class q extends p {
    public static final int $stable = 8;
    public final a a;

    public q(a a0) {
        super(null);
        this.a = a0;
    }

    public final a component1$glance_appwidget_release() {
        return this.a;
    }

    public final q copy(a a0) {
        return new q(a0);
    }

    public static q copy$default(q q0, a a0, int v, Object object0) {
        if((v & 1) != 0) {
            a0 = q0.a;
        }
        return q0.copy(a0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof q ? A.areEqual(this.a, ((q)object0).a) : false;
    }

    @Override  // androidx.glance.appwidget.p
    public a getCheckBox$glance_appwidget_release() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "CheckBoxColorsImpl(checkBox=" + this.a + ')';
    }
}

