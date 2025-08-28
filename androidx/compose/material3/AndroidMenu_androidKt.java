package androidx.compose.material3;

import U7.a;
import U7.p;
import U7.q;
import androidx.compose.animation.core.b0;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.r;
import androidx.compose.material3.internal.DropdownMenuPositionProvider;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.J1;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.w;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.u;
import g0.e;
import g0.k;
import g0.x;
import kotlin.L;
import kotlin.f;

public abstract class AndroidMenu_androidKt {
    public static final u a;

    static {
        AndroidMenu_androidKt.a = new u(true, false, false, false, 14, null);
    }

    @f
    public static final void DropdownMenu-4kj-_NE(boolean z, a a0, w w0, long v, ScrollState scrollState0, u u0, q q0, o o0, int v1, int v2) {
        ScrollState scrollState2;
        ScrollState scrollState3;
        long v7;
        int v6;
        u u2;
        u u1;
        int v5;
        ScrollState scrollState1;
        long v4;
        w w1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0xBC2C92A2);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
            w1 = w0;
        }
        else if((v1 & 0x180) == 0) {
            w1 = w0;
            v3 |= (((s)o1).changed(w1) ? 0x100 : 0x80);
        }
        else {
            w1 = w0;
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
            v4 = v;
        }
        else if((v1 & 0xC00) == 0) {
            v4 = v;
            v3 |= (((s)o1).changed(v4) ? 0x800 : 0x400);
        }
        else {
            v4 = v;
        }
        if((v1 & 0x6000) == 0) {
            if((v2 & 16) == 0) {
                scrollState1 = scrollState0;
                v5 = ((s)o1).changed(scrollState1) ? 0x4000 : 0x2000;
            }
            else {
                scrollState1 = scrollState0;
                v5 = 0x2000;
            }
            v3 |= v5;
        }
        else {
            scrollState1 = scrollState0;
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
            u1 = u0;
        }
        else if((0x30000 & v1) == 0) {
            u1 = u0;
            v3 |= (((s)o1).changed(u1) ? 0x20000 : 0x10000);
        }
        else {
            u1 = u0;
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((v1 & 0x180000) == 0) {
            v3 |= (((s)o1).changedInstance(q0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v3) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v2 & 4) != 0) {
                    w1 = w.Companion;
                }
                if((v2 & 8) != 0) {
                    v4 = k.DpOffset-YgX7TsA(0.0f, 0.0f);
                }
                if((v2 & 16) != 0) {
                    v3 &= 0xFFFF1FFF;
                    scrollState1 = ScrollKt.rememberScrollState(0, ((s)o1), 0, 1);
                }
                if((v2 & 0x20) == 0) {
                label_78:
                    v6 = v3;
                    v7 = v4;
                    scrollState3 = scrollState1;
                    u2 = u1;
                }
                else {
                    u2 = new u(true, false, false, false, 14, null);
                    v6 = v3;
                    v7 = v4;
                    scrollState3 = scrollState1;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 16) != 0) {
                    v3 &= 0xFFFF1FFF;
                }
                goto label_78;
            }
            ((s)o1).endDefaults();
            AndroidMenu_androidKt.DropdownMenu-IlH_yew(z, a0, w1, v7, scrollState3, u2, Z0.INSTANCE.getShape(((s)o1), 6), Z0.INSTANCE.getContainerColor(((s)o1), 6), Z0.INSTANCE.getTonalElevation-D9Ej5fM(), Z0.INSTANCE.getShadowElevation-D9Ej5fM(), null, q0, ((s)o1), v6 & 14 | 0x36000000 | v6 & 0x70 | v6 & 0x380 | v6 & 0x1C00 | 0xE000 & v6 | 0x70000 & v6, v6 >> 15 & 0x70 | 6, 0);
            scrollState2 = scrollState3;
            u1 = u2;
            v4 = v7;
        }
        else {
            ((s)o1).skipToGroupEnd();
            scrollState2 = scrollState1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, a0, w1, v4, scrollState2, u1, q0, v1, v2) {
                final int $$changed;
                final int $$default;
                final q $content;
                final boolean $expanded;
                final w $modifier;
                final long $offset;
                final a $onDismissRequest;
                final u $properties;
                final ScrollState $scrollState;

                {
                    this.$expanded = z;
                    this.$onDismissRequest = a0;
                    this.$modifier = w0;
                    this.$offset = v;
                    this.$scrollState = scrollState0;
                    this.$properties = u0;
                    this.$content = q0;
                    this.$$changed = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    AndroidMenu_androidKt.DropdownMenu-4kj-_NE(this.$expanded, this.$onDismissRequest, this.$modifier, this.$offset, this.$scrollState, this.$properties, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @f
    public static final void DropdownMenu-ILWXrKs(boolean z, a a0, w w0, long v, u u0, q q0, o o0, int v1, int v2) {
        u u1;
        long v4;
        w w1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x152639AA);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
            w1 = w0;
        }
        else if((v1 & 0x180) == 0) {
            w1 = w0;
            v3 |= (((s)o1).changed(w1) ? 0x100 : 0x80);
        }
        else {
            w1 = w0;
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
            v4 = v;
        }
        else if((v1 & 0xC00) == 0) {
            v4 = v;
            v3 |= (((s)o1).changed(v4) ? 0x800 : 0x400);
        }
        else {
            v4 = v;
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changed(u0) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v1 & 0x30000) == 0) {
            v3 |= (((s)o1).changedInstance(q0) ? 0x20000 : 0x10000);
        }
        if((74899 & v3) != 74898 || !((s)o1).getSkipping()) {
            if((v2 & 4) != 0) {
                w1 = w.Companion;
            }
            if((v2 & 8) != 0) {
                v4 = k.DpOffset-YgX7TsA(0.0f, 0.0f);
            }
            u1 = (v2 & 16) == 0 ? u0 : new u(true, false, false, false, 14, null);
            AndroidMenu_androidKt.DropdownMenu-IlH_yew(z, a0, w1, v4, ScrollKt.rememberScrollState(0, o1, 0, 1), u1, null, 0L, 0.0f, 0.0f, null, q0, o1, v3 & 0x1FFE | v3 << 3 & 0x70000, v3 >> 12 & 0x70, 0x7C0);
        }
        else {
            ((s)o1).skipToGroupEnd();
            u1 = u0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, a0, w1, v4, u1, q0, v1, v2) {
                final int $$changed;
                final int $$default;
                final q $content;
                final boolean $expanded;
                final w $modifier;
                final long $offset;
                final a $onDismissRequest;
                final u $properties;

                {
                    this.$expanded = z;
                    this.$onDismissRequest = a0;
                    this.$modifier = w0;
                    this.$offset = v;
                    this.$properties = u0;
                    this.$content = q0;
                    this.$$changed = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    AndroidMenu_androidKt.DropdownMenu-ILWXrKs(this.$expanded, this.$onDismissRequest, this.$modifier, this.$offset, this.$properties, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void DropdownMenu-IlH_yew(boolean z, a a0, w w0, long v, ScrollState scrollState0, u u0, w1 w10, long v1, float f, float f1, r r0, q q0, o o0, int v2, int v3, int v4) {
        r r1;
        float f3;
        float f2;
        long v8;
        w1 w11;
        u u1;
        ScrollState scrollState1;
        long v7;
        w w1;
        u u3;
        float f5;
        int v11;
        r r2;
        float f4;
        long v10;
        u u2;
        ScrollState scrollState2;
        long v9;
        w w2;
        long v13;
        w w4;
        int v6;
        int v5;
        o o1 = ((s)o0).startRestartGroup(1431928300);
        if((v4 & 1) == 0) {
            v5 = (v2 & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v2 : v2;
        }
        else {
            v5 = v2 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v5 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v4 & 4) != 0) {
            v5 |= 0x180;
        }
        else if((v2 & 0x180) == 0) {
            v5 |= (((s)o1).changed(w0) ? 0x100 : 0x80);
        }
        if((v4 & 8) != 0) {
            v5 |= 0xC00;
        }
        else if((v2 & 0xC00) == 0) {
            v5 |= (((s)o1).changed(v) ? 0x800 : 0x400);
        }
        if((v2 & 0x6000) == 0) {
            v5 |= ((v4 & 16) != 0 || !((s)o1).changed(scrollState0) ? 0x2000 : 0x4000);
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((v2 & 0x30000) == 0) {
            v5 |= (((s)o1).changed(u0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v2) == 0) {
            v5 |= ((v4 & 0x40) != 0 || !((s)o1).changed(w10) ? 0x80000 : 0x100000);
        }
        if((0xC00000 & v2) == 0) {
            v5 |= ((v4 & 0x80) != 0 || !((s)o1).changed(v1) ? 0x400000 : 0x800000);
        }
        if((v4 & 0x100) != 0) {
            v5 |= 0x6000000;
        }
        else if((v2 & 0x6000000) == 0) {
            v5 |= (((s)o1).changed(f) ? 0x4000000 : 0x2000000);
        }
        if((v4 & 0x200) != 0) {
            v5 |= 0x30000000;
        }
        else if((0x30000000 & v2) == 0) {
            v5 |= (((s)o1).changed(f1) ? 0x20000000 : 0x10000000);
        }
        if((v4 & 0x400) == 0) {
            v6 = (v3 & 6) == 0 ? v3 | (((s)o1).changed(r0) ? 4 : 2) : v3;
        }
        else {
            v6 = v3 | 6;
        }
        if((v4 & 0x800) != 0) {
            v6 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v6 |= (((s)o1).changedInstance(q0) ? 0x20 : 16);
        }
        if((v5 & 306783379) != 306783378 || (v6 & 19) != 18 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v4 & 4) == 0 ? w0 : w.Companion;
                long v12 = (v4 & 8) == 0 ? v : k.DpOffset-YgX7TsA(0.0f, 0.0f);
                if((v4 & 16) == 0) {
                    scrollState2 = scrollState0;
                }
                else {
                    scrollState2 = ScrollKt.rememberScrollState(0, ((s)o1), 0, 1);
                    v5 &= 0xFFFF1FFF;
                }
                u2 = (v4 & 0x20) == 0 ? u0 : AndroidMenu_androidKt.a;
                if((v4 & 0x40) == 0) {
                    w11 = w10;
                }
                else {
                    w11 = Z0.INSTANCE.getShape(((s)o1), 6);
                    v5 &= 0xFFC7FFFF;
                }
                if((v4 & 0x80) == 0) {
                    w4 = w3;
                    v13 = v1;
                }
                else {
                    w4 = w3;
                    v13 = Z0.INSTANCE.getContainerColor(((s)o1), 6);
                    v5 &= 0xFE3FFFFF;
                }
                f4 = (v4 & 0x100) == 0 ? f : Z0.INSTANCE.getTonalElevation-D9Ej5fM();
                float f6 = (v4 & 0x200) == 0 ? f1 : Z0.INSTANCE.getShadowElevation-D9Ej5fM();
                if((v4 & 0x400) == 0) {
                    r2 = r0;
                    v11 = v5;
                    v10 = v13;
                    v9 = v12;
                }
                else {
                    v11 = v5;
                    v10 = v13;
                    v9 = v12;
                    r2 = null;
                }
                f5 = f6;
                w2 = w4;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v4 & 16) != 0) {
                    v5 &= 0xFFFF1FFF;
                }
                if((v4 & 0x40) != 0) {
                    v5 &= 0xFFC7FFFF;
                }
                if((v4 & 0x80) != 0) {
                    v5 &= 0xFE3FFFFF;
                }
                w2 = w0;
                v9 = v;
                scrollState2 = scrollState0;
                u2 = u0;
                w11 = w10;
                v10 = v1;
                f4 = f;
                r2 = r0;
                v11 = v5;
                f5 = f1;
            }
            ((s)o1).endDefaults();
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = new b0(Boolean.FALSE);
                ((s)o1).updateRememberedValue(object0);
            }
            ((b0)object0).setTargetState(Boolean.valueOf(z));
            if(((Boolean)((b0)object0).getCurrentState()).booleanValue() || ((Boolean)((b0)object0).getTargetState()).booleanValue()) {
                Object object1 = ((s)o1).rememberedValue();
                if(object1 == n0.getEmpty()) {
                    object1 = S1.mutableStateOf$default(J1.box-impl(J1.Companion.getCenter-SzJe1aQ()), null, 2, null);
                    ((s)o1).updateRememberedValue(object1);
                }
                e e0 = (e)((s)o1).consume(CompositionLocalsKt.getLocalDensity());
                u3 = u2;
                boolean z1 = ((s)o1).changed(e0);
                Object object2 = ((s)o1).rememberedValue();
                if(((v11 & 0x1C00) == 0x800 | z1) != 0 || object2 == n0.getEmpty()) {
                    object2 = new DropdownMenuPositionProvider(v9, e0, 0, new p(((D0)object1)) {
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
                    }, 4, null);
                    ((s)o1).updateRememberedValue(object2);
                }
                AndroidPopup_androidKt.Popup(((DropdownMenuPositionProvider)object2), a0, u3, b.rememberComposableLambda(0x7EC6F865, true, new p(w2, ((b0)object0), ((D0)object1), scrollState2, w11, v10, f4, f5, r2, q0) {
                    final r $border;
                    final long $containerColor;
                    final q $content;
                    final b0 $expandedState;
                    final w $modifier;
                    final ScrollState $scrollState;
                    final float $shadowElevation;
                    final w1 $shape;
                    final float $tonalElevation;
                    final D0 $transformOriginState;

                    {
                        this.$modifier = w0;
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
                        if((v & 3) == 2 && ((s)o0).getSkipping()) {
                            ((s)o0).skipToGroupEnd();
                            return;
                        }
                        MenuKt.DropdownMenuContent-Qj0Zi0g(this.$modifier, this.$expandedState, this.$transformOriginState, this.$scrollState, this.$shape, this.$containerColor, this.$tonalElevation, this.$shadowElevation, this.$border, this.$content, o0, b0.$stable << 3 | 0x180);
                    }
                }, ((s)o1), 54), ((s)o1), v11 & 0x70 | 0xC00 | v11 >> 9 & 0x380, 0);
            }
            else {
                u3 = u2;
            }
            w1 = w2;
            r1 = r2;
            v7 = v9;
            scrollState1 = scrollState2;
            f2 = f4;
            v8 = v10;
            u1 = u3;
            f3 = f5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            v7 = v;
            scrollState1 = scrollState0;
            u1 = u0;
            w11 = w10;
            v8 = v1;
            f2 = f;
            f3 = f1;
            r1 = r0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, a0, w1, v7, scrollState1, u1, w11, v8, f2, f3, r1, q0, v2, v3, v4) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final r $border;
                final long $containerColor;
                final q $content;
                final boolean $expanded;
                final w $modifier;
                final long $offset;
                final a $onDismissRequest;
                final u $properties;
                final ScrollState $scrollState;
                final float $shadowElevation;
                final w1 $shape;
                final float $tonalElevation;

                {
                    this.$expanded = z;
                    this.$onDismissRequest = a0;
                    this.$modifier = w0;
                    this.$offset = v;
                    this.$scrollState = scrollState0;
                    this.$properties = u0;
                    this.$shape = w10;
                    this.$containerColor = v1;
                    this.$tonalElevation = f;
                    this.$shadowElevation = f1;
                    this.$border = r0;
                    this.$content = q0;
                    this.$$changed = v2;
                    this.$$changed1 = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    AndroidMenu_androidKt.DropdownMenu-IlH_yew(this.$expanded, this.$onDismissRequest, this.$modifier, this.$offset, this.$scrollState, this.$properties, this.$shape, this.$containerColor, this.$tonalElevation, this.$shadowElevation, this.$border, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final void DropdownMenuItem(p p0, a a0, w w0, p p1, p p2, boolean z, a1 a10, O0 o00, androidx.compose.foundation.interaction.o o0, o o1, int v, int v1) {
        androidx.compose.foundation.interaction.o o3;
        a1 a11;
        boolean z1;
        p p6;
        p p5;
        w w1;
        O0 o01;
        p p7;
        w w2;
        androidx.compose.foundation.interaction.o o4;
        p p4;
        p p3;
        int v2;
        o o2 = ((s)o1).startRestartGroup(0x6CDBBE60);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o2).changedInstance(p0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o2).changedInstance(a0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o2).changed(w0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            p3 = p1;
        }
        else if((v & 0xC00) == 0) {
            p3 = p1;
            v2 |= (((s)o2).changedInstance(p3) ? 0x800 : 0x400);
        }
        else {
            p3 = p1;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            p4 = p2;
        }
        else if((v & 0x6000) == 0) {
            p4 = p2;
            v2 |= (((s)o2).changedInstance(p4) ? 0x4000 : 0x2000);
        }
        else {
            p4 = p2;
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o2).changed(z) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v2 |= ((v1 & 0x40) != 0 || !((s)o2).changed(a10) ? 0x80000 : 0x100000);
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o2).changed(o00) ? 0x800000 : 0x400000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v2) != 0x2492492 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v1 & 4) == 0 ? w0 : w.Companion;
                o4 = null;
                if((v1 & 8) != 0) {
                    p3 = null;
                }
                if((v1 & 16) != 0) {
                    p4 = null;
                }
                z1 = (v1 & 0x20) == 0 ? z : true;
                if((v1 & 0x40) == 0) {
                    a11 = a10;
                }
                else {
                    a11 = Z0.INSTANCE.itemColors(((s)o2), 6);
                    v2 &= 0xFFC7FFFF;
                }
                o01 = (v1 & 0x80) == 0 ? o00 : Z0.INSTANCE.getDropdownMenuItemContentPadding();
                if((v1 & 0x100) == 0) {
                    o4 = o0;
                }
                p7 = p4;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                o01 = o00;
                o4 = o0;
                w2 = w0;
                p7 = p4;
                z1 = z;
                a11 = a10;
            }
            ((s)o2).endDefaults();
            MenuKt.DropdownMenuItemContent(p0, a0, w2, p3, p7, z1, a11, o01, o4, ((s)o2), v2 & 0xFFFFFFE);
            w1 = w2;
            p5 = p3;
            o3 = o4;
            p6 = p7;
        }
        else {
            ((s)o2).skipToGroupEnd();
            o01 = o00;
            w1 = w0;
            p5 = p3;
            p6 = p4;
            z1 = z;
            a11 = a10;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(p0, a0, w1, p5, p6, z1, a11, o01, o3, v, v1) {
                final int $$changed;
                final int $$default;
                final a1 $colors;
                final O0 $contentPadding;
                final boolean $enabled;
                final androidx.compose.foundation.interaction.o $interactionSource;
                final p $leadingIcon;
                final w $modifier;
                final a $onClick;
                final p $text;
                final p $trailingIcon;

                {
                    this.$text = p0;
                    this.$onClick = a0;
                    this.$modifier = w0;
                    this.$leadingIcon = p1;
                    this.$trailingIcon = p2;
                    this.$enabled = z;
                    this.$colors = a10;
                    this.$contentPadding = o00;
                    this.$interactionSource = o0;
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
                    AndroidMenu_androidKt.DropdownMenuItem(this.$text, this.$onClick, this.$modifier, this.$leadingIcon, this.$trailingIcon, this.$enabled, this.$colors, this.$contentPadding, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final u getDefaultMenuProperties() {
        return AndroidMenu_androidKt.a;
    }
}

