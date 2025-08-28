package androidx.compose.ui.text.input;

import androidx.compose.ui.text.i;
import kotlin.jvm.internal.A;

public final class i0 {
    public static final int $stable = 8;
    public final i a;
    public final M b;

    public i0(i i0, M m0) {
        super();
        this.a = i0;
        this.b = m0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof i0)) {
            return false;
        }
        return A.areEqual(this.a, ((i0)object0).a) ? A.areEqual(this.b, ((i0)object0).b) : false;
    }

    public final M getOffsetMapping() {
        return this.b;
    }

    public final i getText() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "TransformedText(text=" + this.a + ", offsetMapping=" + this.b + ')';
    }
}

