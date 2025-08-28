package androidx.compose.foundation.text.input.internal;

import androidx.compose.runtime.snapshots.O;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.c;
import g0.d;
import kotlin.jvm.internal.A;

public final class t0 extends O {
    public CharSequence c;
    public h0 d;
    public k0 e;
    public boolean f;
    public boolean g;
    public float h;
    public float i;
    public LayoutDirection j;
    public s k;
    public long l;
    public a0 m;

    public t0() {
        super();
        this.h = NaNf;
        this.i = NaNf;
        this.l = d.Constraints$default(0, 0, 0, 0, 15, null);
    }

    @Override  // androidx.compose.runtime.snapshots.O
    public void assign(O o0) {
        A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.CacheRecord");
        this.c = ((t0)o0).c;
        this.d = ((t0)o0).d;
        this.e = ((t0)o0).e;
        this.f = ((t0)o0).f;
        this.g = ((t0)o0).g;
        this.h = ((t0)o0).h;
        this.i = ((t0)o0).i;
        this.j = ((t0)o0).j;
        this.k = ((t0)o0).k;
        this.l = ((t0)o0).l;
        this.m = ((t0)o0).m;
    }

    @Override  // androidx.compose.runtime.snapshots.O
    public O create() {
        return new t0();
    }

    public final h0 getComposition-MzsxiRA() {
        return this.d;
    }

    public final long getConstraints-msEJaDk() {
        return this.l;
    }

    public final float getDensityValue() {
        return this.h;
    }

    public final s getFontFamilyResolver() {
        return this.k;
    }

    public final float getFontScale() {
        return this.i;
    }

    public final LayoutDirection getLayoutDirection() {
        return this.j;
    }

    public final a0 getLayoutResult() {
        return this.m;
    }

    public final boolean getSingleLine() {
        return this.f;
    }

    public final boolean getSoftWrap() {
        return this.g;
    }

    public final k0 getTextStyle() {
        return this.e;
    }

    public final CharSequence getVisualText() {
        return this.c;
    }

    public final void setComposition-OEnZFl4(h0 h00) {
        this.d = h00;
    }

    public final void setConstraints-BRTryo0(long v) {
        this.l = v;
    }

    public final void setDensityValue(float f) {
        this.h = f;
    }

    public final void setFontFamilyResolver(s s0) {
        this.k = s0;
    }

    public final void setFontScale(float f) {
        this.i = f;
    }

    public final void setLayoutDirection(LayoutDirection layoutDirection0) {
        this.j = layoutDirection0;
    }

    public final void setLayoutResult(a0 a00) {
        this.m = a00;
    }

    public final void setSingleLine(boolean z) {
        this.f = z;
    }

    public final void setSoftWrap(boolean z) {
        this.g = z;
    }

    public final void setTextStyle(k0 k00) {
        this.e = k00;
    }

    public final void setVisualText(CharSequence charSequence0) {
        this.c = charSequence0;
    }

    @Override
    public String toString() {
        return "CacheRecord(visualText=" + this.c + ", composition=" + this.d + ", textStyle=" + this.e + ", singleLine=" + this.f + ", softWrap=" + this.g + ", densityValue=" + this.h + ", fontScale=" + this.i + ", layoutDirection=" + this.j + ", fontFamilyResolver=" + this.k + ", constraints=" + c.toString-impl(this.l) + ", layoutResult=" + this.m + ')';
    }
}

