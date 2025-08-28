package androidx.compose.material3;

import B.e;
import G.P;
import U7.a;
import U7.p;
import U7.q;
import androidx.compose.animation.core.F0;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.j0;
import androidx.compose.foundation.U;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.i1;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.colorspace.i;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.semantics.l;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.x;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.F;
import kotlin.L;
import kotlin.jvm.internal.A;

public abstract class TabKt {
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final long f;
    public static final float g;

    static {
        TabKt.a = P.INSTANCE.getContainerHeight-D9Ej5fM();
        TabKt.b = 72.0f;
        TabKt.c = 16.0f;
        TabKt.d = 14.0f;
        TabKt.e = 6.0f;
        TabKt.f = F.getSp(20);
        TabKt.g = 8.0f;
    }

    public static final void LeadingIconTab-wqdebIU(boolean z, a a0, p p0, p p1, w w0, boolean z1, long v, long v1, o o0, androidx.compose.runtime.o o1, int v2, int v3) {
        long v9;
        long v8;
        boolean z3;
        o o3;
        w w1;
        long v11;
        boolean z4;
        o o4;
        long v10;
        w w2;
        long v13;
        long v12;
        int v7;
        int v6;
        int v5;
        boolean z2;
        int v4;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0xD1AB1740);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o2).changed(z) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v4 |= (((s)o2).changedInstance(a0) ? 0x20 : 16);
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
        }
        else if((v2 & 0x180) == 0) {
            v4 |= (((s)o2).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
        }
        else if((v2 & 0xC00) == 0) {
            v4 |= (((s)o2).changedInstance(p1) ? 0x800 : 0x400);
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
        }
        else if((v2 & 0x6000) == 0) {
            v4 |= (((s)o2).changed(w0) ? 0x4000 : 0x2000);
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
            z2 = z1;
        }
        else if((0x30000 & v2) == 0) {
            z2 = z1;
            v4 |= (((s)o2).changed(z2) ? 0x20000 : 0x10000);
        }
        else {
            z2 = z1;
        }
        if((0x180000 & v2) == 0) {
            v4 |= ((v3 & 0x40) != 0 || !((s)o2).changed(v) ? 0x80000 : 0x100000);
        }
        if((0xC00000 & v2) == 0) {
            if((v3 & 0x80) == 0) {
                v5 = v4;
                v6 = ((s)o2).changed(v1) ? 0x800000 : 0x400000;
            }
            else {
                v5 = v4;
                v6 = 0x400000;
            }
            v7 = v5 | v6;
        }
        else {
            v7 = v4;
        }
        if((v3 & 0x100) != 0) {
            v7 |= 0x6000000;
        }
        else if((0x6000000 & v2) == 0) {
            v7 |= (((s)o2).changed(o0) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v7) != 0x2492492 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v2 & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w w3 = (v3 & 16) == 0 ? w0 : w.Companion;
                if((v3 & 0x20) != 0) {
                    z2 = true;
                }
                if((v3 & 0x40) == 0) {
                    v12 = v;
                }
                else {
                    v12 = ((b0)((s)o2).consume(Z.getLocalContentColor())).unbox-impl();
                    v7 &= 0xFFC7FFFF;
                }
                if((v3 & 0x80) == 0) {
                    v13 = v1;
                }
                else {
                    v7 &= 0xFE3FFFFF;
                    v13 = v12;
                }
                o4 = (v3 & 0x100) == 0 ? o0 : null;
                w2 = w3;
                v11 = v12;
                z4 = z2;
                v10 = v13;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v3 & 0x40) != 0) {
                    v7 &= 0xFFC7FFFF;
                }
                if((v3 & 0x80) != 0) {
                    v7 &= 0xFE3FFFFF;
                }
                w2 = w0;
                v10 = v1;
                o4 = o0;
                z4 = z2;
                v11 = v;
            }
            ((s)o2).endDefaults();
            TabKt.a(v11, v10, z, b.rememberComposableLambda(0xE66D6804, true, new p(w2, z, o4, N1.rippleOrFallbackImplementation-9IZ8Weo(true, 0.0f, v11, ((s)o2), v7 >> 12 & 0x380 | 6, 2), z4, a0, p1, p0) {
                final boolean $enabled;
                final p $icon;
                final o $interactionSource;
                final w $modifier;
                final a $onClick;
                final U $ripple;
                final boolean $selected;
                final p $text;

                {
                    this.$modifier = w0;
                    this.$selected = z;
                    this.$interactionSource = o0;
                    this.$ripple = u0;
                    this.$enabled = z1;
                    this.$onClick = a0;
                    this.$icon = p0;
                    this.$text = p1;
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
                    w w0 = SizeKt.height-3ABfNKs(this.$modifier, TabKt.access$getSmallTabHeight$p());
                    l l0 = l.box-impl(l.Companion.getTab-o7Vup1c());
                    w w1 = SizeKt.fillMaxWidth$default(PaddingKt.padding-VpY3zN4$default(SelectableKt.selectable-O2vRcR0(w0, this.$selected, this.$interactionSource, this.$ripple, this.$enabled, l0, this.$onClick), TabKt.getHorizontalTextPadding(), 0.0f, 2, null), 0.0f, 1, null);
                    p p0 = this.$icon;
                    p p1 = this.$text;
                    n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getCenter(), g.Companion.getCenterVertically(), o0, 54);
                    int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                    androidx.compose.runtime.F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w2 = n.materializeModifier(((s)o0), w1);
                    f f1 = androidx.compose.ui.node.g.Companion;
                    a a0 = f1.getConstructor();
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
                    p p2 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                        z.w(v1, ((s)o1), v1, p2);
                    }
                    p0.invoke(((s)o0), e.g(f1, ((s)o1), w2, 0));
                    i1.Spacer(SizeKt.requiredWidth-3ABfNKs(w.Companion, TabKt.access$getTextDistanceFromLeadingIcon$p()), ((s)o0), 6);
                    TextKt.ProvideTextStyle(k0.copy-p1EtxEg$default(a3.getValue(P.INSTANCE.getLabelTextFont(), ((s)o0), 6), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, x.Companion.getCenter-e0LSkKk(), 0, 0L, null, null, null, 0, 0, null, 0xFF7FFF, null), p1, ((s)o0), 0);
                    ((s)o0).endNode();
                }
            }, ((s)o2), 54), ((s)o2), v7 >> 18 & 0x70 | (v7 >> 18 & 14 | 0xC00) | v7 << 6 & 0x380);
            z3 = z4;
            v8 = v11;
            v9 = v10;
            o3 = o4;
            w1 = w2;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            o3 = o0;
            z3 = z2;
            v8 = v;
            v9 = v1;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, a0, p0, p1, w1, z3, v8, v9, o3, v2, v3) {
                final int $$changed;
                final int $$default;
                final boolean $enabled;
                final p $icon;
                final o $interactionSource;
                final w $modifier;
                final a $onClick;
                final boolean $selected;
                final long $selectedContentColor;
                final p $text;
                final long $unselectedContentColor;

                {
                    this.$selected = z;
                    this.$onClick = a0;
                    this.$text = p0;
                    this.$icon = p1;
                    this.$modifier = w0;
                    this.$enabled = z1;
                    this.$selectedContentColor = v;
                    this.$unselectedContentColor = v1;
                    this.$interactionSource = o0;
                    this.$$changed = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    TabKt.LeadingIconTab-wqdebIU(this.$selected, this.$onClick, this.$text, this.$icon, this.$modifier, this.$enabled, this.$selectedContentColor, this.$unselectedContentColor, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void Tab-bogVsAg(boolean z, a a0, w w0, boolean z1, long v, long v1, o o0, q q0, androidx.compose.runtime.o o1, int v2, int v3) {
        o o3;
        long v11;
        long v10;
        boolean z3;
        w w2;
        o o4;
        long v12;
        long v13;
        int v9;
        int v8;
        int v7;
        int v6;
        long v5;
        boolean z2;
        w w1;
        int v4;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(-202735880);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o2).changed(z) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v4 |= (((s)o2).changedInstance(a0) ? 0x20 : 16);
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
            w1 = w0;
        }
        else if((v2 & 0x180) == 0) {
            w1 = w0;
            v4 |= (((s)o2).changed(w1) ? 0x100 : 0x80);
        }
        else {
            w1 = w0;
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
            z2 = z1;
        }
        else if((v2 & 0xC00) == 0) {
            z2 = z1;
            v4 |= (((s)o2).changed(z2) ? 0x800 : 0x400);
        }
        else {
            z2 = z1;
        }
        if((v2 & 0x6000) == 0) {
            if((v3 & 16) == 0) {
                v5 = v;
                v6 = ((s)o2).changed(v5) ? 0x4000 : 0x2000;
            }
            else {
                v5 = v;
                v6 = 0x2000;
            }
            v4 |= v6;
        }
        else {
            v5 = v;
        }
        if((0x30000 & v2) == 0) {
            if((v3 & 0x20) == 0) {
                v7 = v4;
                v8 = ((s)o2).changed(v1) ? 0x20000 : 0x10000;
            }
            else {
                v7 = v4;
                v8 = 0x10000;
            }
            v9 = v8 | v7;
        }
        else {
            v9 = v4;
        }
        if((v3 & 0x40) != 0) {
            v9 |= 0x180000;
        }
        else if((0x180000 & v2) == 0) {
            v9 |= (((s)o2).changed(o0) ? 0x100000 : 0x80000);
        }
        if((v3 & 0x80) != 0) {
            v9 |= 0xC00000;
        }
        else if((v2 & 0xC00000) == 0) {
            v9 |= (((s)o2).changedInstance(q0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v9) != 4793490 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v2 & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                if((v3 & 4) != 0) {
                    w1 = w.Companion;
                }
                if((v3 & 8) != 0) {
                    z2 = true;
                }
                if((v3 & 16) != 0) {
                    v9 &= 0xFFFF1FFF;
                    v5 = ((b0)((s)o2).consume(Z.getLocalContentColor())).unbox-impl();
                }
                if((v3 & 0x20) == 0) {
                    v13 = v1;
                }
                else {
                    v9 &= 0xFFF8FFFF;
                    v13 = v5;
                }
                if((v3 & 0x40) == 0) {
                    o4 = o0;
                    v12 = v13;
                }
                else {
                    v12 = v13;
                    o4 = null;
                }
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v3 & 16) != 0) {
                    v9 &= 0xFFFF1FFF;
                }
                if((v3 & 0x20) != 0) {
                    v9 &= 0xFFF8FFFF;
                }
                v12 = v1;
                o4 = o0;
            }
            ((s)o2).endDefaults();
            TabKt.a(v5, v12, z, b.rememberComposableLambda(0xDF1ABBB4, true, new p(w1, z, o4, N1.rippleOrFallbackImplementation-9IZ8Weo(true, 0.0f, v5, ((s)o2), v9 >> 6 & 0x380 | 6, 2), z2, a0, q0) {
                final q $content;
                final boolean $enabled;
                final o $interactionSource;
                final w $modifier;
                final a $onClick;
                final U $ripple;
                final boolean $selected;

                {
                    this.$modifier = w0;
                    this.$selected = z;
                    this.$interactionSource = o0;
                    this.$ripple = u0;
                    this.$enabled = z1;
                    this.$onClick = a0;
                    this.$content = q0;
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
                    l l0 = l.box-impl(l.Companion.getTab-o7Vup1c());
                    w w0 = SizeKt.fillMaxWidth$default(SelectableKt.selectable-O2vRcR0(this.$modifier, this.$selected, this.$interactionSource, this.$ripple, this.$enabled, l0, this.$onClick), 0.0f, 1, null);
                    q q0 = this.$content;
                    n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.getCenter(), g.Companion.getCenterHorizontally(), o0, 54);
                    int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                    androidx.compose.runtime.F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w1 = n.materializeModifier(((s)o0), w0);
                    f f1 = androidx.compose.ui.node.g.Companion;
                    a a0 = f1.getConstructor();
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
                    p p0 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                        z.w(v1, ((s)o1), v1, p0);
                    }
                    Updater.set-impl(((s)o1), w1, f1.getSetModifier());
                    q0.invoke(H.INSTANCE, ((s)o0), 6);
                    ((s)o0).endNode();
                }
            }, ((s)o2), 54), ((s)o2), v9 >> 12 & 0x70 | (v9 >> 12 & 14 | 0xC00) | v9 << 6 & 0x380);
            w2 = w1;
            z3 = z2;
            v10 = v5;
            v11 = v12;
            o3 = o4;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w2 = w1;
            z3 = z2;
            v10 = v5;
            v11 = v1;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, a0, w2, z3, v10, v11, o3, q0, v2, v3) {
                final int $$changed;
                final int $$default;
                final q $content;
                final boolean $enabled;
                final o $interactionSource;
                final w $modifier;
                final a $onClick;
                final boolean $selected;
                final long $selectedContentColor;
                final long $unselectedContentColor;

                {
                    this.$selected = z;
                    this.$onClick = a0;
                    this.$modifier = w0;
                    this.$enabled = z1;
                    this.$selectedContentColor = v;
                    this.$unselectedContentColor = v1;
                    this.$interactionSource = o0;
                    this.$content = q0;
                    this.$$changed = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    TabKt.Tab-bogVsAg(this.$selected, this.$onClick, this.$modifier, this.$enabled, this.$selectedContentColor, this.$unselectedContentColor, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void Tab-wqdebIU(boolean z, a a0, w w0, boolean z1, p p0, p p1, long v, long v1, o o0, androidx.compose.runtime.o o1, int v2, int v3) {
        o o3;
        long v9;
        long v8;
        p p5;
        p p4;
        boolean z3;
        w w1;
        long v11;
        p p6;
        o o4;
        long v10;
        long v12;
        int v7;
        int v6;
        int v5;
        p p3;
        p p2;
        boolean z2;
        int v4;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(-350627181);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o2).changed(z) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v4 |= (((s)o2).changedInstance(a0) ? 0x20 : 16);
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
        }
        else if((v2 & 0x180) == 0) {
            v4 |= (((s)o2).changed(w0) ? 0x100 : 0x80);
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
            z2 = z1;
        }
        else if((v2 & 0xC00) == 0) {
            z2 = z1;
            v4 |= (((s)o2).changed(z2) ? 0x800 : 0x400);
        }
        else {
            z2 = z1;
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
            p2 = p0;
        }
        else if((v2 & 0x6000) == 0) {
            p2 = p0;
            v4 |= (((s)o2).changedInstance(p2) ? 0x4000 : 0x2000);
        }
        else {
            p2 = p0;
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
            p3 = p1;
        }
        else if((0x30000 & v2) == 0) {
            p3 = p1;
            v4 |= (((s)o2).changedInstance(p3) ? 0x20000 : 0x10000);
        }
        else {
            p3 = p1;
        }
        if((0x180000 & v2) == 0) {
            if((v3 & 0x40) == 0) {
                v5 = v4;
                v6 = ((s)o2).changed(v) ? 0x100000 : 0x80000;
            }
            else {
                v5 = v4;
                v6 = 0x80000;
            }
            v7 = v5 | v6;
        }
        else {
            v7 = v4;
        }
        if((v2 & 0xC00000) == 0) {
            v7 |= ((v3 & 0x80) != 0 || !((s)o2).changed(v1) ? 0x400000 : 0x800000);
        }
        if((v3 & 0x100) != 0) {
            v7 |= 0x6000000;
        }
        else if((v2 & 0x6000000) == 0) {
            v7 |= (((s)o2).changed(o0) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v7) != 0x2492492 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            androidx.compose.runtime.internal.a a1 = null;
            if((v2 & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w1 = (v3 & 4) == 0 ? w0 : w.Companion;
                if((v3 & 8) != 0) {
                    z2 = true;
                }
                if((v3 & 16) != 0) {
                    p2 = null;
                }
                if((v3 & 0x20) != 0) {
                    p3 = null;
                }
                if((v3 & 0x40) == 0) {
                    v11 = v;
                }
                else {
                    v11 = ((b0)((s)o2).consume(Z.getLocalContentColor())).unbox-impl();
                    v7 &= 0xFFC7FFFF;
                }
                if((v3 & 0x80) == 0) {
                    v12 = v1;
                }
                else {
                    v7 &= 0xFE3FFFFF;
                    v12 = v11;
                }
                if((v3 & 0x100) == 0) {
                    o4 = o0;
                    p6 = p3;
                    v10 = v12;
                }
                else {
                    p6 = p3;
                    v10 = v12;
                    o4 = null;
                }
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v3 & 0x40) != 0) {
                    v7 &= 0xFFC7FFFF;
                }
                if((v3 & 0x80) != 0) {
                    v7 &= 0xFE3FFFFF;
                }
                v10 = v1;
                o4 = o0;
                w1 = w0;
                p6 = p3;
                v11 = v;
            }
            ((s)o2).endDefaults();
            ((s)o2).startReplaceGroup(79583089);
            if(p2 != null) {
                a1 = b.rememberComposableLambda(0x2A4090BC, true, new p(p2) {
                    final p $text;

                    {
                        this.$text = p0;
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
                        TextKt.ProvideTextStyle(k0.copy-p1EtxEg$default(a3.getValue(P.INSTANCE.getLabelTextFont(), o0, 6), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, x.Companion.getCenter-e0LSkKk(), 0, 0L, null, null, null, 0, 0, null, 0xFF7FFF, null), this.$text, o0, 0);
                    }
                }, ((s)o2), 54);
            }
            ((s)o2).endReplaceGroup();
            TabKt.Tab-bogVsAg(z, a0, w1, z2, v11, v10, o4, b.rememberComposableLambda(1540996038, true, new q(a1, p6) {
                final p $icon;
                final p $styledText;

                {
                    this.$styledText = p0;
                    this.$icon = p1;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((G)object0), ((androidx.compose.runtime.o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(G g0, androidx.compose.runtime.o o0, int v) {
                    if((v & 17) == 16 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    TabKt.access$TabBaselineLayout(this.$styledText, this.$icon, o0, 0);
                }
            }, ((s)o2), 54), ((s)o2), v7 & 14 | 0xC00000 | v7 & 0x70 | v7 & 0x380 | v7 & 0x1C00 | 0xE000 & v7 >> 6 | 0x70000 & v7 >> 6 | v7 >> 6 & 0x380000, 0);
            v8 = v11;
            p4 = p2;
            p5 = p6;
            o3 = o4;
            z3 = z2;
            v9 = v10;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            z3 = z2;
            p4 = p2;
            p5 = p3;
            v8 = v;
            v9 = v1;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, a0, w1, z3, p4, p5, v8, v9, o3, v2, v3) {
                final int $$changed;
                final int $$default;
                final boolean $enabled;
                final p $icon;
                final o $interactionSource;
                final w $modifier;
                final a $onClick;
                final boolean $selected;
                final long $selectedContentColor;
                final p $text;
                final long $unselectedContentColor;

                {
                    this.$selected = z;
                    this.$onClick = a0;
                    this.$modifier = w0;
                    this.$enabled = z1;
                    this.$text = p0;
                    this.$icon = p1;
                    this.$selectedContentColor = v;
                    this.$unselectedContentColor = v1;
                    this.$interactionSource = o0;
                    this.$$changed = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    TabKt.Tab-wqdebIU(this.$selected, this.$onClick, this.$modifier, this.$enabled, this.$text, this.$icon, this.$selectedContentColor, this.$unselectedContentColor, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void a(long v, long v1, boolean z, p p0, androidx.compose.runtime.o o0, int v2) {
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(0x2BDA6088);
        int v3 = (v2 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v2 : v2;
        if((v2 & 0x30) == 0) {
            v3 |= (((s)o1).changed(v1) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v3 |= (((s)o1).changed(z) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            v3 |= (((s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v3 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            Transition transition0 = TransitionKt.updateTransition(Boolean.valueOf(z), null, o1, v3 >> 6 & 14, 2);
            TabKt.TabTransition.color.2 tabKt$TabTransition$color$20 = TabKt.TabTransition.color.2.INSTANCE;
            boolean z1 = ((Boolean)transition0.getTargetState()).booleanValue();
            ((s)o1).startReplaceGroup(0x88F7CF25);
            ((s)o1).endReplaceGroup();
            i i0 = b0.getColorSpace-impl((z1 ? v : v1));
            boolean z2 = ((s)o1).changed(i0);
            Object object0 = ((s)o1).rememberedValue();
            if(z2 || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object0 = (F0)androidx.compose.animation.n.getVectorConverter(b0.Companion).invoke(i0);
                ((s)o1).updateRememberedValue(object0);
            }
            boolean z3 = ((Boolean)transition0.getCurrentState()).booleanValue();
            ((s)o1).startReplaceGroup(0x88F7CF25);
            ((s)o1).endReplaceGroup();
            b0 b00 = b0.box-impl((z3 ? v : v1));
            boolean z4 = ((Boolean)transition0.getTargetState()).booleanValue();
            ((s)o1).startReplaceGroup(0x88F7CF25);
            ((s)o1).endReplaceGroup();
            CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(b0.box-impl(((b0)TransitionKt.createTransitionAnimation(transition0, b00, b0.box-impl((z4 ? v : v1)), ((androidx.compose.animation.core.H)tabKt$TabTransition$color$20.invoke(transition0.getSegment(), ((s)o1), 0)), ((F0)object0), "ColorAnimation", ((s)o1), 0).getValue()).unbox-impl())), p0, ((s)o1), v3 >> 6 & 0x70 | a1.$stable);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new TabKt.TabTransition.1(v, v1, z, p0, v2));
        }
    }

    public static final void access$TabBaselineLayout(p p0, p p1, androidx.compose.runtime.o o0, int v) {
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(0x1EA50644);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(p0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(p1) ? 0x20 : 16);
        }
        int v2 = 1;
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            if((v1 & 0x70) != 0x20) {
                v2 = 0;
            }
            s s0 = (s)o1;
            Object object0 = s0.rememberedValue();
            if((((v1 & 14) == 4 ? 1 : 0) | v2) != 0 || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object0 = new TabKt.TabBaselineLayout.2.1(p0, p1);
                s0.updateRememberedValue(object0);
            }
            t t0 = w.Companion;
            int v3 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
            w w0 = n.materializeModifier(s0, t0);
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
            p p2 = z.e(f1, s0, ((n0)object0), s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p2);
            }
            e.B(f1, s0, w0, s0, 0x33F30BBF);
            if(p0 != null) {
                w w1 = PaddingKt.padding-VpY3zN4$default(androidx.compose.ui.layout.P.layoutId(t0, "text"), TabKt.c, 0.0f, 2, null);
                n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                int v4 = k.getCurrentCompositeKeyHash(s0, 0);
                androidx.compose.runtime.F f2 = s0.getCurrentCompositionLocalMap();
                w w2 = n.materializeModifier(s0, w1);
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
                p p3 = z.e(f1, s0, n00, s0, f2);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                    z.w(v4, s0, v4, p3);
                }
                p0.invoke(s0, e.g(f1, s0, w2, v1 & 14));
                s0.endNode();
            }
            s0.endReplaceGroup();
            s0.startReplaceGroup(0x33F31C93);
            if(p1 != null) {
                w w3 = androidx.compose.ui.layout.P.layoutId(t0, "icon");
                n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                int v5 = k.getCurrentCompositeKeyHash(s0, 0);
                androidx.compose.runtime.F f3 = s0.getCurrentCompositionLocalMap();
                w w4 = n.materializeModifier(s0, w3);
                a a2 = f1.getConstructor();
                if(s0.getApplier() == null) {
                    k.invalidApplier();
                }
                s0.startReusableNode();
                if(s0.getInserting()) {
                    s0.createNode(a2);
                }
                else {
                    s0.useNode();
                }
                p p4 = z.e(f1, s0, n01, s0, f3);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v5)) {
                    z.w(v5, s0, v5, p4);
                }
                Updater.set-impl(s0, w4, f1.getSetModifier());
                j0.x(v1 >> 3 & 14, p1, s0);
            }
            boolean z = !z.B(s0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new TabKt.TabBaselineLayout.3(p0, p1, v));
        }
    }

    public static final void access$TabTransition-Klgx-Pg(long v, long v1, boolean z, p p0, androidx.compose.runtime.o o0, int v2) {
        TabKt.a(v, v1, z, p0, o0, v2);
    }

    public static final long access$getIconDistanceFromBaseline$p() {
        return TabKt.f;
    }

    public static final float access$getLargeTabHeight$p() {
        return TabKt.b;
    }

    public static final float access$getSmallTabHeight$p() {
        return TabKt.a;
    }

    public static final float access$getTextDistanceFromLeadingIcon$p() {
        return TabKt.g;
    }

    public static final void access$placeTextAndIcon(M0 m00, g0.e e0, N0 n00, N0 n01, int v, int v1, int v2, int v3) {
        int v4 = e0.roundToPx-0680j_4((v2 == v3 ? TabKt.d : TabKt.e));
        int v5 = e0.roundToPx-0680j_4(P.INSTANCE.getActiveIndicatorHeight-D9Ej5fM());
        int v6 = e0.roundToPx--R2X_6o(TabKt.f);
        int v7 = v1 - v3 - (v5 + v4);
        M0.placeRelative$default(m00, n00, j0.C(n00, v, 2), v7, 0.0f, 4, null);
        M0.placeRelative$default(m00, n01, j0.C(n01, v, 2), v7 - (v6 + n01.getHeight() - v2), 0.0f, 4, null);
    }

    public static final void access$placeTextOrIcon(M0 m00, N0 n00, int v) {
        M0.placeRelative$default(m00, n00, 0, j0.g(n00, v, 2), 0.0f, 4, null);
    }

    public static final float getHorizontalTextPadding() {
        return TabKt.c;
    }
}

