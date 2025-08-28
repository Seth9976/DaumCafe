package androidx.compose.ui.semantics;

import kotlin.h;
import kotlin.jvm.internal.A;

public final class a {
    public static final int $stable;
    public final String a;
    public final h b;

    public a(String s, h h0) {
        super();
        this.a = s;
        this.b = h0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof a)) {
            return false;
        }
        return A.areEqual(this.a, ((a)object0).a) ? A.areEqual(this.b, ((a)object0).b) : false;
    }

    public final h getAction() {
        return this.b;
    }

    public final String getLabel() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        h h0 = this.b;
        if(h0 != null) {
            v = h0.hashCode();
        }
        return v1 * 0x1F + v;
    }

    @Override
    public String toString() {
        return "AccessibilityAction(label=" + this.a + ", action=" + this.b + ')';
    }
}

