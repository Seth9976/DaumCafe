package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.m0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.g;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class d {
    public d(s s0) {
        super();
    }

    public final e from(e e0, LayoutDirection layoutDirection0, k0 k00, g0.e e1, androidx.compose.ui.text.font.s s0) {
        if(e0 != null && layoutDirection0 == e0.getLayoutDirection() && A.areEqual(k00, e0.getInputTextStyle()) && e1.getDensity() == e0.getDensity().getDensity() && s0 == e0.getFontFamilyResolver()) {
            return e0;
        }
        e e2 = e.access$getLast$cp();
        if(e2 != null && layoutDirection0 == e2.getLayoutDirection() && A.areEqual(k00, e2.getInputTextStyle()) && e1.getDensity() == e2.getDensity().getDensity() && s0 == e2.getFontFamilyResolver()) {
            return e2;
        }
        e e3 = new e(layoutDirection0, m0.resolveDefaults(k00, layoutDirection0), g.Density(e1.getDensity(), e1.getFontScale()), s0, null);
        e.access$setLast$cp(e3);
        return e3;
    }
}

