package androidx.compose.foundation.text.input.internal;

import androidx.compose.runtime.M1;
import kotlin.jvm.internal.A;

public final class x0 implements M1 {
    // 去混淆评级： 低(30)
    public boolean equivalent(z0 z00, z0 z01) {
        return z00 == null || z01 == null ? ((z00 == null ? 1 : 0) ^ (z01 == null ? 1 : 0)) == 0 : z00.getTextFieldState() == z01.getTextFieldState() && A.areEqual(z00.getTextStyle(), z01.getTextStyle()) && z00.getSingleLine() == z01.getSingleLine() && z00.getSoftWrap() == z01.getSoftWrap();
    }

    @Override  // androidx.compose.runtime.M1
    public boolean equivalent(Object object0, Object object1) {
        return this.equivalent(((z0)object0), ((z0)object1));
    }

    @Override  // androidx.compose.runtime.M1
    public Object merge(Object object0, Object object1, Object object2) {
        return M1.super.merge(object0, object1, object2);
    }
}

