package androidx.compose.foundation.text.input;

import U7.p;
import androidx.compose.foundation.text.D;
import androidx.compose.ui.semantics.w;
import kotlin.jvm.internal.A;

public final class e implements d {
    public final p a;

    public e(p p0) {
        super();
        this.a = p0;
    }

    @Override  // androidx.compose.foundation.text.input.d
    public void applySemantics(w w0) {
        d.super.applySemantics(w0);
    }

    public final p component1() {
        return this.a;
    }

    public final e copy(p p0) {
        return new e(p0);
    }

    public static e copy$default(e e0, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            p0 = e0.a;
        }
        return e0.copy(p0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof e ? A.areEqual(this.a, ((e)object0).a) : false;
    }

    @Override  // androidx.compose.foundation.text.input.d
    public D getKeyboardOptions() {
        return d.super.getKeyboardOptions();
    }

    public final p getTransformation() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "InputTransformation.byValue(transformation=" + this.a + ')';
    }

    @Override  // androidx.compose.foundation.text.input.d
    public void transformInput(k k0) {
        l l0 = k.toTextFieldCharSequence-udt6zUU$foundation_release$default(k0, 0L, null, 3, null);
        CharSequence charSequence0 = (CharSequence)this.a.invoke(k0.getOriginalValue$foundation_release(), l0);
        if(charSequence0 == l0) {
            return;
        }
        if(charSequence0 == k0.getOriginalValue$foundation_release()) {
            k0.revertAllChanges();
            return;
        }
        k0.setTextIfChanged$foundation_release(charSequence0);
    }
}

