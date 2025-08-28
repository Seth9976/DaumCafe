package androidx.compose.material3;

import G.E;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import Z7.B;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.e0;
import androidx.compose.animation.j0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.U;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.layout.p1;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.material3.internal.G;
import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.D1;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.layout.F0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.P;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.c;
import g0.e;
import g0.j;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public abstract class NavigationBarKt {
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final float f;

    static {
        NavigationBarKt.a = E.INSTANCE.getContainerHeight-D9Ej5fM();
        NavigationBarKt.b = 8.0f;
        NavigationBarKt.c = 4.0f;
        NavigationBarKt.d = j.constructor-impl(j.constructor-impl(E.INSTANCE.getActiveIndicatorWidth-D9Ej5fM() - E.INSTANCE.getIconSize-D9Ej5fM()) / 2.0f);
        NavigationBarKt.e = j.constructor-impl(j.constructor-impl(E.INSTANCE.getActiveIndicatorHeight-D9Ej5fM() - E.INSTANCE.getIconSize-D9Ej5fM()) / 2.0f);
        NavigationBarKt.f = 12.0f;
    }

    public static final void NavigationBar-HsRjFd4(w w0, long v, long v1, float f, p1 p10, q q0, o o0, int v2, int v3) {
        w w1;
        w w2;
        int v9;
        p1 p11;
        float f1;
        int v8;
        long v7;
        int v6;
        long v5;
        int v4;
        o o1 = ((s)o0).startRestartGroup(0x5F2D444B);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v2 & 0x30) == 0) {
            if((v3 & 2) == 0) {
                v5 = v;
                v6 = ((s)o1).changed(v5) ? 0x20 : 16;
            }
            else {
                v5 = v;
                v6 = 16;
            }
            v4 |= v6;
        }
        else {
            v5 = v;
        }
        if((v2 & 0x180) == 0) {
            if((v3 & 4) == 0) {
                v7 = v1;
                v8 = ((s)o1).changed(v7) ? 0x100 : 0x80;
            }
            else {
                v7 = v1;
                v8 = 0x80;
            }
            v4 |= v8;
        }
        else {
            v7 = v1;
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
            f1 = f;
        }
        else if((v2 & 0xC00) == 0) {
            f1 = f;
            v4 |= (((s)o1).changed(f1) ? 0x800 : 0x400);
        }
        else {
            f1 = f;
        }
        if((v2 & 0x6000) == 0) {
            if((v3 & 16) == 0) {
                p11 = p10;
                v9 = ((s)o1).changed(p11) ? 0x4000 : 0x2000;
            }
            else {
                p11 = p10;
                v9 = 0x2000;
            }
            v4 |= v9;
        }
        else {
            p11 = p10;
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
        }
        else if((v2 & 0x30000) == 0) {
            v4 |= (((s)o1).changedInstance(q0) ? 0x20000 : 0x10000);
        }
        if((74899 & v4) != 74898 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v3 & 1) == 0 ? w0 : w.Companion;
                if((v3 & 2) != 0) {
                    v5 = androidx.compose.material3.p1.INSTANCE.getContainerColor(((s)o1), 6);
                    v4 &= 0xFFFFFF8F;
                }
                if((v3 & 4) != 0) {
                    v7 = I.contentColorFor-4WTKRHQ(W0.INSTANCE.getColorScheme(((s)o1), 6), v5);
                    v4 &= -897;
                }
                if((v3 & 8) != 0) {
                    f1 = androidx.compose.material3.p1.INSTANCE.getElevation-D9Ej5fM();
                }
                if((v3 & 16) != 0) {
                    v4 &= 0xFFFF1FFF;
                    p11 = androidx.compose.material3.p1.INSTANCE.getWindowInsets(((s)o1), 6);
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v3 & 2) != 0) {
                    v4 &= 0xFFFFFF8F;
                }
                if((v3 & 4) != 0) {
                    v4 &= -897;
                }
                if((v3 & 16) != 0) {
                    v4 &= 0xFFFF1FFF;
                }
                w2 = w0;
            }
            ((s)o1).endDefaults();
            SurfaceKt.Surface-T9BRK9s(w2, null, v5, v7, f1, 0.0f, null, b.rememberComposableLambda(105663120, true, new p(p11, q0) {
                final q $content;
                final p1 $windowInsets;

                {
                    this.$windowInsets = p10;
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
                    w w0 = SelectableGroupKt.selectableGroup(SizeKt.defaultMinSize-VpY3zN4$default(WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), this.$windowInsets), 0.0f, NavigationBarKt.access$getNavigationBarHeight$p(), 1, null));
                    t t0 = Arrangement.INSTANCE.spacedBy-0680j_4(NavigationBarKt.getNavigationBarItemHorizontalPadding());
                    q q0 = this.$content;
                    n0 n00 = androidx.compose.foundation.layout.W0.rowMeasurePolicy(t0, g.Companion.getCenterVertically(), o0, 54);
                    int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                    F f0 = ((s)o0).getCurrentCompositionLocalMap();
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
                    o o1 = Updater.constructor-impl(((s)o0));
                    p p0 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                        z.w(v1, ((s)o1), v1, p0);
                    }
                    Updater.set-impl(((s)o1), w1, f1.getSetModifier());
                    q0.invoke(Y0.INSTANCE, ((s)o0), 6);
                    ((s)o0).endNode();
                }
            }, ((s)o1), 54), ((s)o1), v4 & 14 | 0xC00000 | v4 << 3 & 0x380 | v4 << 3 & 0x1C00 | v4 << 3 & 0xE000, 98);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, v5, v7, f1, p11, q0, v2, v3) {
                final int $$changed;
                final int $$default;
                final long $containerColor;
                final q $content;
                final long $contentColor;
                final w $modifier;
                final float $tonalElevation;
                final p1 $windowInsets;

                {
                    this.$modifier = w0;
                    this.$containerColor = v;
                    this.$contentColor = v1;
                    this.$tonalElevation = f;
                    this.$windowInsets = p10;
                    this.$content = q0;
                    this.$$changed = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    NavigationBarKt.NavigationBar-HsRjFd4(this.$modifier, this.$containerColor, this.$contentColor, this.$tonalElevation, this.$windowInsets, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void NavigationBarItem(X0 x00, boolean z, a a0, p p0, w w0, boolean z1, p p1, boolean z2, q1 q10, androidx.compose.foundation.interaction.o o0, o o1, int v, int v1) {
        androidx.compose.foundation.interaction.o o3;
        boolean z5;
        w w1;
        q1 q11;
        boolean z4;
        p p2;
        boolean z7;
        androidx.compose.runtime.internal.a a2;
        p p4;
        androidx.compose.foundation.interaction.o o5;
        q1 q12;
        w w2;
        androidx.compose.foundation.interaction.o o4;
        boolean z6;
        p p3;
        boolean z3;
        int v2;
        o o2 = ((s)o1).startRestartGroup(0xD873A042);
        if((0x80000000 & v1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o2).changed(x00) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 1) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o2).changed(z) ? 0x20 : 16);
        }
        if((v1 & 2) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o2).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v1 & 4) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o2).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v1 & 8) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o2).changed(w0) ? 0x4000 : 0x2000);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x30000;
            z3 = z1;
        }
        else if((0x30000 & v) == 0) {
            z3 = z1;
            v2 |= (((s)o2).changed(z3) ? 0x20000 : 0x10000);
        }
        else {
            z3 = z1;
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x180000;
        }
        else if((0x180000 & v) == 0) {
            v2 |= (((s)o2).changedInstance(p1) ? 0x100000 : 0x80000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o2).changed(z2) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v) == 0) {
            v2 |= ((v1 & 0x80) != 0 || !((s)o2).changed(q10) ? 0x2000000 : 0x4000000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) != 306783378 || !((s)o2).getSkipping()) {
            s s0 = (s)o2;
            s0.startDefaults();
            if((v & 1) == 0 || s0.getDefaultsInvalid()) {
                w2 = (v1 & 8) == 0 ? w0 : w.Companion;
                if((v1 & 16) != 0) {
                    z3 = true;
                }
                p3 = (v1 & 0x20) == 0 ? p1 : null;
                z6 = (v1 & 0x40) == 0 ? z2 : true;
                if((v1 & 0x80) == 0) {
                    q12 = q10;
                }
                else {
                    q12 = r1.INSTANCE.colors(s0, 6);
                    v2 &= 0xF1FFFFFF;
                }
                o4 = (v1 & 0x100) == 0 ? o0 : null;
            }
            else {
                s0.skipToGroupEnd();
                if((v1 & 0x80) != 0) {
                    v2 &= 0xF1FFFFFF;
                }
                p3 = p1;
                z6 = z2;
                o4 = o0;
                w2 = w0;
                q12 = q10;
            }
            s0.endDefaults();
            s0.startReplaceGroup(-103235253);
            if(o4 == null) {
                Object object0 = s0.rememberedValue();
                if(object0 == o.Companion.getEmpty()) {
                    object0 = androidx.compose.foundation.interaction.n.MutableInteractionSource();
                    s0.updateRememberedValue(object0);
                }
                o5 = (androidx.compose.foundation.interaction.o)object0;
            }
            else {
                o5 = o4;
            }
            s0.endReplaceGroup();
            androidx.compose.runtime.internal.a a1 = b.rememberComposableLambda(-1419576100, true, new p(q12, z, z3, p3, z6, p0) {
                final boolean $alwaysShowLabel;
                final q1 $colors;
                final boolean $enabled;
                final p $icon;
                final p $label;
                final boolean $selected;

                {
                    this.$colors = q10;
                    this.$selected = z;
                    this.$enabled = z1;
                    this.$label = p0;
                    this.$alwaysShowLabel = z2;
                    this.$icon = p1;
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
                    a2 a20 = e0.animateColorAsState-euL9pac(this.$colors.iconColor-WaAFU9c$material3_release(this.$selected, this.$enabled), androidx.compose.animation.core.f.tween$default(100, 0, null, 6, null), null, null, o0, 0x30, 12);
                    w w0 = this.$label == null || !this.$alwaysShowLabel && !this.$selected ? w.Companion : androidx.compose.ui.semantics.q.clearAndSetSemantics(w.Companion, androidx.compose.material3.NavigationBarKt.NavigationBarItem.styledIcon.1.1.INSTANCE);
                    p p0 = this.$icon;
                    n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                    int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                    F f0 = ((s)o0).getCurrentCompositionLocalMap();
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
                    o o1 = Updater.constructor-impl(((s)o0));
                    p p1 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                        z.w(v1, ((s)o1), v1, p1);
                    }
                    Updater.set-impl(((s)o1), w1, f1.getSetModifier());
                    CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(b0.box-impl(androidx.compose.material3.NavigationBarKt.NavigationBarItem.styledIcon.1.invoke$lambda$0(a20))), p0, ((s)o0), a1.$stable);
                    ((s)o0).endNode();

                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    final class androidx.compose.material3.NavigationBarKt.NavigationBarItem.styledIcon.1.1 extends Lambda implements l {
                        public static final androidx.compose.material3.NavigationBarKt.NavigationBarItem.styledIcon.1.1 INSTANCE;

                        static {
                            androidx.compose.material3.NavigationBarKt.NavigationBarItem.styledIcon.1.1.INSTANCE = new androidx.compose.material3.NavigationBarKt.NavigationBarItem.styledIcon.1.1();
                        }

                        public androidx.compose.material3.NavigationBarKt.NavigationBarItem.styledIcon.1.1() {
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((androidx.compose.ui.semantics.w)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.semantics.w w0) {
                        }
                    }

                }

                private static final long invoke$lambda$0(a2 a20) {
                    return ((b0)a20.getValue()).unbox-impl();
                }
            }, s0, 54);
            s0.startReplaceGroup(-103209106);
            if(p3 == null) {
                p4 = null;
                a2 = null;
            }
            else {
                p4 = p3;
                a2 = b.rememberComposableLambda(0x620C84C8, true, new p(q12, z, z3, p3) {
                    final q1 $colors;
                    final boolean $enabled;
                    final p $label;
                    final boolean $selected;

                    {
                        this.$colors = q10;
                        this.$selected = z;
                        this.$enabled = z1;
                        this.$label = p0;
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
                        k0 k00 = a3.getValue(E.INSTANCE.getLabelTextFont(), o0, 6);
                        ProvideContentColorTextStyleKt.ProvideContentColorTextStyle-3J-VO9M(androidx.compose.material3.NavigationBarKt.NavigationBarItem.styledLabel.1.1.invoke$lambda$0(e0.animateColorAsState-euL9pac(this.$colors.textColor-WaAFU9c$material3_release(this.$selected, this.$enabled), androidx.compose.animation.core.f.tween$default(100, 0, null, 6, null), null, null, o0, 0x30, 12)), k00, this.$label, o0, 0);
                    }

                    private static final long invoke$lambda$0(a2 a20) {
                        return ((b0)a20.getValue()).unbox-impl();
                    }
                }, s0, 54);
            }
            s0.endReplaceGroup();
            Object object1 = s0.rememberedValue();
            androidx.compose.runtime.n n0 = o.Companion;
            if(object1 == n0.getEmpty()) {
                object1 = D1.mutableIntStateOf(0);
                s0.updateRememberedValue(object1);
            }
            w w3 = X0.weight$default(x00, SizeKt.defaultMinSize-VpY3zN4$default(SelectableKt.selectable-O2vRcR0(w2, z, o5, null, z3, androidx.compose.ui.semantics.l.box-impl(androidx.compose.ui.semantics.l.Companion.getTab-o7Vup1c()), a0), 0.0f, NavigationBarKt.a, 1, null), 1.0f, false, 2, null);
            Object object2 = s0.rememberedValue();
            if(object2 == n0.getEmpty()) {
                object2 = new l(((A0)object1)) {
                    final A0 $itemWidth$delegate;

                    {
                        this.$itemWidth$delegate = a00;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke-ozmzZPI(((g0.A)object0).unbox-impl());
                        return L.INSTANCE;
                    }

                    public final void invoke-ozmzZPI(long v) {
                        NavigationBarKt.access$NavigationBarItem$lambda$4(this.$itemWidth$delegate, g0.A.getWidth-impl(v));
                    }
                };
                s0.updateRememberedValue(object2);
            }
            w w4 = F0.onSizeChanged(w3, ((l)object2));
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), true);
            int v3 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w5 = n.materializeModifier(s0, w4);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a3 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a3);
            }
            else {
                s0.useNode();
            }
            p p5 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting()) {
                z7 = z6;
                z.w(v3, s0, v3, p5);
            }
            else {
                z7 = z6;
                if(!A.areEqual(s0.rememberedValue(), v3)) {
                    z.w(v3, s0, v3, p5);
                }
            }
            Updater.set-impl(s0, w5, f1.getSetModifier());
            a2 a20 = AnimateAsStateKt.animateFloatAsState((z ? 1.0f : 0.0f), androidx.compose.animation.core.f.tween$default(100, 0, null, 6, null), 0.0f, null, null, s0, 0x30, 28);
            e e0 = (e)s0.consume(CompositionLocalsKt.getLocalDensity());
            int v4 = e0.roundToPx-0680j_4(E.INSTANCE.getActiveIndicatorWidth-D9Ej5fM());
            long v5 = O.j.Offset(((float)(((A0)object1).getIntValue() - v4)) / 2.0f, e0.toPx-0680j_4(NavigationBarKt.f));
            boolean z8 = s0.changed(o5);
            boolean z9 = s0.changed(v5);
            Object object3 = s0.rememberedValue();
            if((z8 | z9) != 0 || object3 == n0.getEmpty()) {
                object3 = new G(o5, v5, null);
                s0.updateRememberedValue(object3);
            }
            androidx.compose.runtime.internal.a a4 = b.rememberComposableLambda(0x293AFA35, true, new p(((G)object3)) {
                final G $offsetInteractionSource;

                {
                    this.$offsetInteractionSource = g0;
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
                    w w0 = androidx.compose.ui.draw.f.clip(P.layoutId(w.Companion, "indicatorRipple"), f2.getValue(E.INSTANCE.getActiveIndicatorShape(), o0, 6));
                    U u0 = N1.rippleOrFallbackImplementation-9IZ8Weo(false, 0.0f, 0L, o0, 0, 7);
                    BoxKt.Box(IndicationKt.indication(w0, this.$offsetInteractionSource, u0), o0, 0);
                }
            }, s0, 54);
            androidx.compose.runtime.internal.a a5 = b.rememberComposableLambda(0xE3B8D205, true, new p(a20, q12) {
                final a2 $animationProgress;
                final q1 $colors;

                {
                    this.$animationProgress = a20;
                    this.$colors = q10;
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
                    w w0 = P.layoutId(w.Companion, "indicator");
                    boolean z = ((s)o0).changed(this.$animationProgress);
                    a2 a20 = this.$animationProgress;
                    Object object0 = ((s)o0).rememberedValue();
                    if(z || object0 == o.Companion.getEmpty()) {
                        object0 = new l() {
                            final a2 $animationProgress;

                            {
                                this.$animationProgress = a20;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((x0)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(x0 x00) {
                                ((androidx.compose.ui.graphics.q1)x00).setAlpha(((Number)this.$animationProgress.getValue()).floatValue());
                            }
                        };
                        ((s)o0).updateRememberedValue(object0);
                    }
                    BoxKt.Box(BackgroundKt.background-bw27NRU(w0.graphicsLayer(w0, ((l)object0)), this.$colors.getIndicatorColor-0d7_KjU$material3_release(), f2.getValue(E.INSTANCE.getActiveIndicatorShape(), ((s)o0), 6)), ((s)o0), 0);
                }
            }, s0, 54);
            boolean z10 = s0.changed(a20);
            Object object4 = s0.rememberedValue();
            if(z10 || object4 == n0.getEmpty()) {
                object4 = new a(a20) {
                    final a2 $animationProgress;

                    {
                        this.$animationProgress = a20;
                        super(0);
                    }

                    public final Float invoke() {
                        return (Float)this.$animationProgress.getValue();
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                };
                s0.updateRememberedValue(object4);
            }
            NavigationBarKt.a(a4, a5, a1, a2, z7, ((a)object4), s0, v2 >> 9 & 0xE000 | 438);
            s0.endNode();
            z4 = z7;
            q11 = q12;
            o3 = o4;
            p2 = p4;
            w1 = w2;
            z5 = z3;
        }
        else {
            ((s)o2).skipToGroupEnd();
            p2 = p1;
            z4 = z2;
            q11 = q10;
            w1 = w0;
            z5 = z3;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(x00, z, a0, p0, w1, z5, p2, z4, q11, o3, v, v1) {
                final int $$changed;
                final int $$default;
                final boolean $alwaysShowLabel;
                final q1 $colors;
                final boolean $enabled;
                final p $icon;
                final androidx.compose.foundation.interaction.o $interactionSource;
                final p $label;
                final w $modifier;
                final a $onClick;
                final boolean $selected;
                final X0 $this_NavigationBarItem;

                {
                    this.$this_NavigationBarItem = x00;
                    this.$selected = z;
                    this.$onClick = a0;
                    this.$icon = p0;
                    this.$modifier = w0;
                    this.$enabled = z1;
                    this.$label = p1;
                    this.$alwaysShowLabel = z2;
                    this.$colors = q10;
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
                    NavigationBarKt.NavigationBarItem(this.$this_NavigationBarItem, this.$selected, this.$onClick, this.$icon, this.$modifier, this.$enabled, this.$label, this.$alwaysShowLabel, this.$colors, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void a(p p0, p p1, p p2, p p3, boolean z, a a0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xAAF08CD2);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(p0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(p1) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(p2) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changedInstance(p3) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o1).changed(z) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20000 : 0x10000);
        }
        if((74899 & v1) != 74898 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            Object object0 = s0.rememberedValue();
            if((((0x70000 & v1) == 0x20000 ? 1 : 0) | ((v1 & 0x1C00) == 0x800 ? 1 : 0) | ((0xE000 & v1) == 0x4000 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new s1(a0, p3, z);
                s0.updateRememberedValue(object0);
            }
            androidx.compose.ui.t t0 = w.Companion;
            int v2 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w0 = n.materializeModifier(s0, t0);
            f f1 = androidx.compose.ui.node.g.Companion;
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
            p p4 = z.e(f1, s0, ((n0)object0), s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                z.w(v2, s0, v2, p4);
            }
            Updater.set-impl(s0, w0, f1.getSetModifier());
            p0.invoke(s0, ((int)(v1 & 14)));
            p1.invoke(s0, ((int)(v1 >> 3 & 14)));
            w w1 = P.layoutId(t0, "icon");
            d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v3 = k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(s0, w1);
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
            p p5 = z.e(f1, s0, n00, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p5);
            }
            Updater.set-impl(s0, w2, f1.getSetModifier());
            p2.invoke(s0, ((int)(v1 >> 6 & 14)));
            s0.endNode();
            s0.startReplaceGroup(0x40CD5423);
            if(p3 != null) {
                w w3 = P.layoutId(t0, "label");
                Object object1 = s0.rememberedValue();
                if((((0xE000 & v1) == 0x4000 ? 1 : 0) | ((0x70000 & v1) == 0x20000 ? 1 : 0)) != 0 || object1 == o.Companion.getEmpty()) {
                    object1 = new NavigationBarKt.NavigationBarItemLayout.1.2.1(z, a0);
                    s0.updateRememberedValue(object1);
                }
                w w4 = PaddingKt.padding-VpY3zN4$default(w0.graphicsLayer(w3, ((l)object1)), NavigationBarKt.b / 2.0f, 0.0f, 2, null);
                n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                int v4 = k.getCurrentCompositeKeyHash(s0, 0);
                F f3 = s0.getCurrentCompositionLocalMap();
                w w5 = n.materializeModifier(s0, w4);
                a a3 = f1.getConstructor();
                if(s0.getApplier() == null) {
                    k.invalidApplier();
                }
                s0.startReusableNode();
                if(s0.getInserting()) {
                    s0.createNode(a3);
                }
                else {
                    s0.useNode();
                }
                p p6 = z.e(f1, s0, n01, s0, f3);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                    z.w(v4, s0, v4, p6);
                }
                Updater.set-impl(s0, w5, f1.getSetModifier());
                j0.x(v1 >> 9 & 14, p3, s0);
            }
            boolean z1 = !z.B(s0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new NavigationBarKt.NavigationBarItemLayout.3(p0, p1, p2, p3, z, a0, v));
        }
    }

    public static final void access$NavigationBarItem$lambda$4(A0 a00, int v) {
        a00.setIntValue(v);
    }

    public static final void access$NavigationBarItemLayout(p p0, p p1, p p2, p p3, boolean z, a a0, o o0, int v) {
        NavigationBarKt.a(p0, p1, p2, p3, z, a0, o0, v);
    }

    public static final float access$getNavigationBarHeight$p() {
        return NavigationBarKt.a;
    }

    public static final o0 access$placeIcon-X9ElhV4(q0 q00, N0 n00, N0 n01, N0 n02, long v) {
        int v1 = c.getMaxWidth-impl(v);
        int v2 = g0.d.constrainHeight-K40F9xA(v, q00.roundToPx-0680j_4(NavigationBarKt.a));
        return q0.layout$default(q00, v1, v2, null, new NavigationBarKt.placeIcon.1(n02, n00, j0.C(n00, v1, 2), j0.g(n00, v2, 2), n01, j0.C(n01, v1, 2), j0.g(n01, v2, 2), v1, v2), 4, null);
    }

    public static final o0 access$placeLabelAndIcon-zUg2_y0(q0 q00, N0 n00, N0 n01, N0 n02, N0 n03, long v, boolean z, float f) {
        float f1 = q00.toPx-0680j_4(NavigationBarKt.e);
        float f2 = q00.toPx-0680j_4(NavigationBarKt.c) + (f1 + ((float)n01.getHeight())) + ((float)n00.getHeight());
        float f3 = B.coerceAtLeast((((float)c.getMinHeight-impl(v)) - f2) / 2.0f, q00.toPx-0680j_4(NavigationBarKt.e));
        float f4 = f3 * 2.0f + f2;
        float f5 = q00.toPx-0680j_4(NavigationBarKt.e);
        float f6 = q00.toPx-0680j_4(NavigationBarKt.c);
        int v1 = c.getMaxWidth-impl(v);
        int v2 = j0.C(n00, v1, 2);
        int v3 = j0.C(n01, v1, 2);
        int v4 = j0.C(n02, v1, 2);
        float f7 = q00.toPx-0680j_4(NavigationBarKt.e);
        return q0.layout$default(q00, v1, W7.d.roundToInt(f4), null, new NavigationBarKt.placeLabelAndIcon.1(n03, z, f, n00, v2, f6 + (f5 + (((float)n01.getHeight()) + f3)), (1.0f - f) * ((z ? f3 : (f4 - ((float)n01.getHeight())) / 2.0f) - f3), n01, v3, f3, n02, v4, f3 - f7, v1, q00), 4, null);
    }

    public static final float getIndicatorVerticalPadding() {
        return NavigationBarKt.e;
    }

    public static final float getNavigationBarIndicatorToLabelPadding() {
        return NavigationBarKt.c;
    }

    public static final float getNavigationBarItemHorizontalPadding() {
        return NavigationBarKt.b;
    }
}

