package androidx.compose.foundation.text.input.internal;

import androidx.compose.runtime.M1;
import g0.c;
import kotlin.jvm.internal.A;

public final class u0 implements M1 {
    // 去混淆评级： 低(40)
    public boolean equivalent(w0 w00, w0 w01) {
        return w00 == null || w01 == null ? ((w00 == null ? 1 : 0) ^ (w01 == null ? 1 : 0)) == 0 : w00.getDensityValue() == w01.getDensityValue() && w00.getFontScale() == w01.getFontScale() && w00.getLayoutDirection() == w01.getLayoutDirection() && A.areEqual(w00.getFontFamilyResolver(), w01.getFontFamilyResolver()) && c.equals-impl0(w00.getConstraints-msEJaDk(), w01.getConstraints-msEJaDk());
    }

    @Override  // androidx.compose.runtime.M1
    public boolean equivalent(Object object0, Object object1) {
        return this.equivalent(((w0)object0), ((w0)object1));
    }

    @Override  // androidx.compose.runtime.M1
    public Object merge(Object object0, Object object1, Object object2) {
        return M1.super.merge(object0, object1, object2);
    }
}

