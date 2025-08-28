package androidx.compose.material3;

import U7.a;
import U7.p;
import U7.q;
import android.view.View;
import androidx.compose.animation.core.b0;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.p1;
import androidx.compose.foundation.r;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.M1;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.J1;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.w;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import g0.e;
import g0.x;
import kotlin.L;
import kotlin.f;
import kotlin.jvm.internal.s;

public abstract class ExposedDropdownMenuBoxScope {
    public static final int $stable;

    public ExposedDropdownMenuBoxScope(s s0) {
        super();
    }

    @f
    public final void ExposedDropdownMenu(boolean z, a a0, w w0, ScrollState scrollState0, q q0, o o0, int v, int v1) {
        w w2;
        ScrollState scrollState2;
        int v3;
        ScrollState scrollState1;
        w w1;
        int v2;
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(0x6716D61B);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((androidx.compose.runtime.s)o1).changed(z) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((androidx.compose.runtime.s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
            w1 = w0;
        }
        else if((v & 0x180) == 0) {
            w1 = w0;
            v2 |= (((androidx.compose.runtime.s)o1).changed(w1) ? 0x100 : 0x80);
        }
        else {
            w1 = w0;
        }
        if((v & 0xC00) == 0) {
            if((v1 & 8) == 0) {
                scrollState1 = scrollState0;
                v3 = ((androidx.compose.runtime.s)o1).changed(scrollState1) ? 0x800 : 0x400;
            }
            else {
                scrollState1 = scrollState0;
                v3 = 0x400;
            }
            v2 |= v3;
        }
        else {
            scrollState1 = scrollState0;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((androidx.compose.runtime.s)o1).changedInstance(q0) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v2 |= (((androidx.compose.runtime.s)o1).changed(this) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            ((androidx.compose.runtime.s)o1).startDefaults();
            if((v & 1) == 0 || ((androidx.compose.runtime.s)o1).getDefaultsInvalid()) {
                if((v1 & 4) != 0) {
                    w1 = w.Companion;
                }
                if((v1 & 8) == 0) {
                    scrollState2 = scrollState1;
                }
                else {
                    scrollState2 = ScrollKt.rememberScrollState(0, ((androidx.compose.runtime.s)o1), 0, 1);
                    v2 &= 0xFFFFE3FF;
                }
            }
            else {
                ((androidx.compose.runtime.s)o1).skipToGroupEnd();
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                }
                scrollState2 = scrollState1;
            }
            ((androidx.compose.runtime.s)o1).endDefaults();
            this.ExposedDropdownMenu-vNxi1II(z, a0, w1, scrollState2, true, Z0.INSTANCE.getShape(((androidx.compose.runtime.s)o1), 6), Z0.INSTANCE.getContainerColor(((androidx.compose.runtime.s)o1), 6), Z0.INSTANCE.getTonalElevation-D9Ej5fM(), Z0.INSTANCE.getShadowElevation-D9Ej5fM(), null, q0, ((androidx.compose.runtime.s)o1), v2 & 14 | 0x36C06000 | v2 & 0x70 | v2 & 0x380 | v2 & 0x1C00, v2 >> 12 & 0x7E, 0);
            scrollState1 = scrollState2;
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
        }
        w2 = w1;
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, a0, w2, scrollState1, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final q $content;
                final boolean $expanded;
                final w $modifier;
                final a $onDismissRequest;
                final ScrollState $scrollState;
                final ExposedDropdownMenuBoxScope $tmp0_rcvr;

                {
                    this.$tmp0_rcvr = exposedDropdownMenuBoxScope0;
                    this.$expanded = z;
                    this.$onDismissRequest = a0;
                    this.$modifier = w0;
                    this.$scrollState = scrollState0;
                    this.$content = q0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    this.$tmp0_rcvr.ExposedDropdownMenu(this.$expanded, this.$onDismissRequest, this.$modifier, this.$scrollState, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @f
    public final void ExposedDropdownMenu-kbRbctU(boolean z, a a0, w w0, ScrollState scrollState0, boolean z1, boolean z2, w1 w10, long v, float f, float f1, r r0, q q0, o o0, int v1, int v2, int v3) {
        long v10;
        w1 w12;
        boolean z5;
        r r1;
        float f3;
        float f2;
        boolean z4;
        ScrollState scrollState1;
        w w1;
        float f5;
        float f4;
        long v11;
        boolean z6;
        ScrollState scrollState2;
        w w2;
        long v12;
        w1 w13;
        int v8;
        int v7;
        int v6;
        int v5;
        w1 w11;
        boolean z3;
        int v4;
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(366140493);
        if((v3 & 1) == 0) {
            v4 = (v1 & 6) == 0 ? (((androidx.compose.runtime.s)o1).changed(z) ? 4 : 2) | v1 : v1;
        }
        else {
            v4 = v1 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v4 |= (((androidx.compose.runtime.s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v4 |= (((androidx.compose.runtime.s)o1).changed(w0) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v4 |= ((v3 & 8) != 0 || !((androidx.compose.runtime.s)o1).changed(scrollState0) ? 0x400 : 0x800);
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
            z3 = z2;
        }
        else if((v1 & 0x30000) == 0) {
            z3 = z2;
            v4 |= (((androidx.compose.runtime.s)o1).changed(z3) ? 0x20000 : 0x10000);
        }
        else {
            z3 = z2;
        }
        if((0x180000 & v1) == 0) {
            if((v3 & 0x40) == 0) {
                w11 = w10;
                v5 = ((androidx.compose.runtime.s)o1).changed(w11) ? 0x100000 : 0x80000;
            }
            else {
                w11 = w10;
                v5 = 0x80000;
            }
            v4 |= v5;
        }
        else {
            w11 = w10;
        }
        if((0xC00000 & v1) == 0) {
            if((v3 & 0x80) == 0) {
                v6 = v3 & 0x20;
                v7 = ((androidx.compose.runtime.s)o1).changed(v) ? 0x800000 : 0x400000;
            }
            else {
                v6 = v3 & 0x20;
                v7 = 0x400000;
            }
            v4 |= v7;
        }
        else {
            v6 = v3 & 0x20;
        }
        if((v3 & 0x100) != 0) {
            v4 |= 0x6000000;
        }
        else if((v1 & 0x6000000) == 0) {
            v4 |= (((androidx.compose.runtime.s)o1).changed(f) ? 0x4000000 : 0x2000000);
        }
        if((v3 & 0x200) != 0) {
            v4 |= 0x30000000;
        }
        else if((v1 & 0x30000000) == 0) {
            v4 |= (((androidx.compose.runtime.s)o1).changed(f1) ? 0x20000000 : 0x10000000);
        }
        if((v3 & 0x400) == 0) {
            v8 = (v2 & 6) == 0 ? v2 | (((androidx.compose.runtime.s)o1).changed(r0) ? 4 : 2) : v2;
        }
        else {
            v8 = v2 | 6;
        }
        if((v3 & 0x800) != 0) {
            v8 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v8 |= (((androidx.compose.runtime.s)o1).changedInstance(q0) ? 0x20 : 16);
        }
        int v9 = v8;
        if((v3 & 0x1000) != 0) {
            v9 |= 0x180;
        }
        else if((v2 & 0x180) == 0) {
            v9 |= (((androidx.compose.runtime.s)o1).changed(this) ? 0x100 : 0x80);
        }
        if((0x12490493 & v4) != 0x12490492 || (v9 & 0x93) != 0x92 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            ((androidx.compose.runtime.s)o1).startDefaults();
            if((v1 & 1) == 0 || ((androidx.compose.runtime.s)o1).getDefaultsInvalid()) {
                w w3 = (v3 & 4) == 0 ? w0 : w.Companion;
                boolean z7 = true;
                if((v3 & 8) == 0) {
                    scrollState2 = scrollState0;
                }
                else {
                    scrollState2 = ScrollKt.rememberScrollState(0, ((androidx.compose.runtime.s)o1), 0, 1);
                    v4 &= 0xFFFFE3FF;
                }
                if(v6 == 0) {
                    z7 = z3;
                }
                if((v3 & 0x40) == 0) {
                    w13 = w11;
                }
                else {
                    w13 = Z0.INSTANCE.getShape(((androidx.compose.runtime.s)o1), 6);
                    v4 &= 0xFFC7FFFF;
                }
                if((v3 & 0x80) == 0) {
                    v12 = v;
                }
                else {
                    v12 = Z0.INSTANCE.getContainerColor(((androidx.compose.runtime.s)o1), 6);
                    v4 &= 0xFE3FFFFF;
                }
                float f6 = (v3 & 0x100) == 0 ? f : Z0.INSTANCE.getTonalElevation-D9Ej5fM();
                float f7 = (v3 & 0x200) == 0 ? f1 : Z0.INSTANCE.getShadowElevation-D9Ej5fM();
                if((v3 & 0x400) == 0) {
                    r1 = r0;
                    f5 = f7;
                }
                else {
                    f5 = f7;
                    r1 = null;
                }
                f4 = f6;
                w11 = w13;
                v11 = v12;
                w2 = w3;
                z3 = z7;
                z6 = (v3 & 16) == 0 ? z1 : true;
            }
            else {
                ((androidx.compose.runtime.s)o1).skipToGroupEnd();
                if((v3 & 8) != 0) {
                    v4 &= 0xFFFFE3FF;
                }
                if((v3 & 0x40) != 0) {
                    v4 &= 0xFFC7FFFF;
                }
                if((v3 & 0x80) != 0) {
                    v4 &= 0xFE3FFFFF;
                }
                w2 = w0;
                scrollState2 = scrollState0;
                z6 = z1;
                v11 = v;
                f4 = f;
                f5 = f1;
                r1 = r0;
            }
            ((androidx.compose.runtime.s)o1).endDefaults();
            this.ExposedDropdownMenu-vNxi1II(z, a0, w2, scrollState2, z3, w11, v11, f4, f5, r1, q0, ((androidx.compose.runtime.s)o1), v4 >> 3 & 0xE000000 | (v4 & 0x1FFE | 0xE000 & v4 >> 3 | 0x70000 & v4 >> 3 | 0x380000 & v4 >> 3 | 0x1C00000 & v4 >> 3) | v9 << 27 & 0x70000000, v9 >> 3 & 0x7E, 0);
            w1 = w2;
            scrollState1 = scrollState2;
            f3 = f5;
            f2 = f4;
            z4 = z6;
            z5 = z3;
            w12 = w11;
            v10 = v11;
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
            w1 = w0;
            scrollState1 = scrollState0;
            z4 = z1;
            f2 = f;
            f3 = f1;
            r1 = r0;
            z5 = z3;
            w12 = w11;
            v10 = v;
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, a0, w1, scrollState1, z4, z5, w12, v10, f2, f3, r1, q0, v1, v2, v3) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final r $border;
                final long $containerColor;
                final q $content;
                final boolean $expanded;
                final boolean $focusable;
                final boolean $matchTextFieldWidth;
                final w $modifier;
                final a $onDismissRequest;
                final ScrollState $scrollState;
                final float $shadowElevation;
                final w1 $shape;
                final ExposedDropdownMenuBoxScope $tmp0_rcvr;
                final float $tonalElevation;

                {
                    this.$tmp0_rcvr = exposedDropdownMenuBoxScope0;
                    this.$expanded = z;
                    this.$onDismissRequest = a0;
                    this.$modifier = w0;
                    this.$scrollState = scrollState0;
                    this.$focusable = z1;
                    this.$matchTextFieldWidth = z2;
                    this.$shape = w10;
                    this.$containerColor = v;
                    this.$tonalElevation = f;
                    this.$shadowElevation = f1;
                    this.$border = r0;
                    this.$content = q0;
                    this.$$changed = v1;
                    this.$$changed1 = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    this.$tmp0_rcvr.ExposedDropdownMenu-kbRbctU(this.$expanded, this.$onDismissRequest, this.$modifier, this.$scrollState, this.$focusable, this.$matchTextFieldWidth, this.$shape, this.$containerColor, this.$tonalElevation, this.$shadowElevation, this.$border, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public final void ExposedDropdownMenu-vNxi1II(boolean z, a a0, w w0, ScrollState scrollState0, boolean z1, w1 w10, long v, float f, float f1, r r0, q q0, o o0, int v1, int v2, int v3) {
        float f3;
        w w2;
        r r1;
        float f2;
        long v6;
        w1 w11;
        boolean z2;
        ScrollState scrollState1;
        float f8;
        float f5;
        int v8;
        r r2;
        float f4;
        long v7;
        w1 w12;
        boolean z3;
        ScrollState scrollState2;
        long v9;
        w1 w13;
        int v5;
        w w1;
        int v4;
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(0x2AF87329);
        if((v3 & 1) == 0) {
            v4 = (v1 & 6) == 0 ? (((androidx.compose.runtime.s)o1).changed(z) ? 4 : 2) | v1 : v1;
        }
        else {
            v4 = v1 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v4 |= (((androidx.compose.runtime.s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
            w1 = w0;
        }
        else if((v1 & 0x180) == 0) {
            w1 = w0;
            v4 |= (((androidx.compose.runtime.s)o1).changed(w1) ? 0x100 : 0x80);
        }
        else {
            w1 = w0;
        }
        if((v1 & 0xC00) == 0) {
            v4 |= ((v3 & 8) != 0 || !((androidx.compose.runtime.s)o1).changed(scrollState0) ? 0x400 : 0x800);
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            v4 |= (((androidx.compose.runtime.s)o1).changed(z1) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v4 |= ((v3 & 0x20) != 0 || !((androidx.compose.runtime.s)o1).changed(w10) ? 0x10000 : 0x20000);
        }
        if((0x180000 & v1) == 0) {
            v4 |= ((v3 & 0x40) != 0 || !((androidx.compose.runtime.s)o1).changed(v) ? 0x80000 : 0x100000);
        }
        if((v3 & 0x80) != 0) {
            v4 |= 0xC00000;
        }
        else if((v1 & 0xC00000) == 0) {
            v4 |= (((androidx.compose.runtime.s)o1).changed(f) ? 0x800000 : 0x400000);
        }
        if((v3 & 0x100) != 0) {
            v4 |= 0x6000000;
        }
        else if((v1 & 0x6000000) == 0) {
            v4 |= (((androidx.compose.runtime.s)o1).changed(f1) ? 0x4000000 : 0x2000000);
        }
        if((v3 & 0x200) != 0) {
            v4 |= 0x30000000;
        }
        else if((v1 & 0x30000000) == 0) {
            v4 |= (((androidx.compose.runtime.s)o1).changed(r0) ? 0x20000000 : 0x10000000);
        }
        if((v3 & 0x400) == 0) {
            v5 = (v2 & 6) == 0 ? v2 | (((androidx.compose.runtime.s)o1).changedInstance(q0) ? 4 : 2) : v2;
        }
        else {
            v5 = v2 | 6;
        }
        if((v3 & 0x800) != 0) {
            v5 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v5 |= (((androidx.compose.runtime.s)o1).changed(this) ? 0x20 : 16);
        }
        if((306783379 & v4) != 306783378 || (v5 & 19) != 18 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            androidx.compose.runtime.s s0 = (androidx.compose.runtime.s)o1;
            s0.startDefaults();
            if((v1 & 1) == 0 || s0.getDefaultsInvalid()) {
                w w3 = (v3 & 4) == 0 ? w1 : w.Companion;
                if((v3 & 8) == 0) {
                    scrollState2 = scrollState0;
                }
                else {
                    scrollState2 = ScrollKt.rememberScrollState(0, s0, 0, 1);
                    v4 &= 0xFFFFE3FF;
                }
                z3 = (v3 & 16) == 0 ? z1 : true;
                if((v3 & 0x20) == 0) {
                    w13 = w10;
                }
                else {
                    w13 = Z0.INSTANCE.getShape(s0, 6);
                    v4 &= 0xFFF8FFFF;
                }
                if((v3 & 0x40) == 0) {
                    v9 = v;
                }
                else {
                    v9 = Z0.INSTANCE.getContainerColor(s0, 6);
                    v4 &= 0xFFC7FFFF;
                }
                float f6 = (v3 & 0x80) == 0 ? f : Z0.INSTANCE.getTonalElevation-D9Ej5fM();
                float f7 = (v3 & 0x100) == 0 ? f1 : Z0.INSTANCE.getShadowElevation-D9Ej5fM();
                if((v3 & 0x200) == 0) {
                    r2 = r0;
                    v8 = v4;
                    f4 = f7;
                    f5 = f6;
                    w12 = w13;
                    v7 = v9;
                }
                else {
                    v8 = v4;
                    f4 = f7;
                    f5 = f6;
                    w12 = w13;
                    v7 = v9;
                    r2 = null;
                }
                w1 = w3;
            }
            else {
                s0.skipToGroupEnd();
                if((v3 & 8) != 0) {
                    v4 &= 0xFFFFE3FF;
                }
                if((v3 & 0x20) != 0) {
                    v4 &= 0xFFF8FFFF;
                }
                if((v3 & 0x40) != 0) {
                    v4 &= 0xFFC7FFFF;
                }
                scrollState2 = scrollState0;
                z3 = z1;
                w12 = w10;
                v7 = v;
                f4 = f1;
                r2 = r0;
                v8 = v4;
                f5 = f;
            }
            s0.endDefaults();
            Object object0 = s0.rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                M1 m10 = N1.neverEqualPolicy();
                object0 = N1.mutableStateOf(L.INSTANCE, m10);
                s0.updateRememberedValue(object0);
            }
            View view0 = (View)s0.consume(AndroidCompositionLocals_androidKt.getLocalView());
            e e0 = (e)s0.consume(CompositionLocalsKt.getLocalDensity());
            int v10 = androidx.compose.foundation.layout.w1.getStatusBars(p1.Companion, s0, 6).getTop(e0);
            s0.startReplaceGroup(0x1329B2A6);
            if(z) {
                Object object1 = s0.rememberedValue();
                if(object1 == n0.getEmpty()) {
                    object1 = new a() {
                        final D0 $keyboardSignalState;

                        {
                            this.$keyboardSignalState = d00;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            this.$keyboardSignalState.setValue(L.INSTANCE);
                        }
                    };
                    s0.updateRememberedValue(object1);
                }
                ExposedDropdownMenu_androidKt.access$SoftKeyboardListener(view0, e0, ((a)object1), s0, 0x180);
            }
            s0.endReplaceGroup();
            Object object2 = s0.rememberedValue();
            if(object2 == n0.getEmpty()) {
                object2 = new b0(Boolean.FALSE);
                s0.updateRememberedValue(object2);
            }
            ((b0)object2).setTargetState(Boolean.valueOf(z));
            if(((Boolean)((b0)object2).getCurrentState()).booleanValue() || ((Boolean)((b0)object2).getTargetState()).booleanValue()) {
                Object object3 = s0.rememberedValue();
                if(object3 == n0.getEmpty()) {
                    f8 = f4;
                    object3 = S1.mutableStateOf$default(J1.box-impl(J1.Companion.getCenter-SzJe1aQ()), null, 2, null);
                    s0.updateRememberedValue(object3);
                }
                else {
                    f8 = f4;
                }
                boolean z4 = s0.changed(e0);
                boolean z5 = s0.changed(v10);
                Object object4 = s0.rememberedValue();
                if((z4 | z5) != 0 || object4 == n0.getEmpty()) {
                    object4 = new ExposedDropdownMenuPositionProvider(e0, v10, ((D0)object0), 0, new p() {
                        final D0 $transformOriginState;

                        {
                            this.$transformOriginState = d00;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((x)object0), ((x)object1));
                            return L.INSTANCE;
                        }

                        public final void invoke(x x0, x x1) {
                            J1 j10 = J1.box-impl(MenuKt.calculateTransformOrigin(x0, x1));
                            this.$transformOriginState.setValue(j10);
                        }
                    }, 8, null);
                    s0.updateRememberedValue(object4);
                }
                String s1 = this.getAnchorType-Mg6Rgbw$material3_release();
                AndroidPopup_androidKt.Popup(((ExposedDropdownMenuPositionProvider)object4), a0, ExposedDropdownMenuDefaults.INSTANCE.popupProperties-pR6Bxps$material3_release(s1, s0, 0x30), b.rememberComposableLambda(0xBF7C3019, true, new p(w1, z3, ((b0)object2), ((D0)object3), scrollState2, w12, v7, f5, f8, r2, q0) {
                    final r $border;
                    final long $containerColor;
                    final q $content;
                    final b0 $expandedState;
                    final boolean $matchTextFieldWidth;
                    final w $modifier;
                    final ScrollState $scrollState;
                    final float $shadowElevation;
                    final w1 $shape;
                    final float $tonalElevation;
                    final D0 $transformOriginState;

                    {
                        ExposedDropdownMenuBoxScope.this = exposedDropdownMenuBoxScope0;
                        this.$modifier = w0;
                        this.$matchTextFieldWidth = z;
                        this.$expandedState = b00;
                        this.$transformOriginState = d00;
                        this.$scrollState = scrollState0;
                        this.$shape = w10;
                        this.$containerColor = v;
                        this.$tonalElevation = f;
                        this.$shadowElevation = f1;
                        this.$border = r0;
                        this.$content = q0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((o)object0), ((Number)object1).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(o o0, int v) {
                        if((v & 3) == 2 && ((androidx.compose.runtime.s)o0).getSkipping()) {
                            ((androidx.compose.runtime.s)o0).skipToGroupEnd();
                            return;
                        }
                        MenuKt.DropdownMenuContent-Qj0Zi0g(ExposedDropdownMenuBoxScope.this.exposedDropdownSize(this.$modifier, this.$matchTextFieldWidth), this.$expandedState, this.$transformOriginState, this.$scrollState, this.$shape, this.$containerColor, this.$tonalElevation, this.$shadowElevation, this.$border, this.$content, o0, b0.$stable << 3 | 0x180);
                    }
                }, s0, 54), s0, v8 & 0x70 | 0xC00, 0);
            }
            else {
                f8 = f4;
            }
            w11 = w12;
            w2 = w1;
            r1 = r2;
            f3 = f8;
            f2 = f5;
            scrollState1 = scrollState2;
            v6 = v7;
            z2 = z3;
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
            scrollState1 = scrollState0;
            z2 = z1;
            w11 = w10;
            v6 = v;
            f2 = f;
            r1 = r0;
            w2 = w1;
            f3 = f1;
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, a0, w2, scrollState1, z2, w11, v6, f2, f3, r1, q0, v1, v2, v3) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final r $border;
                final long $containerColor;
                final q $content;
                final boolean $expanded;
                final boolean $matchTextFieldWidth;
                final w $modifier;
                final a $onDismissRequest;
                final ScrollState $scrollState;
                final float $shadowElevation;
                final w1 $shape;
                final ExposedDropdownMenuBoxScope $tmp5_rcvr;
                final float $tonalElevation;

                {
                    this.$tmp5_rcvr = exposedDropdownMenuBoxScope0;
                    this.$expanded = z;
                    this.$onDismissRequest = a0;
                    this.$modifier = w0;
                    this.$scrollState = scrollState0;
                    this.$matchTextFieldWidth = z1;
                    this.$shape = w10;
                    this.$containerColor = v;
                    this.$tonalElevation = f;
                    this.$shadowElevation = f1;
                    this.$border = r0;
                    this.$content = q0;
                    this.$$changed = v1;
                    this.$$changed1 = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    this.$tmp5_rcvr.ExposedDropdownMenu-vNxi1II(this.$expanded, this.$onDismissRequest, this.$modifier, this.$scrollState, this.$matchTextFieldWidth, this.$shape, this.$containerColor, this.$tonalElevation, this.$shadowElevation, this.$border, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public abstract w exposedDropdownSize(w arg1, boolean arg2);

    public static w exposedDropdownSize$default(ExposedDropdownMenuBoxScope exposedDropdownMenuBoxScope0, w w0, boolean z, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exposedDropdownSize");
        }
        if((v & 1) != 0) {
            z = true;
        }
        return exposedDropdownMenuBoxScope0.exposedDropdownSize(w0, z);
    }

    public abstract String getAnchorType-Mg6Rgbw$material3_release();

    @f
    public final w menuAnchor(w w0) {
        return ExposedDropdownMenuBoxScope.menuAnchor-fsE2BvY$default(this, w0, Y0.Companion.getPrimaryNotEditable-Mg6Rgbw(), false, 2, null);
    }

    public abstract w menuAnchor-fsE2BvY(w arg1, String arg2, boolean arg3);

    public static w menuAnchor-fsE2BvY$default(ExposedDropdownMenuBoxScope exposedDropdownMenuBoxScope0, w w0, String s, boolean z, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: menuAnchor-fsE2BvY");
        }
        if((v & 2) != 0) {
            z = true;
        }
        return exposedDropdownMenuBoxScope0.menuAnchor-fsE2BvY(w0, s, z);
    }
}

