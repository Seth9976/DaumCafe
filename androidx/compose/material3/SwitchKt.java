package androidx.compose.material3;

import B.e;
import G.d0;
import U7.a;
import U7.l;
import U7.p;
import androidx.compose.animation.core.E0;
import androidx.compose.animation.core.h0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.interaction.m;
import androidx.compose.foundation.interaction.n;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.k;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;

public abstract class SwitchKt {
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final h0 f;
    public static final E0 g;

    static {
        float f = d0.INSTANCE.getSelectedHandleWidth-D9Ej5fM();
        SwitchKt.a = f;
        SwitchKt.b = d0.INSTANCE.getUnselectedHandleWidth-D9Ej5fM();
        SwitchKt.c = d0.INSTANCE.getTrackWidth-D9Ej5fM();
        float f1 = d0.INSTANCE.getTrackHeight-D9Ej5fM();
        SwitchKt.d = f1;
        SwitchKt.e = (f1 - f) / 2.0f;
        SwitchKt.f = new h0(0, 1, null);
        SwitchKt.g = new E0(100, 0, null, 6, null);
    }

    public static final void Switch(boolean z, l l0, w w0, p p0, boolean z1, x2 x20, o o0, androidx.compose.runtime.o o1, int v, int v1) {
        x2 x22;
        boolean z3;
        o o3;
        p p2;
        w w1;
        o o4;
        w w2;
        x2 x23;
        boolean z4;
        p p3;
        int v4;
        int v3;
        x2 x21;
        boolean z2;
        p p1;
        int v2;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(1580463220);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o2).changed(z) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o2).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o2).changed(w0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            p1 = p0;
        }
        else if((v & 0xC00) == 0) {
            p1 = p0;
            v2 |= (((s)o2).changedInstance(p1) ? 0x800 : 0x400);
        }
        else {
            p1 = p0;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            z2 = z1;
        }
        else if((v & 0x6000) == 0) {
            z2 = z1;
            v2 |= (((s)o2).changed(z2) ? 0x4000 : 0x2000);
        }
        else {
            z2 = z1;
        }
        if((0x30000 & v) == 0) {
            if((v1 & 0x20) == 0) {
                x21 = x20;
                v3 = ((s)o2).changed(x21) ? 0x20000 : 0x10000;
            }
            else {
                x21 = x20;
                v3 = 0x10000;
            }
            v2 |= v3;
        }
        else {
            x21 = x20;
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((0x180000 & v) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v2) != 0x92492 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w w3 = (v1 & 4) == 0 ? w0 : w.Companion;
                if((v1 & 8) != 0) {
                    p1 = null;
                }
                if((v1 & 16) != 0) {
                    z2 = true;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                    x21 = y2.INSTANCE.colors(((s)o2), 6);
                }
                if((v1 & 0x40) == 0) {
                    v4 = v2;
                    p3 = p1;
                    o3 = o0;
                    z4 = z2;
                    x23 = x21;
                    w2 = w3;
                }
                else {
                    v4 = v2;
                    w2 = w3;
                    p3 = p1;
                    z4 = z2;
                    x23 = x21;
                    o3 = null;
                }
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                v4 = v2;
                p3 = p1;
                o3 = o0;
                z4 = z2;
                x23 = x21;
                w2 = w0;
            }
            ((s)o2).endDefaults();
            ((s)o2).startReplaceGroup(0x2EB3C1F3);
            if(o3 == null) {
                Object object0 = ((s)o2).rememberedValue();
                if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object0 = n.MutableInteractionSource();
                    ((s)o2).updateRememberedValue(object0);
                }
                o4 = (o)object0;
            }
            else {
                o4 = o3;
            }
            ((s)o2).endReplaceGroup();
            w w4 = l0 == null ? w.Companion : ToggleableKt.toggleable-O2vRcR0(O0.minimumInteractiveComponentSize(w.Companion), z, o4, null, z4, androidx.compose.ui.semantics.l.box-impl(androidx.compose.ui.semantics.l.Companion.getSwitch-o7Vup1c()), l0);
            SwitchKt.a(SizeKt.requiredSize-VpY3zN4(SizeKt.wrapContentSize$default(w2.then(w4), g.Companion.getCenter(), false, 2, null), SwitchKt.c, SwitchKt.d), z, z4, x23, p3, o4, f2.getValue(d0.INSTANCE.getHandleShape(), ((s)o2), 6), ((s)o2), v4 << 3 & 0x70 | v4 >> 6 & 0x380 | v4 >> 6 & 0x1C00 | v4 << 3 & 0xE000);
            w1 = w2;
            p2 = p3;
            z3 = z4;
            x22 = x23;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            p2 = p1;
            o3 = o0;
            z3 = z2;
            x22 = x21;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, l0, w1, p2, z3, x22, o3, v, v1) {
                final int $$changed;
                final int $$default;
                final boolean $checked;
                final x2 $colors;
                final boolean $enabled;
                final o $interactionSource;
                final w $modifier;
                final l $onCheckedChange;
                final p $thumbContent;

                {
                    this.$checked = z;
                    this.$onCheckedChange = l0;
                    this.$modifier = w0;
                    this.$thumbContent = p0;
                    this.$enabled = z1;
                    this.$colors = x20;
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
                    SwitchKt.Switch(this.$checked, this.$onCheckedChange, this.$modifier, this.$thumbContent, this.$enabled, this.$colors, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void a(w w0, boolean z, boolean z1, x2 x20, p p0, m m0, w1 w10, androidx.compose.runtime.o o0, int v) {
        int v5;
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(0xA0FBFA36);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changed(z1) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changed(x20) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v1 |= (((s)o1).changed(m0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v1 |= (((s)o1).changed(w10) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v1) != 0x92492 || !((s)o1).getSkipping()) {
            long v2 = x20.trackColor-WaAFU9c$material3_release(z1, z);
            long v3 = x20.thumbColor-WaAFU9c$material3_release(z1, z);
            d0 d00 = d0.INSTANCE;
            w1 w11 = f2.getValue(d00.getTrackShape(), o1, 6);
            w w1 = BackgroundKt.background-bw27NRU(androidx.compose.foundation.p.border-xT4_qwU(w0, d00.getTrackOutlineWidth-D9Ej5fM(), x20.borderColor-WaAFU9c$material3_release(z1, z), w11), v2, w11);
            d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v4 = k.getCurrentCompositeKeyHash(o1, 0);
            s s0 = (s)o1;
            F f0 = s0.getCurrentCompositionLocalMap();
            w w2 = androidx.compose.ui.n.materializeModifier(s0, w1);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a0);
            }
            else {
                s0.useNode();
            }
            p p1 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting()) {
                v5 = v1;
                z.w(v4, s0, v4, p1);
            }
            else {
                v5 = v1;
                if(!A.areEqual(s0.rememberedValue(), v4)) {
                    z.w(v4, s0, v4, p1);
                }
            }
            Updater.set-impl(s0, w2, f1.getSetModifier());
            w w3 = BackgroundKt.background-bw27NRU(IndicationKt.indication(BoxScopeInstance.INSTANCE.align(w.Companion, d0.getCenterStart()).then(new ThumbElement(m0, z)), m0, N1.rippleOrFallbackImplementation-9IZ8Weo(false, d00.getStateLayerSize-D9Ej5fM() / 2.0f, 0L, s0, 54, 4)), v3, w10);
            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getCenter(), false);
            int v6 = k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w4 = androidx.compose.ui.n.materializeModifier(s0, w3);
            a a1 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a1);
            }
            else {
                s0.useNode();
            }
            p p2 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v6)) {
                z.w(v6, s0, v6, p2);
            }
            e.B(f1, s0, w4, s0, 0x4558F502);
            if(p0 != null) {
                CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(b0.box-impl(x20.iconColor-WaAFU9c$material3_release(z1, z))), p0, s0, a1.$stable | v5 >> 9 & 0x70);
            }
            s0.endReplaceGroup();
            s0.endNode();
            s0.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new SwitchKt.SwitchImpl.2(w0, z, z1, x20, p0, m0, w10, v));
        }
    }

    public static final void access$SwitchImpl(w w0, boolean z, boolean z1, x2 x20, p p0, m m0, w1 w10, androidx.compose.runtime.o o0, int v) {
        SwitchKt.a(w0, z, z1, x20, p0, m0, w10, o0, v);
    }

    public static final float getThumbDiameter() {
        return SwitchKt.a;
    }

    public static final float getUncheckedThumbDiameter() {
        return SwitchKt.b;
    }
}

