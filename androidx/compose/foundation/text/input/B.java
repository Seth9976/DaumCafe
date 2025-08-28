package androidx.compose.foundation.text.input;

import androidx.compose.foundation.text.D;
import androidx.compose.ui.semantics.w;
import kotlin.jvm.internal.A;

public final class b implements d {
    public final d a;
    public final d b;

    public b(d d0, d d1) {
        super();
        this.a = d0;
        this.b = d1;
    }

    @Override  // androidx.compose.foundation.text.input.d
    public void applySemantics(w w0) {
        this.a.applySemantics(w0);
        this.b.applySemantics(w0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        Class class0 = object0.getClass();
        if(b.class != class0) {
            return false;
        }
        if(!A.areEqual(this.a, ((b)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((b)object0).b) ? A.areEqual(this.getKeyboardOptions(), ((b)object0).getKeyboardOptions()) : false;
    }

    @Override  // androidx.compose.foundation.text.input.d
    public D getKeyboardOptions() {
        D d0 = this.b.getKeyboardOptions();
        d d1 = this.a;
        if(d0 != null) {
            D d2 = d0.fillUnspecifiedValuesWith$foundation_release(d1.getKeyboardOptions());
            return d2 == null ? d1.getKeyboardOptions() : d2;
        }
        return d1.getKeyboardOptions();
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        int v1 = this.b.hashCode();
        D d0 = this.getKeyboardOptions();
        return d0 == null ? (v1 + v * 0x1F) * 0x20 : (v1 + v * 0x1F) * 0x20 + d0.hashCode();
    }

    @Override
    public String toString() {
        return this.a + ".then(" + this.b + ')';
    }

    @Override  // androidx.compose.foundation.text.input.d
    public void transformInput(k k0) {
        this.a.transformInput(k0);
        this.b.transformInput(k0);
    }
}

