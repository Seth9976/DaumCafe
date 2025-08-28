package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.b;
import kotlin.jvm.internal.A;

public final class e extends f {
    public static final int $stable;
    public final b a;

    public e(b b0) {
        super(null);
        this.a = b0;
    }

    @Override  // androidx.compose.foundation.layout.f
    public int calculateAlignmentLinePosition(N0 n00) {
        return n00.get(this.a);
    }

    public final b component1() {
        return this.a;
    }

    public final e copy(b b0) {
        return new e(b0);
    }

    public static e copy$default(e e0, b b0, int v, Object object0) {
        if((v & 1) != 0) {
            b0 = e0.a;
        }
        return e0.copy(b0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof e ? A.areEqual(this.a, ((e)object0).a) : false;
    }

    public final b getAlignmentLine() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "Value(alignmentLine=" + this.a + ')';
    }
}

