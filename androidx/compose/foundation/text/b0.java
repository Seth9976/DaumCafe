package androidx.compose.foundation.text;

import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.e;
import kotlin.jvm.internal.A;

public final class b0 {
    public LayoutDirection a;
    public e b;
    public s c;
    public k0 d;
    public Object e;
    public long f;

    public b0(LayoutDirection layoutDirection0, e e0, s s0, k0 k00, Object object0) {
        super();
        this.a = layoutDirection0;
        this.b = e0;
        this.c = s0;
        this.d = k00;
        this.e = object0;
        this.f = S.computeSizeForDefaultText$default(k00, e0, s0, null, 0, 24, null);
    }

    public final e getDensity() {
        return this.b;
    }

    public final s getFontFamilyResolver() {
        return this.c;
    }

    public final LayoutDirection getLayoutDirection() {
        return this.a;
    }

    public final long getMinSize-YbymL2g() {
        return this.f;
    }

    public final k0 getResolvedStyle() {
        return this.d;
    }

    public final Object getTypeface() {
        return this.e;
    }

    public final void setDensity(e e0) {
        this.b = e0;
    }

    public final void setFontFamilyResolver(s s0) {
        this.c = s0;
    }

    public final void setLayoutDirection(LayoutDirection layoutDirection0) {
        this.a = layoutDirection0;
    }

    public final void setResolvedStyle(k0 k00) {
        this.d = k00;
    }

    public final void setTypeface(Object object0) {
        this.e = object0;
    }

    public final void update(LayoutDirection layoutDirection0, e e0, s s0, k0 k00, Object object0) {
        if(layoutDirection0 != this.a || !A.areEqual(e0, this.b) || !A.areEqual(s0, this.c) || !A.areEqual(k00, this.d) || !A.areEqual(object0, this.e)) {
            this.a = layoutDirection0;
            this.b = e0;
            this.c = s0;
            this.d = k00;
            this.e = object0;
            this.f = S.computeSizeForDefaultText$default(k00, e0, s0, null, 0, 24, null);
        }
    }
}

