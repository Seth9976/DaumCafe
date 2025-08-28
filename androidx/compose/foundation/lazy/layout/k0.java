package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.D0;
import androidx.compose.runtime.M1;
import androidx.compose.runtime.N1;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class k0 {
    public final D0 a;

    public k0(D0 d00) {
        super();
        this.a = d00;
    }

    public static final void attachToScope-impl(D0 d00) {
        d00.getValue();
    }

    public static final k0 box-impl(D0 d00) {
        return new k0(d00);
    }

    public static D0 constructor-impl(D0 d00) [...] // Inlined contents

    public static D0 constructor-impl$default(D0 d00, int v, s s0) {
        if((v & 1) != 0) {
            M1 m10 = N1.neverEqualPolicy();
            return N1.mutableStateOf(L.INSTANCE, m10);
        }
        return d00;
    }

    @Override
    public boolean equals(Object object0) {
        return k0.equals-impl(this.a, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(D0 d00, Object object0) {
        return object0 instanceof k0 ? A.areEqual(d00, ((k0)object0).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(D0 d00, D0 d01) {
        return A.areEqual(d00, d01);
    }

    @Override
    public int hashCode() {
        return k0.hashCode-impl(this.a);
    }

    public static int hashCode-impl(D0 d00) {
        return d00.hashCode();
    }

    public static final void invalidateScope-impl(D0 d00) {
        d00.setValue(L.INSTANCE);
    }

    @Override
    public String toString() {
        return "ObservableScopeInvalidator(state=" + this.a + ')';
    }

    public static String toString-impl(D0 d00) [...] // Inlined contents

    public final D0 unbox-impl() {
        return this.a;
    }
}

