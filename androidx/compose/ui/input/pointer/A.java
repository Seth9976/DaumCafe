package androidx.compose.ui.input.pointer;

import android.view.PointerIcon;
import kotlin.jvm.internal.A;

public final class a implements t {
    public static final int $stable;
    public final PointerIcon a;

    public a(PointerIcon pointerIcon0) {
        super();
        this.a = pointerIcon0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        Class class0 = object0 == null ? null : object0.getClass();
        if(!A.areEqual(a.class, class0)) {
            return false;
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIcon");
        return A.areEqual(this.a, ((a)object0).a);
    }

    public final PointerIcon getPointerIcon() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "AndroidPointerIcon(pointerIcon=" + this.a + ')';
    }
}

