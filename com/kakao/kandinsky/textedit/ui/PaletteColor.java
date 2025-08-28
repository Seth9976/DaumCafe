package com.kakao.kandinsky.textedit.ui;

import androidx.compose.animation.j0;
import androidx.compose.foundation.r;
import androidx.compose.ui.graphics.b0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000B\b\u0083\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001A\u00020\u0002HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\n\u0010\u000BJ\u0010\u0010\r\u001A\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000EJ\u0012\u0010\u000F\u001A\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000F\u0010\u0010J3\u0010\u0013\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00042\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0006HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0015\u001A\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001A\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001A\u0010\u001B\u001A\u00020\u00042\b\u0010\u001A\u001A\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001B\u0010\u001CR\u001D\u0010\u0003\u001A\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0003\u0010\u001D\u001A\u0004\b\u001E\u0010\u000BR\u0017\u0010\u0005\u001A\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001F\u001A\u0004\b\u0005\u0010\u000ER\u0019\u0010\u0007\u001A\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001A\u0004\b!\u0010\u0010\u0082\u0002\u000B\n\u0002\b!\n\u0005\b¡\u001E0\u0001¨\u0006\""}, d2 = {"Lcom/kakao/kandinsky/textedit/ui/PaletteColor;", "", "Landroidx/compose/ui/graphics/b0;", "colorValue", "", "isDarkColor", "Landroidx/compose/foundation/r;", "border", "<init>", "(JZLandroidx/compose/foundation/r;Lkotlin/jvm/internal/s;)V", "component1-0d7_KjU", "()J", "component1", "component2", "()Z", "component3", "()Landroidx/compose/foundation/r;", "copy-ek8zF_U", "(JZLandroidx/compose/foundation/r;)Lcom/kakao/kandinsky/textedit/ui/PaletteColor;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "J", "getColorValue-0d7_KjU", "Z", "Landroidx/compose/foundation/r;", "getBorder", "textedit_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
final class PaletteColor {
    private final r border;
    private final long colorValue;
    private final boolean isDarkColor;

    private PaletteColor(long v, boolean z, r r0) {
        super();
        this.colorValue = v;
        this.isDarkColor = z;
        this.border = r0;
    }

    public PaletteColor(long v, boolean z, r r0, int v1, s s0) {
        if((v1 & 2) != 0) {
            z = false;
        }
        if((v1 & 4) != 0) {
            r0 = null;
        }
        this(v, z, r0, null);
    }

    public PaletteColor(long v, boolean z, r r0, s s0) {
        this(v, z, r0);
    }

    public final long component1-0d7_KjU() {
        return this.colorValue;
    }

    public final boolean component2() {
        return this.isDarkColor;
    }

    public final r component3() {
        return this.border;
    }

    public final PaletteColor copy-ek8zF_U(long v, boolean z, r r0) {
        return new PaletteColor(v, z, r0, null);
    }

    public static PaletteColor copy-ek8zF_U$default(PaletteColor paletteColor0, long v, boolean z, r r0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = paletteColor0.colorValue;
        }
        if((v1 & 2) != 0) {
            z = paletteColor0.isDarkColor;
        }
        if((v1 & 4) != 0) {
            r0 = paletteColor0.border;
        }
        return paletteColor0.copy-ek8zF_U(v, z, r0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PaletteColor)) {
            return false;
        }
        if(!b0.equals-impl0(this.colorValue, ((PaletteColor)object0).colorValue)) {
            return false;
        }
        return this.isDarkColor == ((PaletteColor)object0).isDarkColor ? A.areEqual(this.border, ((PaletteColor)object0).border) : false;
    }

    public final r getBorder() {
        return this.border;
    }

    public final long getColorValue-0d7_KjU() {
        return this.colorValue;
    }

    @Override
    public int hashCode() {
        int v = j0.f(b0.hashCode-impl(this.colorValue) * 0x1F, 0x1F, this.isDarkColor);
        return this.border == null ? v : v + this.border.hashCode();
    }

    public final boolean isDarkColor() {
        return this.isDarkColor;
    }

    @Override
    public String toString() {
        return "PaletteColor(colorValue=" + b0.toString-impl(this.colorValue) + ", isDarkColor=" + this.isDarkColor + ", border=" + this.border + ")";
    }
}

