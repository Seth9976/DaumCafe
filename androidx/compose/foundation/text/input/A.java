package androidx.compose.foundation.text.input;

import androidx.compose.foundation.text.D;
import androidx.compose.foundation.text.input.internal.m;
import androidx.compose.ui.semantics.w;
import androidx.compose.ui.text.T;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.i0;
import androidx.compose.ui.text.input.A;
import f0.e;

public final class a implements d {
    public final e a;
    public final D b;

    public a(e e0) {
        super();
        this.a = e0;
        this.b = new D(A.Companion.getCharacters-IUNYP9k(), null, 0, 0, null, null, null, 0x7E, null);
    }

    @Override  // androidx.compose.foundation.text.input.d
    public void applySemantics(w w0) {
        d.super.applySemantics(w0);
    }

    public final a copy(e e0) {
        return new a(e0);
    }

    public static a copy$default(a a0, e e0, int v, Object object0) {
        if((v & 1) != 0) {
            e0 = a0.a;
        }
        return a0.copy(e0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof a ? kotlin.jvm.internal.A.areEqual(this.a, ((a)object0).a) : false;
    }

    @Override  // androidx.compose.foundation.text.input.d
    public D getKeyboardOptions() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "InputTransformation.allCaps(locale=" + this.a + ')';
    }

    @Override  // androidx.compose.foundation.text.input.d
    public void transformInput(k k0) {
        j j0 = k0.getChanges();
        for(int v = 0; v < ((m)j0).getChangeCount(); ++v) {
            long v1 = ((m)j0).getRange--jx7JFs(v);
            ((m)j0).getOriginalRange--jx7JFs(v);
            if(!h0.getCollapsed-impl(v1)) {
                k0.replace(h0.getMin-impl(v1), h0.getMax-impl(v1), T.toUpperCase(i0.substring-FDrldGo(k0.asCharSequence(), v1), this.a));
            }
        }
    }
}

