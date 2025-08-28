package androidx.compose.material3;

import B.e;
import G.A;
import G.c0;
import G.y;
import U7.a;
import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.foundation.interaction.n;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.r;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.j;
import kotlin.L;
import kotlin.f;

public abstract class ChipKt {
    public static final float a;
    public static final O0 b;
    public static final O0 c;
    public static final O0 d;

    static {
        ChipKt.a = 8.0f;
        ChipKt.b = PaddingKt.PaddingValues-YgX7TsA$default(8.0f, 0.0f, 2, null);
        ChipKt.c = PaddingKt.PaddingValues-YgX7TsA$default(8.0f, 0.0f, 2, null);
        ChipKt.d = PaddingKt.PaddingValues-YgX7TsA$default(8.0f, 0.0f, 2, null);
    }

    public static final void AssistChip(a a0, p p0, w w0, boolean z, p p1, p p2, w1 w10, D d0, F f0, r r0, o o0, androidx.compose.runtime.o o1, int v, int v1, int v2) {
        o o3;
        F f1;
        p p5;
        boolean z1;
        w w1;
        r r1;
        D d1;
        w1 w11;
        p p4;
        D d2;
        p p6;
        boolean z2;
        w w2;
        o o4;
        r r2;
        F f2;
        w1 w12;
        int v4;
        p p3;
        int v3;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(313450168);
        if((v2 & 1) == 0) {
            v3 = (v & 6) == 0 ? (((s)o2).changedInstance(a0) ? 4 : 2) | v : v;
        }
        else {
            v3 = v | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v3 |= (((s)o2).changedInstance(p0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v3 |= (((s)o2).changed(w0) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v3 |= (((s)o2).changed(z) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
            p3 = p1;
        }
        else if((v & 0x6000) == 0) {
            p3 = p1;
            v3 |= (((s)o2).changedInstance(p3) ? 0x4000 : 0x2000);
        }
        else {
            p3 = p1;
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v3 |= (((s)o2).changedInstance(p2) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v3 |= ((v2 & 0x40) != 0 || !((s)o2).changed(w10) ? 0x80000 : 0x100000);
        }
        if((0xC00000 & v) == 0) {
            v3 |= ((v2 & 0x80) != 0 || !((s)o2).changed(d0) ? 0x400000 : 0x800000);
        }
        if((0x6000000 & v) == 0) {
            v3 |= ((v2 & 0x100) != 0 || !((s)o2).changed(f0) ? 0x2000000 : 0x4000000);
        }
        if((0x30000000 & v) == 0) {
            v3 |= ((v2 & 0x200) != 0 || !((s)o2).changed(r0) ? 0x10000000 : 0x20000000);
        }
        if((v2 & 0x400) == 0) {
            v4 = (v1 & 6) == 0 ? v1 | (((s)o2).changed(o0) ? 4 : 2) : v1;
        }
        else {
            v4 = v1 | 6;
        }
        if((v3 & 306783379) != 306783378 || (v4 & 3) != 2 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v2 & 4) == 0 ? w0 : w.Companion;
                z2 = (v2 & 8) == 0 ? z : true;
                if((v2 & 16) != 0) {
                    p3 = null;
                }
                p6 = (v2 & 0x20) == 0 ? p2 : null;
                if((v2 & 0x40) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = d.INSTANCE.getShape(((s)o2), 6);
                    v3 &= 0xFFC7FFFF;
                }
                if((v2 & 0x80) == 0) {
                    d2 = d0;
                }
                else {
                    d2 = d.INSTANCE.assistChipColors(((s)o2), 6);
                    v3 &= 0xFE3FFFFF;
                }
                if((v2 & 0x100) == 0) {
                    f2 = f0;
                }
                else {
                    f2 = d.INSTANCE.assistChipElevation-aqJV_2Y(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ((s)o2), 0x180000, 0x3F);
                    v3 &= 0xF1FFFFFF;
                }
                if((v2 & 0x200) == 0) {
                    r2 = r0;
                }
                else {
                    r2 = d.INSTANCE.assistChipBorder-h1eT-Ww(z2, 0L, 0L, 0.0f, ((s)o2), v3 >> 9 & 14 | 0x6000, 14);
                    v3 &= 0x8FFFFFFF;
                }
                o4 = (v2 & 0x400) == 0 ? o0 : null;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v2 & 0x40) != 0) {
                    v3 &= 0xFFC7FFFF;
                }
                if((v2 & 0x80) != 0) {
                    v3 &= 0xFE3FFFFF;
                }
                if((v2 & 0x100) != 0) {
                    v3 &= 0xF1FFFFFF;
                }
                if((v2 & 0x200) != 0) {
                    v3 &= 0x8FFFFFFF;
                }
                w12 = w10;
                f2 = f0;
                r2 = r0;
                o4 = o0;
                w2 = w0;
                z2 = z;
                p6 = p2;
                d2 = d0;
            }
            ((s)o2).endDefaults();
            ChipKt.a(w2, a0, z2, p0, a3.getValue(G.a.INSTANCE.getLabelTextFont(), ((s)o2), 6), d2.labelColor-vNxB06k$material3_release(z2), p3, p6, w12, d2, f2, r2, d.INSTANCE.getHeight-D9Ej5fM(), ChipKt.b, o4, ((s)o2), v3 >> 6 & 14 | v3 << 3 & 0x70 | v3 >> 3 & 0x380 | v3 << 6 & 0x1C00 | 0x380000 & v3 << 6 | 0x1C00000 & v3 << 6 | 0xE000000 & v3 << 6 | v3 << 6 & 0x70000000, v3 >> 24 & 0x70 | (v3 >> 24 & 14 | 0xD80) | v4 << 12 & 0xE000);
            z1 = z2;
            p4 = p6;
            w11 = w12;
            f1 = f2;
            r1 = r2;
            d1 = d2;
            o3 = o4;
            w1 = w2;
            p5 = p3;
        }
        else {
            ((s)o2).skipToGroupEnd();
            p4 = p2;
            w11 = w10;
            d1 = d0;
            r1 = r0;
            w1 = w0;
            z1 = z;
            p5 = p3;
            f1 = f0;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, p0, w1, z1, p5, p4, w11, d1, f1, r1, o3, v, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final r $border;
                final D $colors;
                final F $elevation;
                final boolean $enabled;
                final o $interactionSource;
                final p $label;
                final p $leadingIcon;
                final w $modifier;
                final a $onClick;
                final w1 $shape;
                final p $trailingIcon;

                {
                    this.$onClick = a0;
                    this.$label = p0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$leadingIcon = p1;
                    this.$trailingIcon = p2;
                    this.$shape = w10;
                    this.$colors = d0;
                    this.$elevation = f0;
                    this.$border = r0;
                    this.$interactionSource = o0;
                    this.$$changed = v;
                    this.$$changed1 = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    ChipKt.AssistChip(this.$onClick, this.$label, this.$modifier, this.$enabled, this.$leadingIcon, this.$trailingIcon, this.$shape, this.$colors, this.$elevation, this.$border, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    @f
    public static final void AssistChip(a a0, p p0, w w0, boolean z, p p1, p p2, w1 w10, D d0, F f0, C c0, o o0, androidx.compose.runtime.o o1, int v, int v1, int v2) {
        o o3;
        F f1;
        p p5;
        boolean z1;
        w w1;
        C c1;
        D d1;
        w1 w11;
        p p4;
        F f2;
        w1 w12;
        p p7;
        boolean z2;
        w w2;
        int v5;
        o o4;
        C c2;
        D d2;
        p p6;
        int v4;
        p p3;
        int v3;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(-1932300596);
        if((v2 & 1) == 0) {
            v3 = (v & 6) == 0 ? (((s)o2).changedInstance(a0) ? 4 : 2) | v : v;
        }
        else {
            v3 = v | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v3 |= (((s)o2).changedInstance(p0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v3 |= (((s)o2).changed(w0) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v3 |= (((s)o2).changed(z) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
            p3 = p1;
        }
        else if((v & 0x6000) == 0) {
            p3 = p1;
            v3 |= (((s)o2).changedInstance(p3) ? 0x4000 : 0x2000);
        }
        else {
            p3 = p1;
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v3 |= (((s)o2).changedInstance(p2) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v3 |= ((v2 & 0x40) != 0 || !((s)o2).changed(w10) ? 0x80000 : 0x100000);
        }
        if((0xC00000 & v) == 0) {
            v3 |= ((v2 & 0x80) != 0 || !((s)o2).changed(d0) ? 0x400000 : 0x800000);
        }
        if((0x6000000 & v) == 0) {
            v3 |= ((v2 & 0x100) != 0 || !((s)o2).changed(f0) ? 0x2000000 : 0x4000000);
        }
        if((0x30000000 & v) == 0) {
            v3 |= ((v2 & 0x200) != 0 || !((s)o2).changed(c0) ? 0x10000000 : 0x20000000);
        }
        if((v2 & 0x400) == 0) {
            v4 = (v1 & 6) == 0 ? v1 | (((s)o2).changed(o0) ? 4 : 2) : v1;
        }
        else {
            v4 = v1 | 6;
        }
        if((v3 & 306783379) != 306783378 || (v4 & 3) != 2 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            r r0 = null;
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v2 & 4) == 0 ? w0 : w.Companion;
                z2 = (v2 & 8) == 0 ? z : true;
                if((v2 & 16) != 0) {
                    p3 = null;
                }
                p6 = (v2 & 0x20) == 0 ? p2 : null;
                if((v2 & 0x40) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = d.INSTANCE.getShape(((s)o2), 6);
                    v3 &= 0xFFC7FFFF;
                }
                if((v2 & 0x80) == 0) {
                    d2 = d0;
                }
                else {
                    d2 = d.INSTANCE.assistChipColors(((s)o2), 6);
                    v3 &= 0xFE3FFFFF;
                }
                if((v2 & 0x100) == 0) {
                    f2 = f0;
                }
                else {
                    f2 = d.INSTANCE.assistChipElevation-aqJV_2Y(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ((s)o2), 0x180000, 0x3F);
                    v3 &= 0xF1FFFFFF;
                }
                if((v2 & 0x200) == 0) {
                    c2 = c0;
                }
                else {
                    c2 = d.INSTANCE.assistChipBorder-d_3_b6Q(0L, 0L, 0.0f, ((s)o2), 0xC00, 7);
                    v3 &= 0x8FFFFFFF;
                }
                if((v2 & 0x400) == 0) {
                    o4 = o0;
                }
                else {
                    Object object0 = ((s)o2).rememberedValue();
                    if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                        object0 = n.MutableInteractionSource();
                        ((s)o2).updateRememberedValue(object0);
                    }
                    o4 = (o)object0;
                }
                v5 = v3;
                p7 = p3;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v2 & 0x40) != 0) {
                    v3 &= 0xFFC7FFFF;
                }
                if((v2 & 0x80) != 0) {
                    v3 &= 0xFE3FFFFF;
                }
                if((v2 & 0x100) != 0) {
                    v3 &= 0xF1FFFFFF;
                }
                if((v2 & 0x200) != 0) {
                    v3 &= 0x8FFFFFFF;
                }
                p6 = p2;
                d2 = d0;
                c2 = c0;
                o4 = o0;
                v5 = v3;
                w2 = w0;
                z2 = z;
                p7 = p3;
                w12 = w10;
                f2 = f0;
            }
            ((s)o2).endDefaults();
            k0 k00 = a3.getValue(G.a.INSTANCE.getLabelTextFont(), ((s)o2), 6);
            long v6 = d2.labelColor-vNxB06k$material3_release(z2);
            ((s)o2).startReplaceGroup(0xFEEF28D);
            a2 a20 = c2 == null ? null : c2.borderStroke$material3_release(z2, ((s)o2), v5 >> 9 & 14 | v5 >> 24 & 0x70);
            ((s)o2).endReplaceGroup();
            if(a20 != null) {
                r0 = (r)a20.getValue();
            }
            ChipKt.a(w2, a0, z2, p0, k00, v6, p7, p6, w12, d2, f2, r0, d.INSTANCE.getHeight-D9Ej5fM(), ChipKt.b, o4, ((s)o2), v5 >> 6 & 14 | v5 << 3 & 0x70 | v5 >> 3 & 0x380 | v5 << 6 & 0x1C00 | 0x380000 & v5 << 6 | 0x1C00000 & v5 << 6 | 0xE000000 & v5 << 6 | 0x70000000 & v5 << 6, v5 >> 24 & 14 | 0xD80 | v4 << 12 & 0xE000);
            z1 = z2;
            p4 = p6;
            w11 = w12;
            d1 = d2;
            f1 = f2;
            c1 = c2;
            o3 = o4;
            w1 = w2;
            p5 = p7;
        }
        else {
            ((s)o2).skipToGroupEnd();
            p4 = p2;
            w11 = w10;
            d1 = d0;
            c1 = c0;
            w1 = w0;
            z1 = z;
            p5 = p3;
            f1 = f0;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, p0, w1, z1, p5, p4, w11, d1, f1, c1, o3, v, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final C $border;
                final D $colors;
                final F $elevation;
                final boolean $enabled;
                final o $interactionSource;
                final p $label;
                final p $leadingIcon;
                final w $modifier;
                final a $onClick;
                final w1 $shape;
                final p $trailingIcon;

                {
                    this.$onClick = a0;
                    this.$label = p0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$leadingIcon = p1;
                    this.$trailingIcon = p2;
                    this.$shape = w10;
                    this.$colors = d0;
                    this.$elevation = f0;
                    this.$border = c0;
                    this.$interactionSource = o0;
                    this.$$changed = v;
                    this.$$changed1 = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    ChipKt.AssistChip(this.$onClick, this.$label, this.$modifier, this.$enabled, this.$leadingIcon, this.$trailingIcon, this.$shape, this.$colors, this.$elevation, this.$border, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final void ElevatedAssistChip(a a0, p p0, w w0, boolean z, p p1, p p2, w1 w10, D d0, F f0, r r0, o o0, androidx.compose.runtime.o o1, int v, int v1, int v2) {
        o o3;
        F f1;
        p p5;
        boolean z1;
        w w1;
        r r1;
        D d1;
        w1 w11;
        p p4;
        o o4;
        int v5;
        w1 w12;
        p p7;
        boolean z2;
        r r2;
        F f2;
        D d2;
        p p6;
        w w2;
        int v4;
        p p3;
        int v3;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0x5F0E902E);
        if((v2 & 1) == 0) {
            v3 = (v & 6) == 0 ? (((s)o2).changedInstance(a0) ? 4 : 2) | v : v;
        }
        else {
            v3 = v | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v3 |= (((s)o2).changedInstance(p0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v3 |= (((s)o2).changed(w0) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v3 |= (((s)o2).changed(z) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
            p3 = p1;
        }
        else if((v & 0x6000) == 0) {
            p3 = p1;
            v3 |= (((s)o2).changedInstance(p3) ? 0x4000 : 0x2000);
        }
        else {
            p3 = p1;
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v3 |= (((s)o2).changedInstance(p2) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v3 |= ((v2 & 0x40) != 0 || !((s)o2).changed(w10) ? 0x80000 : 0x100000);
        }
        if((0xC00000 & v) == 0) {
            v3 |= ((v2 & 0x80) != 0 || !((s)o2).changed(d0) ? 0x400000 : 0x800000);
        }
        if((0x6000000 & v) == 0) {
            v3 |= ((v2 & 0x100) != 0 || !((s)o2).changed(f0) ? 0x2000000 : 0x4000000);
        }
        if((v2 & 0x200) != 0) {
            v3 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v3 |= (((s)o2).changed(r0) ? 0x20000000 : 0x10000000);
        }
        if((v2 & 0x400) == 0) {
            v4 = (v1 & 6) == 0 ? v1 | (((s)o2).changed(o0) ? 4 : 2) : v1;
        }
        else {
            v4 = v1 | 6;
        }
        if((v3 & 306783379) != 306783378 || (v4 & 3) != 2 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v2 & 4) == 0 ? w0 : w.Companion;
                z2 = (v2 & 8) == 0 ? z : true;
                if((v2 & 16) != 0) {
                    p3 = null;
                }
                p6 = (v2 & 0x20) == 0 ? p2 : null;
                if((v2 & 0x40) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = d.INSTANCE.getShape(((s)o2), 6);
                    v3 &= 0xFFC7FFFF;
                }
                if((v2 & 0x80) == 0) {
                    d2 = d0;
                }
                else {
                    d2 = d.INSTANCE.elevatedAssistChipColors(((s)o2), 6);
                    v3 &= 0xFE3FFFFF;
                }
                if((v2 & 0x100) == 0) {
                    f2 = f0;
                }
                else {
                    f2 = d.INSTANCE.elevatedAssistChipElevation-aqJV_2Y(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ((s)o2), 0x180000, 0x3F);
                    v3 &= 0xF1FFFFFF;
                }
                r2 = (v2 & 0x200) == 0 ? r0 : null;
                if((v2 & 0x400) == 0) {
                    p7 = p3;
                    v5 = v3;
                    o4 = o0;
                }
                else {
                    p7 = p3;
                    v5 = v3;
                    o4 = null;
                }
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v2 & 0x40) != 0) {
                    v3 &= 0xFFC7FFFF;
                }
                if((v2 & 0x80) != 0) {
                    v3 &= 0xFE3FFFFF;
                }
                if((v2 & 0x100) != 0) {
                    v3 &= 0xF1FFFFFF;
                }
                w2 = w0;
                p6 = p2;
                d2 = d0;
                f2 = f0;
                r2 = r0;
                z2 = z;
                p7 = p3;
                w12 = w10;
                v5 = v3;
                o4 = o0;
            }
            ((s)o2).endDefaults();
            ChipKt.a(w2, a0, z2, p0, a3.getValue(G.a.INSTANCE.getLabelTextFont(), ((s)o2), 6), d2.labelColor-vNxB06k$material3_release(z2), p7, p6, w12, d2, f2, r2, d.INSTANCE.getHeight-D9Ej5fM(), ChipKt.b, o4, ((s)o2), v5 >> 6 & 14 | v5 << 3 & 0x70 | v5 >> 3 & 0x380 | v5 << 6 & 0x1C00 | 0x380000 & v5 << 6 | 0x1C00000 & v5 << 6 | 0xE000000 & v5 << 6 | v5 << 6 & 0x70000000, v5 >> 24 & 0x70 | (v5 >> 24 & 14 | 0xD80) | v4 << 12 & 0xE000);
            p5 = p7;
            z1 = z2;
            f1 = f2;
            w11 = w12;
            d1 = d2;
            o3 = o4;
            r1 = r2;
            w1 = w2;
            p4 = p6;
        }
        else {
            ((s)o2).skipToGroupEnd();
            p4 = p2;
            w11 = w10;
            d1 = d0;
            r1 = r0;
            w1 = w0;
            z1 = z;
            p5 = p3;
            f1 = f0;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, p0, w1, z1, p5, p4, w11, d1, f1, r1, o3, v, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final r $border;
                final D $colors;
                final F $elevation;
                final boolean $enabled;
                final o $interactionSource;
                final p $label;
                final p $leadingIcon;
                final w $modifier;
                final a $onClick;
                final w1 $shape;
                final p $trailingIcon;

                {
                    this.$onClick = a0;
                    this.$label = p0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$leadingIcon = p1;
                    this.$trailingIcon = p2;
                    this.$shape = w10;
                    this.$colors = d0;
                    this.$elevation = f0;
                    this.$border = r0;
                    this.$interactionSource = o0;
                    this.$$changed = v;
                    this.$$changed1 = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    ChipKt.ElevatedAssistChip(this.$onClick, this.$label, this.$modifier, this.$enabled, this.$leadingIcon, this.$trailingIcon, this.$shape, this.$colors, this.$elevation, this.$border, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    @f
    public static final void ElevatedAssistChip(a a0, p p0, w w0, boolean z, p p1, p p2, w1 w10, D d0, F f0, C c0, o o0, androidx.compose.runtime.o o1, int v, int v1, int v2) {
        o o3;
        F f1;
        p p5;
        boolean z1;
        w w1;
        C c1;
        D d1;
        w1 w11;
        p p4;
        o o4;
        D d2;
        p p7;
        boolean z2;
        int v5;
        C c2;
        F f2;
        w1 w12;
        p p6;
        w w2;
        int v4;
        p p3;
        int v3;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0x4D3D05C2);
        if((v2 & 1) == 0) {
            v3 = (v & 6) == 0 ? (((s)o2).changedInstance(a0) ? 4 : 2) | v : v;
        }
        else {
            v3 = v | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v3 |= (((s)o2).changedInstance(p0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v3 |= (((s)o2).changed(w0) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v3 |= (((s)o2).changed(z) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
            p3 = p1;
        }
        else if((v & 0x6000) == 0) {
            p3 = p1;
            v3 |= (((s)o2).changedInstance(p3) ? 0x4000 : 0x2000);
        }
        else {
            p3 = p1;
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v3 |= (((s)o2).changedInstance(p2) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v3 |= ((v2 & 0x40) != 0 || !((s)o2).changed(w10) ? 0x80000 : 0x100000);
        }
        if((0xC00000 & v) == 0) {
            v3 |= ((v2 & 0x80) != 0 || !((s)o2).changed(d0) ? 0x400000 : 0x800000);
        }
        if((0x6000000 & v) == 0) {
            v3 |= ((v2 & 0x100) != 0 || !((s)o2).changed(f0) ? 0x2000000 : 0x4000000);
        }
        if((v2 & 0x200) != 0) {
            v3 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v3 |= (((s)o2).changed(c0) ? 0x20000000 : 0x10000000);
        }
        if((v2 & 0x400) == 0) {
            v4 = (v1 & 6) == 0 ? v1 | (((s)o2).changed(o0) ? 4 : 2) : v1;
        }
        else {
            v4 = v1 | 6;
        }
        if((v3 & 306783379) != 306783378 || (v4 & 3) != 2 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            r r0 = null;
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v2 & 4) == 0 ? w0 : w.Companion;
                z2 = (v2 & 8) == 0 ? z : true;
                if((v2 & 16) != 0) {
                    p3 = null;
                }
                p6 = (v2 & 0x20) == 0 ? p2 : null;
                if((v2 & 0x40) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = d.INSTANCE.getShape(((s)o2), 6);
                    v3 &= 0xFFC7FFFF;
                }
                if((v2 & 0x80) == 0) {
                    d2 = d0;
                }
                else {
                    d2 = d.INSTANCE.elevatedAssistChipColors(((s)o2), 6);
                    v3 &= 0xFE3FFFFF;
                }
                if((v2 & 0x100) == 0) {
                    f2 = f0;
                }
                else {
                    f2 = d.INSTANCE.elevatedAssistChipElevation-aqJV_2Y(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ((s)o2), 0x180000, 0x3F);
                    v3 &= 0xF1FFFFFF;
                }
                c2 = (v2 & 0x200) == 0 ? c0 : null;
                if((v2 & 0x400) == 0) {
                    v5 = v3;
                    p7 = p3;
                    o4 = o0;
                }
                else {
                    Object object0 = ((s)o2).rememberedValue();
                    if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                        object0 = n.MutableInteractionSource();
                        ((s)o2).updateRememberedValue(object0);
                    }
                    v5 = v3;
                    o4 = (o)object0;
                    p7 = p3;
                }
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v2 & 0x40) != 0) {
                    v3 &= 0xFFC7FFFF;
                }
                if((v2 & 0x80) != 0) {
                    v3 &= 0xFE3FFFFF;
                }
                if((v2 & 0x100) != 0) {
                    v3 &= 0xF1FFFFFF;
                }
                w2 = w0;
                p6 = p2;
                w12 = w10;
                f2 = f0;
                c2 = c0;
                v5 = v3;
                z2 = z;
                p7 = p3;
                d2 = d0;
                o4 = o0;
            }
            ((s)o2).endDefaults();
            k0 k00 = a3.getValue(G.a.INSTANCE.getLabelTextFont(), ((s)o2), 6);
            long v6 = d2.labelColor-vNxB06k$material3_release(z2);
            float f3 = d.INSTANCE.getHeight-D9Ej5fM();
            ((s)o2).startReplaceGroup(1552007127);
            a2 a20 = c2 == null ? null : c2.borderStroke$material3_release(z2, ((s)o2), v5 >> 9 & 14 | v5 >> 24 & 0x70);
            ((s)o2).endReplaceGroup();
            if(a20 != null) {
                r0 = (r)a20.getValue();
            }
            ChipKt.a(w2, a0, z2, p0, k00, v6, p7, p6, w12, d2, f2, r0, f3, ChipKt.b, o4, ((s)o2), v5 << 6 & 0x1C00 | (v5 >> 6 & 14 | v5 << 3 & 0x70 | v5 >> 3 & 0x380) | 0x380000 & v5 << 6 | 0x1C00000 & v5 << 6 | 0xE000000 & v5 << 6 | 0x70000000 & v5 << 6, v5 >> 24 & 14 | 0xD80 | v4 << 12 & 0xE000);
            p5 = p7;
            w1 = w2;
            z1 = z2;
            p4 = p6;
            w11 = w12;
            d1 = d2;
            f1 = f2;
            c1 = c2;
            o3 = o4;
        }
        else {
            ((s)o2).skipToGroupEnd();
            p4 = p2;
            w11 = w10;
            d1 = d0;
            c1 = c0;
            w1 = w0;
            z1 = z;
            p5 = p3;
            f1 = f0;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, p0, w1, z1, p5, p4, w11, d1, f1, c1, o3, v, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final C $border;
                final D $colors;
                final F $elevation;
                final boolean $enabled;
                final o $interactionSource;
                final p $label;
                final p $leadingIcon;
                final w $modifier;
                final a $onClick;
                final w1 $shape;
                final p $trailingIcon;

                {
                    this.$onClick = a0;
                    this.$label = p0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$leadingIcon = p1;
                    this.$trailingIcon = p2;
                    this.$shape = w10;
                    this.$colors = d0;
                    this.$elevation = f0;
                    this.$border = c0;
                    this.$interactionSource = o0;
                    this.$$changed = v;
                    this.$$changed1 = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    ChipKt.ElevatedAssistChip(this.$onClick, this.$label, this.$modifier, this.$enabled, this.$leadingIcon, this.$trailingIcon, this.$shape, this.$colors, this.$elevation, this.$border, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final void ElevatedFilterChip(boolean z, a a0, p p0, w w0, boolean z1, p p1, p p2, w1 w10, W1 w11, Y1 y10, r r0, o o0, androidx.compose.runtime.o o1, int v, int v1, int v2) {
        o o3;
        w w1;
        r r1;
        Y1 y11;
        W1 w13;
        w1 w12;
        p p4;
        p p3;
        boolean z2;
        p p6;
        w w2;
        o o4;
        r r2;
        Y1 y12;
        W1 w15;
        w1 w14;
        p p5;
        boolean z3;
        int v4;
        int v3;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0xF9A4B0A3);
        if((v2 & 1) == 0) {
            v3 = (v & 6) == 0 ? (((s)o2).changed(z) ? 4 : 2) | v : v;
        }
        else {
            v3 = v | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v3 |= (((s)o2).changedInstance(a0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v3 |= (((s)o2).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v3 |= (((s)o2).changed(w0) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v3 |= (((s)o2).changed(z1) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v3 |= (((s)o2).changedInstance(p1) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v3 |= (((s)o2).changedInstance(p2) ? 0x100000 : 0x80000);
        }
        if((v & 0xC00000) == 0) {
            v3 |= ((v2 & 0x80) != 0 || !((s)o2).changed(w10) ? 0x400000 : 0x800000);
        }
        if((0x6000000 & v) == 0) {
            v3 |= ((v2 & 0x100) != 0 || !((s)o2).changed(w11) ? 0x2000000 : 0x4000000);
        }
        if((0x30000000 & v) == 0) {
            v3 |= ((v2 & 0x200) != 0 || !((s)o2).changed(y10) ? 0x10000000 : 0x20000000);
        }
        if((v2 & 0x400) == 0) {
            v4 = (v1 & 6) == 0 ? v1 | (((s)o2).changed(r0) ? 4 : 2) : v1;
        }
        else {
            v4 = v1 | 6;
        }
        if((v2 & 0x800) != 0) {
            v4 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v4 |= (((s)o2).changed(o0) ? 0x20 : 16);
        }
        if((v3 & 306783379) != 306783378 || (v4 & 19) != 18 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v2 & 8) == 0 ? w0 : w.Companion;
                z3 = (v2 & 16) == 0 ? z1 : true;
                p6 = (v2 & 0x20) == 0 ? p1 : null;
                p5 = (v2 & 0x40) == 0 ? p2 : null;
                if((v2 & 0x80) == 0) {
                    w14 = w10;
                }
                else {
                    w14 = F0.INSTANCE.getShape(((s)o2), 6);
                    v3 &= 0xFE3FFFFF;
                }
                if((v2 & 0x100) == 0) {
                    w15 = w11;
                }
                else {
                    w15 = F0.INSTANCE.elevatedFilterChipColors(((s)o2), 6);
                    v3 &= 0xF1FFFFFF;
                }
                if((v2 & 0x200) == 0) {
                    y12 = y10;
                }
                else {
                    y12 = F0.INSTANCE.elevatedFilterChipElevation-aqJV_2Y(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ((s)o2), 0x180000, 0x3F);
                    v3 &= 0x8FFFFFFF;
                }
                r2 = (v2 & 0x400) == 0 ? r0 : null;
                o4 = (v2 & 0x800) == 0 ? o0 : null;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v2 & 0x80) != 0) {
                    v3 &= 0xFE3FFFFF;
                }
                if((v2 & 0x100) != 0) {
                    v3 &= 0xF1FFFFFF;
                }
                if((v2 & 0x200) != 0) {
                    v3 &= 0x8FFFFFFF;
                }
                z3 = z1;
                p5 = p2;
                w14 = w10;
                w15 = w11;
                y12 = y10;
                r2 = r0;
                o4 = o0;
                w2 = w0;
                p6 = p1;
            }
            ((s)o2).endDefaults();
            ChipKt.b(z, w2, a0, z3, p0, a3.getValue(y.INSTANCE.getLabelTextFont(), ((s)o2), 6), p6, null, p5, w14, w15, y12, r2, F0.INSTANCE.getHeight-D9Ej5fM(), ChipKt.c, o4, ((s)o2), v3 & 14 | 0xC00000 | v3 >> 6 & 0x70 | v3 << 3 & 0x380 | v3 >> 3 & 0x1C00 | v3 << 6 & 0xE000 | v3 << 3 & 0x380000 | 0xE000000 & v3 << 6 | 0x70000000 & v3 << 6, v3 >> 24 & 0x70 | (v3 >> 24 & 14 | 0x6C00) | v4 << 6 & 0x380 | v4 << 12 & 0x70000);
            z2 = z3;
            y11 = y12;
            w13 = w15;
            p4 = p5;
            w1 = w2;
            r1 = r2;
            p3 = p6;
            w12 = w14;
            o3 = o4;
        }
        else {
            ((s)o2).skipToGroupEnd();
            z2 = z1;
            p3 = p1;
            p4 = p2;
            w12 = w10;
            w13 = w11;
            y11 = y10;
            r1 = r0;
            w1 = w0;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, a0, p0, w1, z2, p3, p4, w12, w13, y11, r1, o3, v, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final r $border;
                final W1 $colors;
                final Y1 $elevation;
                final boolean $enabled;
                final o $interactionSource;
                final p $label;
                final p $leadingIcon;
                final w $modifier;
                final a $onClick;
                final boolean $selected;
                final w1 $shape;
                final p $trailingIcon;

                {
                    this.$selected = z;
                    this.$onClick = a0;
                    this.$label = p0;
                    this.$modifier = w0;
                    this.$enabled = z1;
                    this.$leadingIcon = p1;
                    this.$trailingIcon = p2;
                    this.$shape = w10;
                    this.$colors = w11;
                    this.$elevation = y10;
                    this.$border = r0;
                    this.$interactionSource = o0;
                    this.$$changed = v;
                    this.$$changed1 = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    ChipKt.ElevatedFilterChip(this.$selected, this.$onClick, this.$label, this.$modifier, this.$enabled, this.$leadingIcon, this.$trailingIcon, this.$shape, this.$colors, this.$elevation, this.$border, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final void ElevatedSuggestionChip(a a0, p p0, w w0, boolean z, p p1, w1 w10, D d0, F f0, r r0, o o0, androidx.compose.runtime.o o1, int v, int v1) {
        r r1;
        D d1;
        w1 w11;
        p p3;
        boolean z1;
        w w1;
        o o3;
        F f1;
        F f2;
        int v3;
        D d2;
        w1 w12;
        p p4;
        boolean z2;
        o o4;
        r r2;
        w w2;
        F f3;
        p p2;
        int v2;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0xCF3191E7);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o2).changedInstance(a0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o2).changedInstance(p0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o2).changed(w0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o2).changed(z) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            p2 = p1;
        }
        else if((v & 0x6000) == 0) {
            p2 = p1;
            v2 |= (((s)o2).changedInstance(p2) ? 0x4000 : 0x2000);
        }
        else {
            p2 = p1;
        }
        if((0x30000 & v) == 0) {
            v2 |= ((v1 & 0x20) != 0 || !((s)o2).changed(w10) ? 0x10000 : 0x20000);
        }
        if((0x180000 & v) == 0) {
            v2 |= ((v1 & 0x40) != 0 || !((s)o2).changed(d0) ? 0x80000 : 0x100000);
        }
        if((v & 0xC00000) == 0) {
            v2 |= ((v1 & 0x80) != 0 || !((s)o2).changed(f0) ? 0x400000 : 0x800000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o2).changed(r0) ? 0x4000000 : 0x2000000);
        }
        if((v1 & 0x200) != 0) {
            v2 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) != 306783378 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v1 & 4) == 0 ? w0 : w.Companion;
                z2 = (v1 & 8) == 0 ? z : true;
                o4 = null;
                if((v1 & 16) != 0) {
                    p2 = null;
                }
                if((v1 & 0x20) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = w2.INSTANCE.getShape(((s)o2), 6);
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x40) == 0) {
                    d2 = d0;
                }
                else {
                    d2 = w2.INSTANCE.elevatedSuggestionChipColors(((s)o2), 6);
                    v2 &= 0xFFC7FFFF;
                }
                if((v1 & 0x80) == 0) {
                    f3 = f0;
                }
                else {
                    f3 = w2.INSTANCE.elevatedSuggestionChipElevation-aqJV_2Y(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ((s)o2), 0x180000, 0x3F);
                    v2 &= 0xFE3FFFFF;
                }
                r2 = (v1 & 0x100) == 0 ? r0 : null;
                if((v1 & 0x200) == 0) {
                    o4 = o0;
                }
                p4 = p2;
                v3 = v2;
                f2 = f3;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                if((v1 & 0x80) != 0) {
                    v2 &= 0xFE3FFFFF;
                }
                w2 = w0;
                r2 = r0;
                o4 = o0;
                z2 = z;
                p4 = p2;
                w12 = w10;
                d2 = d0;
                v3 = v2;
                f2 = f0;
            }
            ((s)o2).endDefaults();
            ChipKt.a(w2, a0, z2, p0, a3.getValue(c0.INSTANCE.getLabelTextFont(), ((s)o2), 6), d2.labelColor-vNxB06k$material3_release(z2), p4, null, w12, d2, f2, r2, w2.INSTANCE.getHeight-D9Ej5fM(), ChipKt.d, o4, ((s)o2), v3 >> 6 & 14 | 0xC00000 | v3 << 3 & 0x70 | v3 >> 3 & 0x380 | v3 << 6 & 0x1C00 | v3 << 6 & 0x380000 | 0xE000000 & v3 << 9 | v3 << 9 & 0x70000000, v3 >> 21 & 0x70 | (v3 >> 21 & 14 | 0xD80) | v3 >> 15 & 0xE000);
            w1 = w2;
            z1 = z2;
            d1 = d2;
            r1 = r2;
            p3 = p4;
            o3 = o4;
            w11 = w12;
            f1 = f2;
        }
        else {
            ((s)o2).skipToGroupEnd();
            f1 = f0;
            o3 = o0;
            w1 = w0;
            z1 = z;
            p3 = p2;
            w11 = w10;
            d1 = d0;
            r1 = r0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, p0, w1, z1, p3, w11, d1, f1, r1, o3, v, v1) {
                final int $$changed;
                final int $$default;
                final r $border;
                final D $colors;
                final F $elevation;
                final boolean $enabled;
                final p $icon;
                final o $interactionSource;
                final p $label;
                final w $modifier;
                final a $onClick;
                final w1 $shape;

                {
                    this.$onClick = a0;
                    this.$label = p0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$icon = p1;
                    this.$shape = w10;
                    this.$colors = d0;
                    this.$elevation = f0;
                    this.$border = r0;
                    this.$interactionSource = o0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    ChipKt.ElevatedSuggestionChip(this.$onClick, this.$label, this.$modifier, this.$enabled, this.$icon, this.$shape, this.$colors, this.$elevation, this.$border, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @f
    public static final void ElevatedSuggestionChip(a a0, p p0, w w0, boolean z, p p1, w1 w10, D d0, F f0, C c0, o o0, androidx.compose.runtime.o o1, int v, int v1) {
        C c1;
        D d1;
        w1 w11;
        p p3;
        boolean z1;
        w w1;
        o o3;
        F f1;
        o o4;
        int v3;
        F f2;
        D d2;
        p p4;
        boolean z2;
        C c2;
        w w2;
        p p2;
        int v2;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(1668751803);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o2).changedInstance(a0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o2).changedInstance(p0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o2).changed(w0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o2).changed(z) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            p2 = p1;
        }
        else if((v & 0x6000) == 0) {
            p2 = p1;
            v2 |= (((s)o2).changedInstance(p2) ? 0x4000 : 0x2000);
        }
        else {
            p2 = p1;
        }
        if((0x30000 & v) == 0) {
            v2 |= ((v1 & 0x20) != 0 || !((s)o2).changed(w10) ? 0x10000 : 0x20000);
        }
        if((0x180000 & v) == 0) {
            v2 |= ((v1 & 0x40) != 0 || !((s)o2).changed(d0) ? 0x80000 : 0x100000);
        }
        if((v & 0xC00000) == 0) {
            v2 |= ((v1 & 0x80) != 0 || !((s)o2).changed(f0) ? 0x400000 : 0x800000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o2).changed(c0) ? 0x4000000 : 0x2000000);
        }
        if((v1 & 0x200) != 0) {
            v2 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) != 306783378 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v1 & 4) == 0 ? w0 : w.Companion;
                z2 = (v1 & 8) == 0 ? z : true;
                if((v1 & 16) != 0) {
                    p2 = null;
                }
                if((v1 & 0x20) == 0) {
                    w11 = w10;
                }
                else {
                    w11 = w2.INSTANCE.getShape(((s)o2), 6);
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x40) == 0) {
                    d2 = d0;
                }
                else {
                    d2 = w2.INSTANCE.elevatedSuggestionChipColors(((s)o2), 6);
                    v2 &= 0xFFC7FFFF;
                }
                if((v1 & 0x80) == 0) {
                    f2 = f0;
                }
                else {
                    f2 = w2.INSTANCE.elevatedSuggestionChipElevation-aqJV_2Y(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ((s)o2), 0x180000, 0x3F);
                    v2 &= 0xFE3FFFFF;
                }
                c2 = (v1 & 0x100) == 0 ? c0 : null;
                if((v1 & 0x200) == 0) {
                    p4 = p2;
                    v3 = v2;
                    o4 = o0;
                }
                else {
                    Object object0 = ((s)o2).rememberedValue();
                    if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                        object0 = n.MutableInteractionSource();
                        ((s)o2).updateRememberedValue(object0);
                    }
                    o4 = (o)object0;
                    p4 = p2;
                    v3 = v2;
                }
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                if((v1 & 0x80) != 0) {
                    v2 &= 0xFE3FFFFF;
                }
                w2 = w0;
                c2 = c0;
                z2 = z;
                p4 = p2;
                w11 = w10;
                d2 = d0;
                f2 = f0;
                v3 = v2;
                o4 = o0;
            }
            ((s)o2).endDefaults();
            k0 k00 = a3.getValue(c0.INSTANCE.getLabelTextFont(), ((s)o2), 6);
            long v4 = d2.labelColor-vNxB06k$material3_release(z2);
            ((s)o2).startReplaceGroup(0x7E784A92);
            a2 a20 = c2 == null ? null : c2.borderStroke$material3_release(z2, ((s)o2), v3 >> 9 & 14 | v3 >> 21 & 0x70);
            ((s)o2).endReplaceGroup();
            ChipKt.a(w2, a0, z2, p0, k00, v4, p4, null, w11, d2, f2, (a20 == null ? null : ((r)a20.getValue())), w2.INSTANCE.getHeight-D9Ej5fM(), ChipKt.d, o4, ((s)o2), v3 >> 6 & 14 | 0xC00000 | v3 << 3 & 0x70 | v3 >> 3 & 0x380 | v3 << 6 & 0x1C00 | v3 << 6 & 0x380000 | 0xE000000 & v3 << 9 | v3 << 9 & 0x70000000, v3 >> 21 & 14 | 0xD80 | v3 >> 15 & 0xE000);
            w1 = w2;
            z1 = z2;
            d1 = d2;
            f1 = f2;
            c1 = c2;
            p3 = p4;
            o3 = o4;
        }
        else {
            ((s)o2).skipToGroupEnd();
            f1 = f0;
            o3 = o0;
            w1 = w0;
            z1 = z;
            p3 = p2;
            w11 = w10;
            d1 = d0;
            c1 = c0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, p0, w1, z1, p3, w11, d1, f1, c1, o3, v, v1) {
                final int $$changed;
                final int $$default;
                final C $border;
                final D $colors;
                final F $elevation;
                final boolean $enabled;
                final p $icon;
                final o $interactionSource;
                final p $label;
                final w $modifier;
                final a $onClick;
                final w1 $shape;

                {
                    this.$onClick = a0;
                    this.$label = p0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$icon = p1;
                    this.$shape = w10;
                    this.$colors = d0;
                    this.$elevation = f0;
                    this.$border = c0;
                    this.$interactionSource = o0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    ChipKt.ElevatedSuggestionChip(this.$onClick, this.$label, this.$modifier, this.$enabled, this.$icon, this.$shape, this.$colors, this.$elevation, this.$border, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void FilterChip(boolean z, a a0, p p0, w w0, boolean z1, p p1, p p2, w1 w10, W1 w11, Y1 y10, r r0, o o0, androidx.compose.runtime.o o1, int v, int v1, int v2) {
        o o3;
        p p4;
        w w1;
        p p3;
        r r1;
        Y1 y11;
        W1 w13;
        w1 w12;
        boolean z2;
        o o4;
        int v6;
        p p6;
        w w2;
        int v5;
        r r2;
        Y1 y12;
        W1 w15;
        w1 w14;
        p p5;
        boolean z3;
        int v3;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0x99F52C2D);
        if((v2 & 1) == 0) {
            v3 = (v & 6) == 0 ? (((s)o2).changed(z) ? 4 : 2) | v : v;
        }
        else {
            v3 = v | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v3 |= (((s)o2).changedInstance(a0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v3 |= (((s)o2).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v3 |= (((s)o2).changed(w0) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v3 |= (((s)o2).changed(z1) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v3 |= (((s)o2).changedInstance(p1) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v3 |= (((s)o2).changedInstance(p2) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v3 |= ((v2 & 0x80) != 0 || !((s)o2).changed(w10) ? 0x400000 : 0x800000);
        }
        if((0x6000000 & v) == 0) {
            v3 |= ((v2 & 0x100) != 0 || !((s)o2).changed(w11) ? 0x2000000 : 0x4000000);
        }
        if((0x30000000 & v) == 0) {
            v3 |= ((v2 & 0x200) != 0 || !((s)o2).changed(y10) ? 0x10000000 : 0x20000000);
        }
        int v4 = (v1 & 6) == 0 ? v1 | ((v2 & 0x400) != 0 || !((s)o2).changed(r0) ? 2 : 4) : v1;
        if((v2 & 0x800) != 0) {
            v4 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v4 |= (((s)o2).changed(o0) ? 0x20 : 16);
        }
        if((306783379 & v3) != 306783378 || (v4 & 19) != 18 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v2 & 8) == 0 ? w0 : w.Companion;
                z3 = (v2 & 16) == 0 ? z1 : true;
                p6 = (v2 & 0x20) == 0 ? p1 : null;
                p p7 = (v2 & 0x40) == 0 ? p2 : null;
                if((v2 & 0x80) == 0) {
                    w14 = w10;
                }
                else {
                    w14 = F0.INSTANCE.getShape(((s)o2), 6);
                    v3 &= 0xFE3FFFFF;
                }
                if((v2 & 0x100) == 0) {
                    w15 = w11;
                }
                else {
                    w15 = F0.INSTANCE.filterChipColors(((s)o2), 6);
                    v3 &= 0xF1FFFFFF;
                }
                if((v2 & 0x200) == 0) {
                    y12 = y10;
                }
                else {
                    y12 = F0.INSTANCE.filterChipElevation-aqJV_2Y(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ((s)o2), 0x180000, 0x3F);
                    v3 &= 0x8FFFFFFF;
                }
                if((v2 & 0x400) == 0) {
                    r2 = r0;
                }
                else {
                    r2 = F0.INSTANCE.filterChipBorder-_7El2pE(z3, z, 0L, 0L, 0L, 0L, 0.0f, 0.0f, ((s)o2), v3 >> 12 & 14 | 0x6000000 | v3 << 3 & 0x70, 0xFC);
                    v4 &= -15;
                }
                if((v2 & 0x800) == 0) {
                    p5 = p7;
                    v5 = v4;
                    v6 = v3;
                    o4 = o0;
                }
                else {
                    p5 = p7;
                    v5 = v4;
                    v6 = v3;
                    o4 = null;
                }
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v2 & 0x80) != 0) {
                    v3 &= 0xFE3FFFFF;
                }
                if((v2 & 0x100) != 0) {
                    v3 &= 0xF1FFFFFF;
                }
                if((v2 & 0x200) != 0) {
                    v3 &= 0x8FFFFFFF;
                }
                if((v2 & 0x400) != 0) {
                    v4 &= -15;
                }
                z3 = z1;
                p5 = p2;
                w14 = w10;
                w15 = w11;
                y12 = y10;
                r2 = r0;
                v5 = v4;
                w2 = w0;
                p6 = p1;
                v6 = v3;
                o4 = o0;
            }
            ((s)o2).endDefaults();
            ChipKt.b(z, w2, a0, z3, p0, a3.getValue(y.INSTANCE.getLabelTextFont(), ((s)o2), 6), p6, null, p5, w14, w15, y12, r2, F0.INSTANCE.getHeight-D9Ej5fM(), ChipKt.c, o4, ((s)o2), v6 & 14 | 0xC00000 | v6 >> 6 & 0x70 | v6 << 3 & 0x380 | v6 >> 3 & 0x1C00 | v6 << 6 & 0xE000 | v6 << 3 & 0x380000 | 0xE000000 & v6 << 6 | 0x70000000 & v6 << 6, v6 >> 24 & 0x70 | (v6 >> 24 & 14 | 0x6C00) | v5 << 6 & 0x380 | v5 << 12 & 0x70000);
            y11 = y12;
            w13 = w15;
            w12 = w14;
            p4 = p5;
            r1 = r2;
            w1 = w2;
            z2 = z3;
            p3 = p6;
            o3 = o4;
        }
        else {
            ((s)o2).skipToGroupEnd();
            z2 = z1;
            w12 = w10;
            w13 = w11;
            y11 = y10;
            r1 = r0;
            p3 = p1;
            w1 = w0;
            p4 = p2;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, a0, p0, w1, z2, p3, p4, w12, w13, y11, r1, o3, v, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final r $border;
                final W1 $colors;
                final Y1 $elevation;
                final boolean $enabled;
                final o $interactionSource;
                final p $label;
                final p $leadingIcon;
                final w $modifier;
                final a $onClick;
                final boolean $selected;
                final w1 $shape;
                final p $trailingIcon;

                {
                    this.$selected = z;
                    this.$onClick = a0;
                    this.$label = p0;
                    this.$modifier = w0;
                    this.$enabled = z1;
                    this.$leadingIcon = p1;
                    this.$trailingIcon = p2;
                    this.$shape = w10;
                    this.$colors = w11;
                    this.$elevation = y10;
                    this.$border = r0;
                    this.$interactionSource = o0;
                    this.$$changed = v;
                    this.$$changed1 = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    ChipKt.FilterChip(this.$selected, this.$onClick, this.$label, this.$modifier, this.$enabled, this.$leadingIcon, this.$trailingIcon, this.$shape, this.$colors, this.$elevation, this.$border, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final void InputChip(boolean z, a a0, p p0, w w0, boolean z1, p p1, p p2, p p3, w1 w10, W1 w11, Y1 y10, r r0, o o0, androidx.compose.runtime.o o1, int v, int v1, int v2) {
        W1 w13;
        boolean z2;
        o o3;
        r r1;
        Y1 y11;
        w1 w12;
        p p6;
        p p5;
        p p4;
        w w1;
        androidx.compose.runtime.internal.a a1;
        p p12;
        r r2;
        Y1 y12;
        int v6;
        int v5;
        o o4;
        w1 w14;
        p p9;
        p p8;
        p p7;
        boolean z3;
        w w2;
        r r3;
        Y1 y13;
        p p11;
        int v3;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0x62E13C03);
        if((v2 & 1) == 0) {
            v3 = (v & 6) == 0 ? (((s)o2).changed(z) ? 4 : 2) | v : v;
        }
        else {
            v3 = v | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v3 |= (((s)o2).changedInstance(a0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v3 |= (((s)o2).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v3 |= (((s)o2).changed(w0) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v3 |= (((s)o2).changed(z1) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v3 |= (((s)o2).changedInstance(p1) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v3 |= (((s)o2).changedInstance(p2) ? 0x100000 : 0x80000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v3 |= (((s)o2).changedInstance(p3) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v) == 0) {
            v3 |= ((v2 & 0x100) != 0 || !((s)o2).changed(w10) ? 0x2000000 : 0x4000000);
        }
        if((0x30000000 & v) == 0) {
            v3 |= ((v2 & 0x200) != 0 || !((s)o2).changed(w11) ? 0x10000000 : 0x20000000);
        }
        int v4 = (v1 & 6) == 0 ? ((v2 & 0x400) != 0 || !((s)o2).changed(y10) ? 2 : 4) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v4 |= ((v2 & 0x800) != 0 || !((s)o2).changed(r0) ? 16 : 0x20);
        }
        if((v2 & 0x1000) != 0) {
            v4 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v4 |= (((s)o2).changed(o0) ? 0x100 : 0x80);
        }
        if((306783379 & v3) != 306783378 || (v4 & 0x93) != 0x92 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v2 & 8) == 0 ? w0 : w.Companion;
                z3 = (v2 & 16) == 0 ? z1 : true;
                p7 = (v2 & 0x20) == 0 ? p1 : null;
                p8 = (v2 & 0x40) == 0 ? p2 : null;
                p p10 = (v2 & 0x80) == 0 ? p3 : null;
                if((v2 & 0x100) == 0) {
                    w14 = w10;
                }
                else {
                    w14 = L0.INSTANCE.getShape(((s)o2), 6);
                    v3 &= 0xF1FFFFFF;
                }
                if((v2 & 0x200) == 0) {
                    p11 = p10;
                    w13 = w11;
                }
                else {
                    p11 = p10;
                    w13 = L0.INSTANCE.inputChipColors(((s)o2), 6);
                    v3 &= 0x8FFFFFFF;
                }
                if((v2 & 0x400) == 0) {
                    y13 = y10;
                }
                else {
                    y13 = L0.INSTANCE.inputChipElevation-aqJV_2Y(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ((s)o2), 0x180000, 0x3F);
                    v4 &= -15;
                }
                if((v2 & 0x800) == 0) {
                    r3 = r0;
                }
                else {
                    r3 = L0.INSTANCE.inputChipBorder-_7El2pE(z3, z, 0L, 0L, 0L, 0L, 0.0f, 0.0f, ((s)o2), v3 >> 12 & 14 | 0x6000000 | v3 << 3 & 0x70, 0xFC);
                    v4 &= 0xFFFFFF8F;
                }
                if((v2 & 0x1000) == 0) {
                    o4 = o0;
                    v5 = v3;
                    v6 = v4;
                }
                else {
                    v5 = v3;
                    v6 = v4;
                    o4 = null;
                }
                y12 = y13;
                r2 = r3;
                p9 = p11;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v2 & 0x100) != 0) {
                    v3 &= 0xF1FFFFFF;
                }
                if((v2 & 0x200) != 0) {
                    v3 &= 0x8FFFFFFF;
                }
                if((v2 & 0x400) != 0) {
                    v4 &= -15;
                }
                if((v2 & 0x800) != 0) {
                    v4 &= 0xFFFFFF8F;
                }
                w2 = w0;
                z3 = z1;
                p7 = p1;
                p8 = p2;
                p9 = p3;
                w14 = w10;
                w13 = w11;
                o4 = o0;
                v5 = v3;
                v6 = v4;
                y12 = y10;
                r2 = r0;
            }
            ((s)o2).endDefaults();
            ((s)o2).startReplaceGroup(0x18E8F774);
            if(p8 == null) {
                p12 = null;
                a1 = null;
            }
            else {
                p12 = p8;
                a1 = b.rememberComposableLambda(1154227507, true, new p((z3 ? 1.0f : 0.38f), f2.getValue(A.INSTANCE.getAvatarShape(), ((s)o2), 6), p8) {
                    final p $avatar;
                    final float $avatarOpacity;
                    final w1 $avatarShape;

                    {
                        this.$avatarOpacity = f;
                        this.$avatarShape = w10;
                        this.$avatar = p0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.o o0, int v) {
                        if((v & 3) == 2 && ((s)o0).getSkipping()) {
                            ((s)o0).skipToGroupEnd();
                            return;
                        }
                        t t0 = w.Companion;
                        boolean z = ((s)o0).changed(this.$avatarOpacity);
                        boolean z1 = ((s)o0).changed(this.$avatarShape);
                        float f = this.$avatarOpacity;
                        w1 w10 = this.$avatarShape;
                        Object object0 = ((s)o0).rememberedValue();
                        if((z | z1) != 0 || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                            object0 = new l(w10) {
                                final float $avatarOpacity;
                                final w1 $avatarShape;

                                {
                                    this.$avatarOpacity = f;
                                    this.$avatarShape = w10;
                                    super(1);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    this.invoke(((x0)object0));
                                    return L.INSTANCE;
                                }

                                public final void invoke(x0 x00) {
                                    ((q1)x00).setAlpha(this.$avatarOpacity);
                                    ((q1)x00).setShape(this.$avatarShape);
                                    ((q1)x00).setClip(true);
                                }
                            };
                            ((s)o0).updateRememberedValue(object0);
                        }
                        w w0 = w0.graphicsLayer(t0, ((l)object0));
                        p p0 = this.$avatar;
                        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
                        int v1 = k.getCurrentCompositeKeyHash(((s)o0), 0);
                        androidx.compose.runtime.F f1 = ((s)o0).getCurrentCompositionLocalMap();
                        w w1 = androidx.compose.ui.n.materializeModifier(((s)o0), w0);
                        androidx.compose.ui.node.f f2 = androidx.compose.ui.node.g.Companion;
                        a a0 = f2.getConstructor();
                        if(((s)o0).getApplier() == null) {
                            k.invalidApplier();
                        }
                        ((s)o0).startReusableNode();
                        if(((s)o0).getInserting()) {
                            ((s)o0).createNode(a0);
                        }
                        else {
                            ((s)o0).useNode();
                        }
                        androidx.compose.runtime.o o1 = Updater.constructor-impl(((s)o0));
                        p p1 = z.e(f2, o1, n00, o1, f1);
                        if(((s)o1).getInserting() || !kotlin.jvm.internal.A.areEqual(((s)o1).rememberedValue(), v1)) {
                            z.w(v1, ((s)o1), v1, p1);
                        }
                        boolean z2 = !j0.A(p0, ((s)o0), e.g(f2, ((s)o1), w1, 0));
                    }
                }, ((s)o2), 54);
            }
            ((s)o2).endReplaceGroup();
            ChipKt.b(z, w2, a0, z3, p0, a3.getValue(A.INSTANCE.getLabelTextFont(), ((s)o2), 6), p7, a1, p9, w14, w13, y12, r2, L0.INSTANCE.getHeight-D9Ej5fM(), PaddingKt.PaddingValues-a9UjIt4$default((a1 != null || p7 == null ? 4.0f : 8.0f), 0.0f, (p9 == null ? 4.0f : 8.0f), 0.0f, 10, null), o4, ((s)o2), v5 & 14 | v5 >> 6 & 0x70 | v5 << 3 & 0x380 | v5 >> 3 & 0x1C00 | v5 << 6 & 0xE000 | 0x380000 & v5 << 3 | 0xE000000 & v5 << 3 | v5 << 3 & 0x70000000, v5 >> 27 & 14 | 0xC00 | v6 << 3 & 0x70 | v6 << 3 & 0x380 | v6 << 9 & 0x70000);
            p5 = p12;
            r1 = r2;
            o3 = o4;
            w1 = w2;
            p4 = p7;
            w12 = w14;
            p6 = p9;
            y11 = y12;
            z2 = z3;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            p4 = p1;
            p5 = p2;
            p6 = p3;
            w12 = w10;
            y11 = y10;
            r1 = r0;
            o3 = o0;
            z2 = z1;
            w13 = w11;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, a0, p0, w1, z2, p4, p5, p6, w12, w13, y11, r1, o3, v, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final p $avatar;
                final r $border;
                final W1 $colors;
                final Y1 $elevation;
                final boolean $enabled;
                final o $interactionSource;
                final p $label;
                final p $leadingIcon;
                final w $modifier;
                final a $onClick;
                final boolean $selected;
                final w1 $shape;
                final p $trailingIcon;

                {
                    this.$selected = z;
                    this.$onClick = a0;
                    this.$label = p0;
                    this.$modifier = w0;
                    this.$enabled = z1;
                    this.$leadingIcon = p1;
                    this.$avatar = p2;
                    this.$trailingIcon = p3;
                    this.$shape = w10;
                    this.$colors = w11;
                    this.$elevation = y10;
                    this.$border = r0;
                    this.$interactionSource = o0;
                    this.$$changed = v;
                    this.$$changed1 = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    ChipKt.InputChip(this.$selected, this.$onClick, this.$label, this.$modifier, this.$enabled, this.$leadingIcon, this.$avatar, this.$trailingIcon, this.$shape, this.$colors, this.$elevation, this.$border, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final void SuggestionChip(a a0, p p0, w w0, boolean z, p p1, w1 w10, D d0, F f0, r r0, o o0, androidx.compose.runtime.o o1, int v, int v1) {
        r r1;
        D d1;
        w1 w11;
        p p3;
        boolean z1;
        w w1;
        o o3;
        F f1;
        F f2;
        D d2;
        w1 w12;
        r r2;
        r r3;
        p p2;
        int v2;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0x9AAA0FF1);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o2).changedInstance(a0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o2).changedInstance(p0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o2).changed(w0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o2).changed(z) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            p2 = p1;
        }
        else if((v & 0x6000) == 0) {
            p2 = p1;
            v2 |= (((s)o2).changedInstance(p2) ? 0x4000 : 0x2000);
        }
        else {
            p2 = p1;
        }
        if((0x30000 & v) == 0) {
            v2 |= ((v1 & 0x20) != 0 || !((s)o2).changed(w10) ? 0x10000 : 0x20000);
        }
        if((0x180000 & v) == 0) {
            v2 |= ((v1 & 0x40) != 0 || !((s)o2).changed(d0) ? 0x80000 : 0x100000);
        }
        if((v & 0xC00000) == 0) {
            v2 |= ((v1 & 0x80) != 0 || !((s)o2).changed(f0) ? 0x400000 : 0x800000);
        }
        if((0x6000000 & v) == 0) {
            v2 |= ((v1 & 0x100) != 0 || !((s)o2).changed(r0) ? 0x2000000 : 0x4000000);
        }
        if((v1 & 0x200) != 0) {
            v2 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) != 306783378 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w1 = (v1 & 4) == 0 ? w0 : w.Companion;
                z1 = (v1 & 8) == 0 ? z : true;
                if((v1 & 16) != 0) {
                    p2 = null;
                }
                if((v1 & 0x20) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = w2.INSTANCE.getShape(((s)o2), 6);
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x40) == 0) {
                    d2 = d0;
                }
                else {
                    d2 = w2.INSTANCE.suggestionChipColors(((s)o2), 6);
                    v2 &= 0xFFC7FFFF;
                }
                if((v1 & 0x80) == 0) {
                    f2 = f0;
                }
                else {
                    f2 = w2.INSTANCE.suggestionChipElevation-aqJV_2Y(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ((s)o2), 0x180000, 0x3F);
                    v2 &= 0xFE3FFFFF;
                }
                if((v1 & 0x100) == 0) {
                    r3 = r0;
                }
                else {
                    r3 = w2.INSTANCE.suggestionChipBorder-h1eT-Ww(z1, 0L, 0L, 0.0f, ((s)o2), v2 >> 9 & 14 | 0x6000, 14);
                    v2 &= 0xF1FFFFFF;
                }
                o3 = (v1 & 0x200) == 0 ? o0 : null;
                r2 = r3;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                if((v1 & 0x80) != 0) {
                    v2 &= 0xFE3FFFFF;
                }
                if((v1 & 0x100) != 0) {
                    v2 &= 0xF1FFFFFF;
                }
                r2 = r0;
                o3 = o0;
                w1 = w0;
                z1 = z;
                w12 = w10;
                d2 = d0;
                f2 = f0;
            }
            ((s)o2).endDefaults();
            ChipKt.a(w1, a0, z1, p0, a3.getValue(c0.INSTANCE.getLabelTextFont(), ((s)o2), 6), d2.labelColor-vNxB06k$material3_release(z1), p2, null, w12, d2, f2, r2, w2.INSTANCE.getHeight-D9Ej5fM(), ChipKt.d, o3, ((s)o2), v2 >> 6 & 14 | 0xC00000 | v2 << 3 & 0x70 | v2 >> 3 & 0x380 | v2 << 6 & 0x1C00 | v2 << 6 & 0x380000 | 0xE000000 & v2 << 9 | v2 << 9 & 0x70000000, v2 >> 21 & 0x70 | (v2 >> 21 & 14 | 0xD80) | v2 >> 15 & 0xE000);
            p3 = p2;
            r1 = r2;
            w11 = w12;
            d1 = d2;
            f1 = f2;
        }
        else {
            ((s)o2).skipToGroupEnd();
            f1 = f0;
            o3 = o0;
            w1 = w0;
            z1 = z;
            p3 = p2;
            w11 = w10;
            d1 = d0;
            r1 = r0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, p0, w1, z1, p3, w11, d1, f1, r1, o3, v, v1) {
                final int $$changed;
                final int $$default;
                final r $border;
                final D $colors;
                final F $elevation;
                final boolean $enabled;
                final p $icon;
                final o $interactionSource;
                final p $label;
                final w $modifier;
                final a $onClick;
                final w1 $shape;

                {
                    this.$onClick = a0;
                    this.$label = p0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$icon = p1;
                    this.$shape = w10;
                    this.$colors = d0;
                    this.$elevation = f0;
                    this.$border = r0;
                    this.$interactionSource = o0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    ChipKt.SuggestionChip(this.$onClick, this.$label, this.$modifier, this.$enabled, this.$icon, this.$shape, this.$colors, this.$elevation, this.$border, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @f
    public static final void SuggestionChip(a a0, p p0, w w0, boolean z, p p1, w1 w10, D d0, F f0, C c0, o o0, androidx.compose.runtime.o o1, int v, int v1) {
        C c1;
        D d1;
        w1 w11;
        p p3;
        boolean z1;
        w w1;
        o o3;
        F f1;
        p p2;
        int v2;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(170629701);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o2).changedInstance(a0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o2).changedInstance(p0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o2).changed(w0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o2).changed(z) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            p2 = p1;
        }
        else if((v & 0x6000) == 0) {
            p2 = p1;
            v2 |= (((s)o2).changedInstance(p2) ? 0x4000 : 0x2000);
        }
        else {
            p2 = p1;
        }
        if((0x30000 & v) == 0) {
            v2 |= ((v1 & 0x20) != 0 || !((s)o2).changed(w10) ? 0x10000 : 0x20000);
        }
        if((0x180000 & v) == 0) {
            v2 |= ((v1 & 0x40) != 0 || !((s)o2).changed(d0) ? 0x80000 : 0x100000);
        }
        if((v & 0xC00000) == 0) {
            v2 |= ((v1 & 0x80) != 0 || !((s)o2).changed(f0) ? 0x400000 : 0x800000);
        }
        if((0x6000000 & v) == 0) {
            v2 |= ((v1 & 0x100) != 0 || !((s)o2).changed(c0) ? 0x2000000 : 0x4000000);
        }
        if((v1 & 0x200) != 0) {
            v2 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) != 306783378 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w1 = (v1 & 4) == 0 ? w0 : w.Companion;
                z1 = (v1 & 8) == 0 ? z : true;
                if((v1 & 16) != 0) {
                    p2 = null;
                }
                if((v1 & 0x20) == 0) {
                    w11 = w10;
                }
                else {
                    w11 = w2.INSTANCE.getShape(((s)o2), 6);
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x40) == 0) {
                    d1 = d0;
                }
                else {
                    d1 = w2.INSTANCE.suggestionChipColors(((s)o2), 6);
                    v2 &= 0xFFC7FFFF;
                }
                if((v1 & 0x80) == 0) {
                    f1 = f0;
                }
                else {
                    f1 = w2.INSTANCE.suggestionChipElevation-aqJV_2Y(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ((s)o2), 0x180000, 0x3F);
                    v2 &= 0xFE3FFFFF;
                }
                if((v1 & 0x100) == 0) {
                    c1 = c0;
                }
                else {
                    c1 = w2.INSTANCE.suggestionChipBorder-d_3_b6Q(0L, 0L, 0.0f, ((s)o2), 0xC00, 7);
                    v2 &= 0xF1FFFFFF;
                }
                if((v1 & 0x200) == 0) {
                    o3 = o0;
                }
                else {
                    Object object0 = ((s)o2).rememberedValue();
                    if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                        object0 = n.MutableInteractionSource();
                        ((s)o2).updateRememberedValue(object0);
                    }
                    o3 = (o)object0;
                }
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                if((v1 & 0x80) != 0) {
                    v2 &= 0xFE3FFFFF;
                }
                if((v1 & 0x100) != 0) {
                    v2 &= 0xF1FFFFFF;
                }
                f1 = f0;
                o3 = o0;
                w1 = w0;
                z1 = z;
                w11 = w10;
                d1 = d0;
                c1 = c0;
            }
            ((s)o2).endDefaults();
            k0 k00 = a3.getValue(c0.INSTANCE.getLabelTextFont(), ((s)o2), 6);
            long v3 = d1.labelColor-vNxB06k$material3_release(z1);
            ((s)o2).startReplaceGroup(1248043208);
            a2 a20 = c1 == null ? null : c1.borderStroke$material3_release(z1, ((s)o2), v2 >> 9 & 14 | v2 >> 21 & 0x70);
            ((s)o2).endReplaceGroup();
            ChipKt.a(w1, a0, z1, p0, k00, v3, p2, null, w11, d1, f1, (a20 == null ? null : ((r)a20.getValue())), w2.INSTANCE.getHeight-D9Ej5fM(), ChipKt.d, o3, ((s)o2), v2 >> 6 & 14 | 0xC00000 | v2 << 3 & 0x70 | v2 >> 3 & 0x380 | v2 << 6 & 0x1C00 | v2 << 6 & 0x380000 | 0xE000000 & v2 << 9 | v2 << 9 & 0x70000000, v2 >> 21 & 14 | 0xD80 | v2 >> 15 & 0xE000);
            p3 = p2;
        }
        else {
            ((s)o2).skipToGroupEnd();
            f1 = f0;
            o3 = o0;
            w1 = w0;
            z1 = z;
            p3 = p2;
            w11 = w10;
            d1 = d0;
            c1 = c0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, p0, w1, z1, p3, w11, d1, f1, c1, o3, v, v1) {
                final int $$changed;
                final int $$default;
                final C $border;
                final D $colors;
                final F $elevation;
                final boolean $enabled;
                final p $icon;
                final o $interactionSource;
                final p $label;
                final w $modifier;
                final a $onClick;
                final w1 $shape;

                {
                    this.$onClick = a0;
                    this.$label = p0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$icon = p1;
                    this.$shape = w10;
                    this.$colors = d0;
                    this.$elevation = f0;
                    this.$border = c0;
                    this.$interactionSource = o0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    ChipKt.SuggestionChip(this.$onClick, this.$label, this.$modifier, this.$enabled, this.$icon, this.$shape, this.$colors, this.$elevation, this.$border, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void a(w w0, a a0, boolean z, p p0, k0 k00, long v, p p1, p p2, w1 w10, D d0, F f0, r r0, float f1, O0 o00, o o0, androidx.compose.runtime.o o1, int v1, int v2) {
        o o3;
        int v9;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(1400504719);
        int v3 = 2;
        int v4 = (v1 & 6) == 0 ? (((s)o2).changed(w0) ? 4 : 2) | v1 : v1;
        int v5 = 16;
        if((v1 & 0x30) == 0) {
            v4 |= (((s)o2).changedInstance(a0) ? 0x20 : 16);
        }
        int v6 = 0x100;
        if((v1 & 0x180) == 0) {
            v4 |= (((s)o2).changed(z) ? 0x100 : 0x80);
        }
        int v7 = 0x400;
        if((v1 & 0xC00) == 0) {
            v4 |= (((s)o2).changedInstance(p0) ? 0x800 : 0x400);
        }
        int v8 = 0x2000;
        if((v1 & 0x6000) == 0) {
            v4 |= (((s)o2).changed(k00) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v4 |= (((s)o2).changed(v) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v4 |= (((s)o2).changedInstance(p1) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v1) == 0) {
            v4 |= (((s)o2).changedInstance(p2) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v1) == 0) {
            v4 |= (((s)o2).changed(w10) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v1) == 0) {
            v4 |= (((s)o2).changed(d0) ? 0x20000000 : 0x10000000);
        }
        if((v2 & 6) == 0) {
            if(((s)o2).changed(f0)) {
                v3 = 4;
            }
            v9 = v2 | v3;
        }
        else {
            v9 = v2;
        }
        if((v2 & 0x30) == 0) {
            if(((s)o2).changed(r0)) {
                v5 = 0x20;
            }
            v9 |= v5;
        }
        if((v2 & 0x180) == 0) {
            if(!((s)o2).changed(f1)) {
                v6 = 0x80;
            }
            v9 |= v6;
        }
        if((v2 & 0xC00) == 0) {
            if(((s)o2).changed(o00)) {
                v7 = 0x800;
            }
            v9 |= v7;
        }
        if((v2 & 0x6000) == 0) {
            if(((s)o2).changed(o0)) {
                v8 = 0x4000;
            }
            v9 |= v8;
        }
        if((306783379 & v4) != 306783378 || (v9 & 9363) != 9362 || !((s)o2).getSkipping()) {
            ((s)o2).startReplaceGroup(0x765A148B);
            if(o0 == null) {
                Object object0 = ((s)o2).rememberedValue();
                if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object0 = n.MutableInteractionSource();
                    ((s)o2).updateRememberedValue(object0);
                }
                o3 = (o)object0;
            }
            else {
                o3 = o0;
            }
            ((s)o2).endReplaceGroup();
            a2 a20 = null;
            w w1 = q.semantics$default(w0, false, ChipKt.Chip.1.INSTANCE, 1, null);
            long v10 = d0.containerColor-vNxB06k$material3_release(z);
            ((s)o2).startReplaceGroup(1985624506);
            if(f0 != null) {
                a20 = f0.shadowElevation$material3_release(z, o3, ((s)o2), v4 >> 6 & 14 | v9 << 6 & 0x380);
            }
            ((s)o2).endReplaceGroup();
            SurfaceKt.Surface-o_FOJdg(a0, w1, z, w10, v10, 0L, 0.0f, (a20 == null ? 0.0f : ((j)a20.getValue()).unbox-impl()), r0, o3, b.rememberComposableLambda(0x89A09D64, true, new ChipKt.Chip.2(p0, k00, v, p1, p2, d0, z, f1, o00), ((s)o2), 54), ((s)o2), v4 >> 3 & 14 | v4 & 0x380 | v4 >> 15 & 0x1C00 | v9 << 21 & 0xE000000, 6, 0x60);
        }
        else {
            ((s)o2).skipToGroupEnd();
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new ChipKt.Chip.3(w0, a0, z, p0, k00, v, p1, p2, w10, d0, f0, r0, f1, o00, o0, v1, v2));
        }
    }

    public static final void access$Chip-nkUnTEs(w w0, a a0, boolean z, p p0, k0 k00, long v, p p1, p p2, w1 w10, D d0, F f0, r r0, float f1, O0 o00, o o0, androidx.compose.runtime.o o1, int v1, int v2) {
        ChipKt.a(w0, a0, z, p0, k00, v, p1, p2, w10, d0, f0, r0, f1, o00, o0, o1, v1, v2);
    }

    public static final void access$ChipContent-fe0OD_I(p p0, k0 k00, long v, p p1, p p2, p p3, long v1, long v2, float f, O0 o00, androidx.compose.runtime.o o0, int v3) {
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(0xD15639EC);
        int v4 = (v3 & 6) == 0 ? (((s)o1).changedInstance(p0) ? 4 : 2) | v3 : v3;
        if((v3 & 0x30) == 0) {
            v4 |= (((s)o1).changed(k00) ? 0x20 : 16);
        }
        if((v3 & 0x180) == 0) {
            v4 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        if((v3 & 0xC00) == 0) {
            v4 |= (((s)o1).changedInstance(p1) ? 0x800 : 0x400);
        }
        if((v3 & 0x6000) == 0) {
            v4 |= (((s)o1).changedInstance(p2) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v3) == 0) {
            v4 |= (((s)o1).changedInstance(p3) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v3) == 0) {
            v4 |= (((s)o1).changed(v1) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v3) == 0) {
            v4 |= (((s)o1).changed(v2) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v3) == 0) {
            v4 |= (((s)o1).changed(f) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v3) == 0) {
            v4 |= (((s)o1).changed(o00) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v4) != 306783378 || !((s)o1).getSkipping()) {
            CompositionLocalKt.CompositionLocalProvider(new a1[]{Z.getLocalContentColor().provides(b0.box-impl(v)), TextKt.getLocalTextStyle().provides(k00)}, b.rememberComposableLambda(0x683C8EAC, true, new ChipKt.ChipContent.1(f, o00, p2, p1, p3, v1, p0, v2), o1, 54), o1, a1.$stable | 0x30);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new ChipKt.ChipContent.2(p0, k00, v, p1, p2, p3, v1, v2, f, o00, v3));
        }
    }

    public static final void access$SelectableChip-u0RnIRE(boolean z, w w0, a a0, boolean z1, p p0, k0 k00, p p1, p p2, p p3, w1 w10, W1 w11, Y1 y10, r r0, float f, O0 o00, o o0, androidx.compose.runtime.o o1, int v, int v1) {
        ChipKt.b(z, w0, a0, z1, p0, k00, p1, p2, p3, w10, w11, y10, r0, f, o00, o0, o1, v, v1);
    }

    public static final float access$getHorizontalElementsPadding$p() {
        return ChipKt.a;
    }

    public static final void b(boolean z, w w0, a a0, boolean z1, p p0, k0 k00, p p1, p p2, p p3, w1 w10, W1 w11, Y1 y10, r r0, float f, O0 o00, o o0, androidx.compose.runtime.o o1, int v, int v1) {
        o o3;
        int v9;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(402951308);
        int v2 = 4;
        int v3 = (v & 6) == 0 ? (((s)o2).changed(z) ? 4 : 2) | v : v;
        int v4 = 16;
        if((v & 0x30) == 0) {
            v3 |= (((s)o2).changed(w0) ? 0x20 : 16);
        }
        int v5 = 0x100;
        if((v & 0x180) == 0) {
            v3 |= (((s)o2).changedInstance(a0) ? 0x100 : 0x80);
        }
        int v6 = 0x400;
        if((v & 0xC00) == 0) {
            v3 |= (((s)o2).changed(z1) ? 0x800 : 0x400);
        }
        int v7 = 0x2000;
        if((v & 0x6000) == 0) {
            v3 |= (((s)o2).changedInstance(p0) ? 0x4000 : 0x2000);
        }
        int v8 = 0x10000;
        if((v & 0x30000) == 0) {
            v3 |= (((s)o2).changed(k00) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v3 |= (((s)o2).changedInstance(p1) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v3 |= (((s)o2).changedInstance(p2) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v) == 0) {
            v3 |= (((s)o2).changedInstance(p3) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v) == 0) {
            v3 |= (((s)o2).changed(w10) ? 0x20000000 : 0x10000000);
        }
        if((v1 & 6) == 0) {
            if(!((s)o2).changed(w11)) {
                v2 = 2;
            }
            v9 = v1 | v2;
        }
        else {
            v9 = v1;
        }
        if((v1 & 0x30) == 0) {
            if(((s)o2).changed(y10)) {
                v4 = 0x20;
            }
            v9 |= v4;
        }
        if((v1 & 0x180) == 0) {
            if(!((s)o2).changed(r0)) {
                v5 = 0x80;
            }
            v9 |= v5;
        }
        if((v1 & 0xC00) == 0) {
            if(((s)o2).changed(f)) {
                v6 = 0x800;
            }
            v9 |= v6;
        }
        if((v1 & 0x6000) == 0) {
            if(((s)o2).changed(o00)) {
                v7 = 0x4000;
            }
            v9 |= v7;
        }
        if((0x30000 & v1) == 0) {
            if(((s)o2).changed(o0)) {
                v8 = 0x20000;
            }
            v9 |= v8;
        }
        if((306783379 & v3) != 306783378 || (74899 & v9) != 74898 || !((s)o2).getSkipping()) {
            ((s)o2).startReplaceGroup(2072749057);
            if(o0 == null) {
                Object object0 = ((s)o2).rememberedValue();
                if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object0 = n.MutableInteractionSource();
                    ((s)o2).updateRememberedValue(object0);
                }
                o3 = (o)object0;
            }
            else {
                o3 = o0;
            }
            ((s)o2).endReplaceGroup();
            a2 a20 = null;
            w w1 = q.semantics$default(w0, false, ChipKt.SelectableChip.1.INSTANCE, 1, null);
            long v10 = w11.containerColor-WaAFU9c$material3_release(z1, z);
            ((s)o2).startReplaceGroup(0x7B8BD810);
            if(y10 != null) {
                a20 = y10.shadowElevation$material3_release(z1, o3, ((s)o2), v3 >> 9 & 14 | v9 << 3 & 0x380);
            }
            ((s)o2).endReplaceGroup();
            SurfaceKt.Surface-d85dljk(z, a0, w1, z1, w10, v10, 0L, 0.0f, (a20 == null ? 0.0f : ((j)a20.getValue()).unbox-impl()), r0, o3, b.rememberComposableLambda(0xDD924C22, true, new ChipKt.SelectableChip.2(w11, z1, z, p0, k00, p1, p2, p3, f, o00), ((s)o2), 54), ((s)o2), v3 & 14 | v3 >> 3 & 0x70 | v3 & 0x1C00 | v3 >> 15 & 0xE000 | v9 << 21 & 0x70000000, 0x30, 0xC0);
        }
        else {
            ((s)o2).skipToGroupEnd();
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new ChipKt.SelectableChip.3(z, w0, a0, z1, p0, k00, p1, p2, p3, w10, w11, y10, r0, f, o00, o0, v, v1));
        }
    }

    public static final D getDefaultSuggestionChipColors(G g0) {
        D d0 = g0.getDefaultSuggestionChipColorsCached$material3_release();
        if(d0 == null) {
            d0 = new D(b0.Companion.getTransparent-0d7_KjU(), I.fromToken(g0, c0.INSTANCE.getLabelTextColor()), I.fromToken(g0, c0.INSTANCE.getLeadingIconColor()), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getTransparent-0d7_KjU(), b0.copy-wmQWz5c$default(I.fromToken(g0, c0.INSTANCE.getDisabledLabelTextColor()), c0.INSTANCE.getDisabledLabelTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null), b0.copy-wmQWz5c$default(I.fromToken(g0, c0.INSTANCE.getDisabledLeadingIconColor()), c0.INSTANCE.getDisabledLeadingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null), b0.Companion.getUnspecified-0d7_KjU(), null);
            g0.setDefaultSuggestionChipColorsCached$material3_release(d0);
        }
        return d0;
    }
}

