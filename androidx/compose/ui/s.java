package androidx.compose.ui;

import U7.l;
import U7.p;
import U7.q;
import java.util.Arrays;
import kotlin.jvm.internal.A;

public final class s extends m {
    public final String e;
    public final Object[] f;

    public s(String s, Object[] arr_object, l l0, q q0) {
        super(l0, q0);
        this.e = s;
        this.f = arr_object;
    }

    @Override  // androidx.compose.ui.m
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.m
    public boolean any(l l0) {
        return super.any(l0);
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof s && A.areEqual(this.e, ((s)object0).e) && Arrays.equals(this.f, ((s)object0).f);
    }

    @Override  // androidx.compose.ui.m
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.m
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final String getFqName() {
        return this.e;
    }

    public final Object[] getKeys() {
        return this.f;
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(this.f) + this.e.hashCode() * 0x1F;
    }

    @Override  // androidx.compose.ui.m
    public w then(w w0) {
        return super.then(w0);
    }
}

