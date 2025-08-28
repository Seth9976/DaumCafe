package androidx.compose.ui.semantics;

import U7.a;
import kotlin.jvm.internal.A;

public final class e {
    public static final int $stable;
    public final String a;
    public final a b;

    public e(String s, a a0) {
        super();
        this.a = s;
        this.b = a0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof e)) {
            return false;
        }
        return A.areEqual(this.a, ((e)object0).a) ? this.b == ((e)object0).b : false;
    }

    public final a getAction() {
        return this.b;
    }

    public final String getLabel() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "CustomAccessibilityAction(label=" + this.a + ", action=" + this.b + ')';
    }
}

