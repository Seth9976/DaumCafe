package androidx.compose.foundation.layout;

import U7.l;
import androidx.compose.ui.layout.N0;
import kotlin.jvm.internal.A;

public final class d extends f {
    public static final int $stable;
    public final l a;

    public d(l l0) {
        super(null);
        this.a = l0;
    }

    @Override  // androidx.compose.foundation.layout.f
    public int calculateAlignmentLinePosition(N0 n00) {
        return ((Number)this.a.invoke(n00)).intValue();
    }

    public final l component1() {
        return this.a;
    }

    public final d copy(l l0) {
        return new d(l0);
    }

    public static d copy$default(d d0, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = d0.a;
        }
        return d0.copy(l0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof d ? A.areEqual(this.a, ((d)object0).a) : false;
    }

    public final l getLineProviderBlock() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "Block(lineProviderBlock=" + this.a + ')';
    }
}

