package androidx.compose.material3;

import G.G;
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
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.i1;
import androidx.compose.foundation.layout.p1;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.runtime.CompositionLocalKt;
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
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.P;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.t;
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

public abstract class NavigationRailKt {
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final float f;
    public static final float g;
    public static final float h;

    static {
        NavigationRailKt.a = 4.0f;
        NavigationRailKt.b = 8.0f;
        NavigationRailKt.c = G.INSTANCE.getContainerWidth-D9Ej5fM();
        NavigationRailKt.d = G.INSTANCE.getNoLabelActiveIndicatorHeight-D9Ej5fM();
        NavigationRailKt.e = 4.0f;
        NavigationRailKt.f = j.constructor-impl(j.constructor-impl(G.INSTANCE.getActiveIndicatorWidth-D9Ej5fM() - G.INSTANCE.getIconSize-D9Ej5fM()) / 2.0f);
        NavigationRailKt.g = j.constructor-impl(j.constructor-impl(G.INSTANCE.getActiveIndicatorHeight-D9Ej5fM() - G.INSTANCE.getIconSize-D9Ej5fM()) / 2.0f);
        NavigationRailKt.h = j.constructor-impl(j.constructor-impl(G.INSTANCE.getNoLabelActiveIndicatorHeight-D9Ej5fM() - G.INSTANCE.getIconSize-D9Ej5fM()) / 2.0f);
    }

    public static final void NavigationRail-qi6gXK8(w w0, long v, long v1, q q0, p1 p10, q q1, o o0, int v2, int v3) {
        w w1;
        w w2;
        int v9;
        p1 p11;
        q q2;
        int v8;
        long v7;
        int v6;
        long v5;
        int v4;
        o o1 = ((s)o0).startRestartGroup(0x710F848);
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
            q2 = q0;
        }
        else if((v2 & 0xC00) == 0) {
            q2 = q0;
            v4 |= (((s)o1).changedInstance(q2) ? 0x800 : 0x400);
        }
        else {
            q2 = q0;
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
            v4 |= (((s)o1).changedInstance(q1) ? 0x20000 : 0x10000);
        }
        if((74899 & v4) != 74898 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v3 & 1) == 0 ? w0 : w.Companion;
                if((v3 & 2) != 0) {
                    v5 = z1.INSTANCE.getContainerColor(((s)o1), 6);
                    v4 &= 0xFFFFFF8F;
                }
                if((v3 & 4) != 0) {
                    v7 = I.contentColorFor-ek8zF_U(v5, ((s)o1), v4 >> 3 & 14);
                    v4 &= -897;
                }
                if((v3 & 8) != 0) {
                    q2 = null;
                }
                if((v3 & 16) != 0) {
                    v4 &= 0xFFFF1FFF;
                    p11 = z1.INSTANCE.getWindowInsets(((s)o1), 6);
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
            SurfaceKt.Surface-T9BRK9s(w2, null, v5, v7, 0.0f, 0.0f, null, b.rememberComposableLambda(0x83442FA3, true, new p(p11, q2, q1) {
                final q $content;
                final q $header;
                final p1 $windowInsets;

                {
                    this.$windowInsets = p10;
                    this.$header = q0;
                    this.$content = q1;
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
                    t t0 = w.Companion;
                    w w0 = SelectableGroupKt.selectableGroup(PaddingKt.padding-VpY3zN4$default(SizeKt.widthIn-VpY3zN4$default(WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxHeight$default(t0, 0.0f, 1, null), this.$windowInsets), G.INSTANCE.getContainerWidth-D9Ej5fM(), 0.0f, 2, null), 0.0f, NavigationRailKt.getNavigationRailVerticalPadding(), 1, null));
                    androidx.compose.foundation.layout.t t1 = Arrangement.INSTANCE.spacedBy-0680j_4(NavigationRailKt.getNavigationRailVerticalPadding());
                    q q0 = this.$header;
                    q q1 = this.$content;
                    n0 n00 = F.columnMeasurePolicy(t1, g.Companion.getCenterHorizontally(), o0, 54);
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
                    o o1 = Updater.constructor-impl(((s)o0));
                    p p0 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                        z.w(v1, ((s)o1), v1, p0);
                    }
                    Updater.set-impl(((s)o1), w1, f1.getSetModifier());
                    H h0 = H.INSTANCE;
                    ((s)o0).startReplaceGroup(0x2B15BF48);
                    if(q0 != null) {
                        q0.invoke(h0, ((s)o0), 6);
                        i1.Spacer(SizeKt.height-3ABfNKs(t0, NavigationRailKt.access$getNavigationRailHeaderPadding$p()), ((s)o0), 6);
                    }
                    ((s)o0).endReplaceGroup();
                    q1.invoke(h0, ((s)o0), 6);
                    ((s)o0).endNode();
                }
            }, ((s)o1), 54), ((s)o1), v4 & 14 | 0xC00000 | v4 << 3 & 0x380 | v4 << 3 & 0x1C00, 0x72);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, v5, v7, q2, p11, q1, v2, v3) {
                final int $$changed;
                final int $$default;
                final long $containerColor;
                final q $content;
                final long $contentColor;
                final q $header;
                final w $modifier;
                final p1 $windowInsets;

                {
                    this.$modifier = w0;
                    this.$containerColor = v;
                    this.$contentColor = v1;
                    this.$header = q0;
                    this.$windowInsets = p10;
                    this.$content = q1;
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
                    NavigationRailKt.NavigationRail-qi6gXK8(this.$modifier, this.$containerColor, this.$contentColor, this.$header, this.$windowInsets, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void NavigationRailItem(boolean z, a a0, p p0, w w0, boolean z1, p p1, boolean z2, A1 a10, androidx.compose.foundation.interaction.o o0, o o1, int v, int v1) {
        androidx.compose.foundation.interaction.o o3;
        p p3;
        boolean z5;
        w w1;
        A1 a11;
        boolean z4;
        w1 w10;
        boolean z7;
        androidx.compose.foundation.interaction.o o5;
        androidx.compose.foundation.interaction.o o4;
        w w2;
        int v3;
        boolean z6;
        p p2;
        boolean z3;
        int v2;
        o o2 = ((s)o1).startRestartGroup(-1533971045);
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
            v2 |= (((s)o2).changedInstance(a0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o2).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o2).changed(w0) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            z3 = z1;
        }
        else if((v & 0x6000) == 0) {
            z3 = z1;
            v2 |= (((s)o2).changed(z3) ? 0x4000 : 0x2000);
        }
        else {
            z3 = z1;
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
            p2 = p1;
        }
        else if((0x30000 & v) == 0) {
            p2 = p1;
            v2 |= (((s)o2).changedInstance(p2) ? 0x20000 : 0x10000);
        }
        else {
            p2 = p1;
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o2).changed(z2) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v2 |= ((v1 & 0x80) != 0 || !((s)o2).changed(a10) ? 0x400000 : 0x800000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v2) != 0x2492492 || !((s)o2).getSkipping()) {
            s s0 = (s)o2;
            s0.startDefaults();
            if((v & 1) == 0 || s0.getDefaultsInvalid()) {
                w2 = (v1 & 8) == 0 ? w0 : w.Companion;
                if((v1 & 16) != 0) {
                    z3 = true;
                }
                if((v1 & 0x20) != 0) {
                    p2 = null;
                }
                z6 = (v1 & 0x40) == 0 ? z2 : true;
                if((v1 & 0x80) == 0) {
                    a11 = a10;
                }
                else {
                    a11 = B1.INSTANCE.colors(s0, 6);
                    v2 &= 0xFE3FFFFF;
                }
                if((v1 & 0x100) == 0) {
                    v3 = v2;
                    o4 = o0;
                }
                else {
                    v3 = v2;
                    o4 = null;
                }
            }
            else {
                s0.skipToGroupEnd();
                if((v1 & 0x80) != 0) {
                    v2 &= 0xFE3FFFFF;
                }
                z6 = z2;
                a11 = a10;
                v3 = v2;
                w2 = w0;
                o4 = o0;
            }
            s0.endDefaults();
            s0.startReplaceGroup(-782588008);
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
            androidx.compose.runtime.internal.a a1 = b.rememberComposableLambda(0xC300CDB5, true, new p(a11, z, z3, p2, z6, p0) {
                final boolean $alwaysShowLabel;
                final A1 $colors;
                final boolean $enabled;
                final p $icon;
                final p $label;
                final boolean $selected;

                {
                    this.$colors = a10;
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
                    a2 a20 = e0.animateColorAsState-euL9pac(this.$colors.iconColor-WaAFU9c$material3_release(this.$selected, this.$enabled), androidx.compose.animation.core.f.tween$default(150, 0, null, 6, null), null, null, o0, 0x30, 12);
                    w w0 = this.$label == null || !this.$alwaysShowLabel && !this.$selected ? w.Companion : androidx.compose.ui.semantics.q.clearAndSetSemantics(w.Companion, androidx.compose.material3.NavigationRailKt.NavigationRailItem.styledIcon.1.1.INSTANCE);
                    p p0 = this.$icon;
                    n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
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
                    o o1 = Updater.constructor-impl(((s)o0));
                    p p1 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                        z.w(v1, ((s)o1), v1, p1);
                    }
                    Updater.set-impl(((s)o1), w1, f1.getSetModifier());
                    CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(b0.box-impl(androidx.compose.material3.NavigationRailKt.NavigationRailItem.styledIcon.1.invoke$lambda$0(a20))), p0, ((s)o0), a1.$stable);
                    ((s)o0).endNode();

                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    final class androidx.compose.material3.NavigationRailKt.NavigationRailItem.styledIcon.1.1 extends Lambda implements l {
                        public static final androidx.compose.material3.NavigationRailKt.NavigationRailItem.styledIcon.1.1 INSTANCE;

                        static {
                            androidx.compose.material3.NavigationRailKt.NavigationRailItem.styledIcon.1.1.INSTANCE = new androidx.compose.material3.NavigationRailKt.NavigationRailItem.styledIcon.1.1();
                        }

                        public androidx.compose.material3.NavigationRailKt.NavigationRailItem.styledIcon.1.1() {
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
            s0.startReplaceGroup(0xD15B0DBC);
            androidx.compose.runtime.internal.a a2 = p2 == null ? null : b.rememberComposableLambda(0xF9B9B6A1, true, new p(a11, z, z3, p2) {
                final A1 $colors;
                final boolean $enabled;
                final p $label;
                final boolean $selected;

                {
                    this.$colors = a10;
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
                    k0 k00 = a3.getValue(G.INSTANCE.getLabelTextFont(), o0, 6);
                    ProvideContentColorTextStyleKt.ProvideContentColorTextStyle-3J-VO9M(androidx.compose.material3.NavigationRailKt.NavigationRailItem.styledLabel.1.1.invoke$lambda$0(e0.animateColorAsState-euL9pac(this.$colors.textColor-WaAFU9c$material3_release(this.$selected, this.$enabled), androidx.compose.animation.core.f.tween$default(150, 0, null, 6, null), null, null, o0, 0x30, 12)), k00, this.$label, o0, 0);
                }

                private static final long invoke$lambda$0(a2 a20) {
                    return ((b0)a20.getValue()).unbox-impl();
                }
            }, s0, 54);
            s0.endReplaceGroup();
            w w3 = SizeKt.defaultMinSize-VpY3zN4$default(SelectableKt.selectable-O2vRcR0(w2, z, o5, null, z3, androidx.compose.ui.semantics.l.box-impl(androidx.compose.ui.semantics.l.Companion.getTab-o7Vup1c()), a0), 0.0f, NavigationRailKt.d, 1, null);
            float f = NavigationRailKt.c;
            w w4 = SizeKt.widthIn-VpY3zN4$default(w3, f, 0.0f, 2, null);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), true);
            int v4 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f1 = s0.getCurrentCompositionLocalMap();
            w w5 = n.materializeModifier(s0, w4);
            f f2 = androidx.compose.ui.node.g.Companion;
            a a3 = f2.getConstructor();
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
            p p4 = z.e(f2, s0, n00, s0, f1);
            if(s0.getInserting()) {
                z7 = z6;
                z.w(v4, s0, v4, p4);
            }
            else {
                z7 = z6;
                if(!A.areEqual(s0.rememberedValue(), v4)) {
                    z.w(v4, s0, v4, p4);
                }
            }
            Updater.set-impl(s0, w5, f2.getSetModifier());
            a2 a20 = AnimateAsStateKt.animateFloatAsState((z ? 1.0f : 0.0f), androidx.compose.animation.core.f.tween$default(150, 0, null, 6, null), 0.0f, null, null, s0, 0x30, 28);
            e e0 = (e)s0.consume(CompositionLocalsKt.getLocalDensity());
            int v5 = e0.roundToPx-0680j_4(f);
            G g0 = G.INSTANCE;
            long v6 = O.j.Offset(((float)(v5 - e0.roundToPx-0680j_4(g0.getActiveIndicatorWidth-D9Ej5fM()))) / 2.0f, 0.0f);
            boolean z8 = s0.changed(o5);
            boolean z9 = s0.changed(v6);
            Object object1 = s0.rememberedValue();
            if((z8 | z9) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new androidx.compose.material3.internal.G(o5, v6, null);
                s0.updateRememberedValue(object1);
            }
            if(p2 == null) {
                s0.startReplaceGroup(0x22E43011);
                w10 = f2.getValue(g0.getNoLabelActiveIndicatorShape(), s0, 6);
            }
            else {
                s0.startReplaceGroup(585295320);
                w10 = f2.getValue(g0.getActiveIndicatorShape(), s0, 6);
            }
            s0.endReplaceGroup();
            androidx.compose.runtime.internal.a a4 = b.rememberComposableLambda(0xC9401CE, true, new p(w10, ((androidx.compose.material3.internal.G)object1)) {
                final w1 $indicatorShape;
                final androidx.compose.material3.internal.G $offsetInteractionSource;

                {
                    this.$indicatorShape = w10;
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
                    w w0 = androidx.compose.ui.draw.f.clip(P.layoutId(w.Companion, "indicatorRipple"), this.$indicatorShape);
                    U u0 = N1.rippleOrFallbackImplementation-9IZ8Weo(false, 0.0f, 0L, o0, 0, 7);
                    BoxKt.Box(IndicationKt.indication(w0, this.$offsetInteractionSource, u0), o0, 0);
                }
            }, s0, 54);
            androidx.compose.runtime.internal.a a5 = b.rememberComposableLambda(0x9103F59E, true, new p(a20, a11, w10) {
                final a2 $animationProgress;
                final A1 $colors;
                final w1 $indicatorShape;

                {
                    this.$animationProgress = a20;
                    this.$colors = a10;
                    this.$indicatorShape = w10;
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
                                ((q1)x00).setAlpha(((Number)this.$animationProgress.getValue()).floatValue());
                            }
                        };
                        ((s)o0).updateRememberedValue(object0);
                    }
                    BoxKt.Box(BackgroundKt.background-bw27NRU(w0.graphicsLayer(w0, ((l)object0)), this.$colors.getIndicatorColor-0d7_KjU$material3_release(), this.$indicatorShape), ((s)o0), 0);
                }
            }, s0, 54);
            boolean z10 = s0.changed(a20);
            Object object2 = s0.rememberedValue();
            if(z10 || object2 == o.Companion.getEmpty()) {
                object2 = new a(a20) {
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
                s0.updateRememberedValue(object2);
            }
            NavigationRailKt.a(a4, a5, a1, a2, z7, ((a)object2), s0, 0xE000 & v3 >> 6 | 438);
            s0.endNode();
            w1 = w2;
            z5 = z3;
            z4 = z7;
            p3 = p2;
            o3 = o4;
        }
        else {
            ((s)o2).skipToGroupEnd();
            z4 = z2;
            a11 = a10;
            w1 = w0;
            z5 = z3;
            p3 = p2;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, a0, p0, w1, z5, p3, z4, a11, o3, v, v1) {
                final int $$changed;
                final int $$default;
                final boolean $alwaysShowLabel;
                final A1 $colors;
                final boolean $enabled;
                final p $icon;
                final androidx.compose.foundation.interaction.o $interactionSource;
                final p $label;
                final w $modifier;
                final a $onClick;
                final boolean $selected;

                {
                    this.$selected = z;
                    this.$onClick = a0;
                    this.$icon = p0;
                    this.$modifier = w0;
                    this.$enabled = z1;
                    this.$label = p1;
                    this.$alwaysShowLabel = z2;
                    this.$colors = a10;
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
                    NavigationRailKt.NavigationRailItem(this.$selected, this.$onClick, this.$icon, this.$modifier, this.$enabled, this.$label, this.$alwaysShowLabel, this.$colors, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void a(p p0, p p1, p p2, p p3, boolean z, a a0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x594FC274);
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
            if((((v1 & 0x1C00) == 0x800 ? 1 : 0) | ((0x70000 & v1) == 0x20000 ? 1 : 0) | ((0xE000 & v1) == 0x4000 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new C1(a0, p3, z);
                s0.updateRememberedValue(object0);
            }
            t t0 = w.Companion;
            int v2 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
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
            androidx.compose.runtime.F f2 = s0.getCurrentCompositionLocalMap();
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
            s0.startReplaceGroup(0x7FE0386D);
            if(p3 != null) {
                w w3 = P.layoutId(t0, "label");
                Object object1 = s0.rememberedValue();
                if((((0xE000 & v1) == 0x4000 ? 1 : 0) | ((0x70000 & v1) == 0x20000 ? 1 : 0)) != 0 || object1 == o.Companion.getEmpty()) {
                    object1 = new NavigationRailKt.NavigationRailItemLayout.1.2.1(z, a0);
                    s0.updateRememberedValue(object1);
                }
                w w4 = w0.graphicsLayer(w3, ((l)object1));
                n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                int v4 = k.getCurrentCompositeKeyHash(s0, 0);
                androidx.compose.runtime.F f3 = s0.getCurrentCompositionLocalMap();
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
            ((RecomposeScopeImpl)u10).updateScope(new NavigationRailKt.NavigationRailItemLayout.3(p0, p1, p2, p3, z, a0, v));
        }
    }

    public static final void access$NavigationRailItemLayout(p p0, p p1, p p2, p p3, boolean z, a a0, o o0, int v) {
        NavigationRailKt.a(p0, p1, p2, p3, z, a0, o0, v);
    }

    public static final float access$getIndicatorHorizontalPadding$p() {
        return NavigationRailKt.f;
    }

    public static final float access$getIndicatorVerticalPaddingNoLabel$p() {
        return NavigationRailKt.h;
    }

    public static final float access$getIndicatorVerticalPaddingWithLabel$p() {
        return NavigationRailKt.g;
    }

    public static final float access$getNavigationRailHeaderPadding$p() {
        return NavigationRailKt.b;
    }

    public static final o0 access$placeIcon-X9ElhV4(q0 q00, N0 n00, N0 n01, N0 n02, long v) {
        int v1 = g0.d.constrainWidth-K40F9xA(v, Math.max(n00.getWidth(), Math.max(n01.getWidth(), (n02 == null ? 0 : n02.getWidth()))));
        int v2 = g0.d.constrainHeight-K40F9xA(v, q00.roundToPx-0680j_4(NavigationRailKt.d));
        return q0.layout$default(q00, v1, v2, null, new NavigationRailKt.placeIcon.1(n02, n00, j0.C(n00, v1, 2), j0.g(n00, v2, 2), n01, j0.C(n01, v1, 2), j0.g(n01, v2, 2), v1, v2), 4, null);
    }

    public static final o0 access$placeLabelAndIcon-zUg2_y0(q0 q00, N0 n00, N0 n01, N0 n02, N0 n03, long v, boolean z, float f) {
        float f1 = q00.toPx-0680j_4(NavigationRailKt.g);
        float f2 = q00.toPx-0680j_4(NavigationRailKt.e) + (f1 + ((float)n01.getHeight())) + ((float)n00.getHeight());
        float f3 = B.coerceAtLeast((((float)c.getMinHeight-impl(v)) - f2) / 2.0f, q00.toPx-0680j_4(NavigationRailKt.g));
        float f4 = f3 * 2.0f + f2;
        float f5 = q00.toPx-0680j_4(NavigationRailKt.g);
        float f6 = q00.toPx-0680j_4(NavigationRailKt.e) + (f5 + (((float)n01.getHeight()) + f3));
        int v1 = g0.d.constrainWidth-K40F9xA(v, Math.max(n01.getWidth(), Math.max(n00.getWidth(), (n03 == null ? 0 : n03.getWidth()))));
        int v2 = j0.C(n00, v1, 2);
        int v3 = j0.C(n01, v1, 2);
        int v4 = j0.C(n02, v1, 2);
        float f7 = q00.toPx-0680j_4(NavigationRailKt.g);
        return q0.layout$default(q00, v1, W7.d.roundToInt(f4), null, new NavigationRailKt.placeLabelAndIcon.1(n03, z, f, n00, v2, f6, (1.0f - f) * ((z ? f3 : (f4 - ((float)n01.getHeight())) / 2.0f) - f3), n01, v3, f3, n02, v4, f3 - f7, v1, q00), 4, null);
    }

    public static final float getNavigationRailItemHeight() {
        return NavigationRailKt.d;
    }

    public static final float getNavigationRailItemVerticalPadding() {
        return NavigationRailKt.e;
    }

    public static final float getNavigationRailItemWidth() {
        return NavigationRailKt.c;
    }

    public static final float getNavigationRailVerticalPadding() {
        return NavigationRailKt.a;
    }
}

