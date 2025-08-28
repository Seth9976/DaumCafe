package androidx.compose.foundation.text.input;

import B.e;
import androidx.compose.foundation.text.D;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.w;

public final class h implements d {
    public final int a;

    public h(int v) {
        super();
        this.a = v;
        if(v < 0) {
            throw new IllegalArgumentException(("maxLength must be at least zero, was " + v).toString());
        }
    }

    @Override  // androidx.compose.foundation.text.input.d
    public void applySemantics(w w0) {
        SemanticsPropertiesKt.setMaxTextLength(w0, this.a);
    }

    public final h copy(int v) {
        return new h(v);
    }

    public static h copy$default(h h0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = h0.a;
        }
        return h0.copy(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof h ? this.a == ((h)object0).a : false;
    }

    @Override  // androidx.compose.foundation.text.input.d
    public D getKeyboardOptions() {
        return d.super.getKeyboardOptions();
    }

    @Override
    public int hashCode() {
        return this.a;
    }

    @Override
    public String toString() {
        return e.r(new StringBuilder("InputTransformation.maxLength("), this.a, ')');
    }

    @Override  // androidx.compose.foundation.text.input.d
    public void transformInput(k k0) {
        if(k0.getLength() > this.a) {
            k0.revertAllChanges();
        }
    }
}

