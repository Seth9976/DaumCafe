package androidx.compose.foundation.layout;

import androidx.compose.ui.f;
import androidx.compose.ui.k;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.A;

public final class b0 extends c0 {
    public final f d;

    public b0(f f0) {
        super(null);
        this.d = f0;
    }

    @Override  // androidx.compose.foundation.layout.c0
    public int align$foundation_layout_release(int v, LayoutDirection layoutDirection0, N0 n00, int v1) {
        return ((k)this.d).align(0, v);
    }

    public final f component1() {
        return this.d;
    }

    public final b0 copy(f f0) {
        return new b0(f0);
    }

    public static b0 copy$default(b0 b00, f f0, int v, Object object0) {
        if((v & 1) != 0) {
            f0 = b00.d;
        }
        return b00.copy(f0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof b0 ? A.areEqual(this.d, ((b0)object0).d) : false;
    }

    public final f getVertical() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return this.d.hashCode();
    }

    @Override
    public String toString() {
        return "VerticalCrossAxisAlignment(vertical=" + this.d + ')';
    }
}

