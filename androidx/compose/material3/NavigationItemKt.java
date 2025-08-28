package androidx.compose.material3;

import O.j;
import U7.a;
import U7.l;
import U7.p;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.j0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.interaction.m;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.F0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.P;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.e;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public abstract class NavigationItemKt {
    public static final float a;
    public static final float b;
    public static final float c;

    static {
        NavigationItemKt.a = NavigationRailKt.getNavigationRailItemWidth();
        NavigationItemKt.b = NavigationRailKt.getNavigationRailItemHeight();
        NavigationItemKt.c = 12.0f;
    }

    public static final void NavigationItem-SHbi2eg(boolean z, a a0, p p0, k0 k00, w1 w10, float f, float f1, float f2, float f3, float f4, float f5, androidx.compose.material3.w1 w11, w w0, boolean z1, p p1, p p2, int v, o o0, androidx.compose.runtime.o o1, int v1, int v2) {
        G g0;
        s s0;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0x20A982B4);
        int v3 = (v1 & 6) == 0 ? (((s)o2).changed(z) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v3 |= (((s)o2).changedInstance(a0) ? 0x20 : 16);
        }
        int v4 = 0x80;
        if((v1 & 0x180) == 0) {
            v3 |= (((s)o2).changedInstance(p0) ? 0x100 : 0x80);
        }
        int v5 = 0x400;
        if((v1 & 0xC00) == 0) {
            v3 |= (((s)o2).changed(k00) ? 0x800 : 0x400);
        }
        int v6 = 0x2000;
        if((v1 & 0x6000) == 0) {
            v3 |= (((s)o2).changed(w10) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x30000) == 0) {
            v3 |= (((s)o2).changed(f) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v3 |= (((s)o2).changed(f1) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v1) == 0) {
            v3 |= (((s)o2).changed(f2) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v1) == 0) {
            v3 |= (((s)o2).changed(f3) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v1) == 0) {
            v3 |= (((s)o2).changed(f4) ? 0x20000000 : 0x10000000);
        }
        int v7 = (v2 & 6) == 0 ? v2 | (((s)o2).changed(f5) ? 4 : 2) : v2;
        if((v2 & 0x30) == 0) {
            v7 |= (((s)o2).changed(w11) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            if(((s)o2).changed(w0)) {
                v4 = 0x100;
            }
            v7 |= v4;
        }
        if((v2 & 0xC00) == 0) {
            if(((s)o2).changed(z1)) {
                v5 = 0x800;
            }
            v7 |= v5;
        }
        if((v2 & 0x6000) == 0) {
            if(((s)o2).changedInstance(p1)) {
                v6 = 0x4000;
            }
            v7 |= v6;
        }
        if((0x30000 & v2) == 0) {
            v7 |= (((s)o2).changedInstance(p2) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v2) == 0) {
            v7 |= (((s)o2).changed(v) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v2) == 0) {
            v7 |= (((s)o2).changed(o0) ? 0x800000 : 0x400000);
        }
        if((306783379 & v3) != 306783378 || (0x492493 & v7) != 4793490 || !((s)o2).getSkipping()) {
            androidx.compose.runtime.internal.a a1 = b.rememberComposableLambda(0xFD5B955A, true, new p(w11, z, z1, p1, p0) {
                final androidx.compose.material3.w1 $colors;
                final boolean $enabled;
                final p $icon;
                final p $label;
                final boolean $selected;

                {
                    this.$colors = w10;
                    this.$selected = z;
                    this.$enabled = z1;
                    this.$label = p0;
                    this.$icon = p1;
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
                    long v1 = this.$colors.iconColor-WaAFU9c(this.$selected, this.$enabled);
                    w w0 = this.$label == null ? w.Companion : q.clearAndSetSemantics(w.Companion, androidx.compose.material3.NavigationItemKt.NavigationItem.styledIcon.1.1.INSTANCE);
                    p p0 = this.$icon;
                    n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                    int v2 = k.getCurrentCompositeKeyHash(o0, 0);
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
                    androidx.compose.runtime.o o1 = Updater.constructor-impl(((s)o0));
                    p p1 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v2)) {
                        z.w(v2, ((s)o1), v2, p1);
                    }
                    Updater.set-impl(((s)o1), w1, f1.getSetModifier());
                    CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(b0.box-impl(v1)), p0, ((s)o0), a1.$stable);
                    ((s)o0).endNode();

                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    final class androidx.compose.material3.NavigationItemKt.NavigationItem.styledIcon.1.1 extends Lambda implements l {
                        public static final androidx.compose.material3.NavigationItemKt.NavigationItem.styledIcon.1.1 INSTANCE;

                        static {
                            androidx.compose.material3.NavigationItemKt.NavigationItem.styledIcon.1.1.INSTANCE = new androidx.compose.material3.NavigationItemKt.NavigationItem.styledIcon.1.1();
                        }

                        public androidx.compose.material3.NavigationItemKt.NavigationItem.styledIcon.1.1() {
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
            }, o2, 54);
            ((s)o2).startReplaceGroup(0x988FDD70);
            if(p2 != null) {
                a1 = b.rememberComposableLambda(0x6D71F51B, true, new p(p2, a1) {
                    final p $badge;
                    final p $styledIcon;

                    {
                        this.$badge = p0;
                        this.$styledIcon = p1;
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
                        BadgeKt.BadgedBox(b.rememberComposableLambda(870803363, true, new U7.q() {
                            final p $badge;

                            {
                                this.$badge = p0;
                                super(3);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                this.invoke(((C)object0), ((androidx.compose.runtime.o)object1), ((Number)object2).intValue());
                                return L.INSTANCE;
                            }

                            public final void invoke(C c0, androidx.compose.runtime.o o0, int v) {
                                if((v & 17) == 16 && ((s)o0).getSkipping()) {
                                    ((s)o0).skipToGroupEnd();
                                    return;
                                }
                                boolean z = !z.A(this.$badge, o0, 0);
                            }
                        }, o0, 54), null, b.rememberComposableLambda(0xAE9B3E61, true, new U7.q() {
                            final p $styledIcon;

                            {
                                this.$styledIcon = p0;
                                super(3);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                this.invoke(((C)object0), ((androidx.compose.runtime.o)object1), ((Number)object2).intValue());
                                return L.INSTANCE;
                            }

                            public final void invoke(C c0, androidx.compose.runtime.o o0, int v) {
                                if((v & 17) == 16 && ((s)o0).getSkipping()) {
                                    ((s)o0).skipToGroupEnd();
                                    return;
                                }
                                boolean z = !z.A(this.$styledIcon, o0, 6);
                            }
                        }, o0, 54), o0, 390, 2);
                    }
                }, ((s)o2), 54);
            }
            ((s)o2).endReplaceGroup();
            ((s)o2).startReplaceGroup(0x988FF73C);
            androidx.compose.runtime.internal.a a2 = p1 == null ? null : b.rememberComposableLambda(-254668050, true, new p(w11, z, z1, k00, p1) {
                final androidx.compose.material3.w1 $colors;
                final boolean $enabled;
                final p $label;
                final k0 $labelTextStyle;
                final boolean $selected;

                {
                    this.$colors = w10;
                    this.$selected = z;
                    this.$enabled = z1;
                    this.$labelTextStyle = k00;
                    this.$label = p0;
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
                    ProvideContentColorTextStyleKt.ProvideContentColorTextStyle-3J-VO9M(this.$colors.textColor-WaAFU9c(this.$selected, this.$enabled), this.$labelTextStyle, this.$label, o0, 0);
                }
            }, ((s)o2), 54);
            ((s)o2).endReplaceGroup();
            Object object0 = ((s)o2).rememberedValue();
            androidx.compose.runtime.n n0 = androidx.compose.runtime.o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = D1.mutableIntStateOf(0);
                ((s)o2).updateRememberedValue(object0);
            }
            w w1 = SizeKt.defaultMinSize-VpY3zN4(SelectableKt.selectable-O2vRcR0(w0, z, o0, null, z1, androidx.compose.ui.semantics.l.box-impl(androidx.compose.ui.semantics.l.Companion.getTab-o7Vup1c()), a0), NavigationItemKt.a, NavigationItemKt.b);
            Object object1 = ((s)o2).rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = new l(((A0)object0)) {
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
                        NavigationItemKt.access$NavigationItem_SHbi2eg$lambda$3(this.$itemWidth$delegate, g0.A.getWidth-impl(v));
                    }
                };
                s0 = (s)o2;
                s0.updateRememberedValue(object1);
            }
            else {
                s0 = (s)o2;
            }
            w w2 = F0.onSizeChanged(w1, ((l)object1));
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), true);
            int v8 = k.getCurrentCompositeKeyHash(s0, 0);
            F f6 = s0.getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(s0, w2);
            f f7 = androidx.compose.ui.node.g.Companion;
            a a3 = f7.getConstructor();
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
            p p3 = z.e(f7, s0, n00, s0, f6);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v8)) {
                z.w(v8, s0, v8, p3);
            }
            Updater.set-impl(s0, w3, f7.getSetModifier());
            a2 a20 = AnimateAsStateKt.animateFloatAsState((z ? 1.0f : 0.0f), androidx.compose.animation.core.f.tween$default(100, 0, null, 6, null), 0.0f, null, null, s0, 0x30, 28);
            s0.startReplaceGroup(-1634400795);
            if(y1.equals-impl0(v, y1.Companion.getTop--xw1Ddg())) {
                e e0 = (e)s0.consume(CompositionLocalsKt.getLocalDensity());
                long v9 = j.Offset(((float)(((A0)object0).getIntValue() - e0.roundToPx-0680j_4(f))) / 2.0f, e0.toPx-0680j_4(NavigationItemKt.c));
                boolean z2 = s0.changed(v9);
                Object object2 = s0.rememberedValue();
                if(((v7 & 0x1C00000) == 0x800000 | z2) != 0 || object2 == n0.getEmpty()) {
                    object2 = new G(o0, v9, null);
                    s0.updateRememberedValue(object2);
                }
                g0 = (G)object2;
            }
            else {
                g0 = null;
            }
            s0.endReplaceGroup();
            o o3 = g0 == null ? o0 : g0;
            long v10 = w11.getSelectedIndicatorColor-0d7_KjU();
            boolean z3 = s0.changed(a20);
            Object object3 = s0.rememberedValue();
            if(z3 || object3 == n0.getEmpty()) {
                object3 = new a(a20) {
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
                s0.updateRememberedValue(object3);
            }
            NavigationItemKt.a(o3, v10, w10, a1, v, a2, ((a)object3), f1, f2, f3, f4, f5, s0, v3 >> 6 & 0x380 | v7 >> 6 & 0xE000 | 0x1C00000 & v3 << 3 | 0xE000000 & v3 << 3 | v3 << 3 & 0x70000000, v3 >> 27 & 14 | v7 << 3 & 0x70);
            s0.endNode();
        }
        else {
            ((s)o2).skipToGroupEnd();
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, a0, p0, k00, w10, f, f1, f2, f3, f4, f5, w11, w0, z1, p1, p2, v, o0, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final p $badge;
                final androidx.compose.material3.w1 $colors;
                final boolean $enabled;
                final p $icon;
                final int $iconPosition;
                final float $indicatorHorizontalPadding;
                final w1 $indicatorShape;
                final float $indicatorToLabelVerticalPadding;
                final float $indicatorVerticalPadding;
                final float $indicatorWidth;
                final o $interactionSource;
                final p $label;
                final k0 $labelTextStyle;
                final w $modifier;
                final a $onClick;
                final boolean $selected;
                final float $startIconToLabelHorizontalPadding;
                final float $topIconItemVerticalPadding;

                {
                    this.$selected = z;
                    this.$onClick = a0;
                    this.$icon = p0;
                    this.$labelTextStyle = k00;
                    this.$indicatorShape = w10;
                    this.$indicatorWidth = f;
                    this.$indicatorHorizontalPadding = f1;
                    this.$indicatorVerticalPadding = f2;
                    this.$indicatorToLabelVerticalPadding = f3;
                    this.$startIconToLabelHorizontalPadding = f4;
                    this.$topIconItemVerticalPadding = f5;
                    this.$colors = w11;
                    this.$modifier = w0;
                    this.$enabled = z1;
                    this.$label = p1;
                    this.$badge = p2;
                    this.$iconPosition = v;
                    this.$interactionSource = o0;
                    this.$$changed = v1;
                    this.$$changed1 = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    NavigationItemKt.NavigationItem-SHbi2eg(this.$selected, this.$onClick, this.$icon, this.$labelTextStyle, this.$indicatorShape, this.$indicatorWidth, this.$indicatorHorizontalPadding, this.$indicatorVerticalPadding, this.$indicatorToLabelVerticalPadding, this.$startIconToLabelHorizontalPadding, this.$topIconItemVerticalPadding, this.$colors, this.$modifier, this.$enabled, this.$label, this.$badge, this.$iconPosition, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1));
                }
            });
        }
    }

    public static final void a(m m0, long v, w1 w10, p p0, int v1, p p1, a a0, float f, float f1, float f2, float f3, float f4, androidx.compose.runtime.o o0, int v2, int v3) {
        v2 v20;
        int v8;
        int v7;
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(0x68C42E79);
        int v4 = 2;
        int v5 = (v2 & 6) == 0 ? (((s)o1).changed(m0) ? 4 : 2) | v2 : v2;
        int v6 = 0x20;
        if((v2 & 0x30) == 0) {
            v5 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v5 |= (((s)o1).changed(w10) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            v5 |= (((s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v2 & 0x6000) == 0) {
            v5 |= (((s)o1).changed(v1) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v2) == 0) {
            v5 |= (((s)o1).changedInstance(p1) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v2) == 0) {
            v5 |= (((s)o1).changedInstance(a0) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v2) == 0) {
            v5 |= (((s)o1).changed(f) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v2) == 0) {
            v5 |= (((s)o1).changed(f1) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v2) == 0) {
            v5 |= (((s)o1).changed(f2) ? 0x20000000 : 0x10000000);
        }
        if((v3 & 6) == 0) {
            if(((s)o1).changed(f3)) {
                v4 = 4;
            }
            v7 = v3 | v4;
        }
        else {
            v7 = v3;
        }
        if((v3 & 0x30) == 0) {
            if(!((s)o1).changed(f4)) {
                v6 = 16;
            }
            v7 |= v6;
        }
        boolean z = true;
        if((306783379 & v5) != 306783378 || (v7 & 19) != 18 || !((s)o1).getSkipping()) {
            if(p1 != null && !y1.equals-impl0(v1, y1.Companion.getTop--xw1Ddg())) {
                v8 = v5;
                v20 = new v2(a0, f, f1, f3, null);
            }
            else {
                v8 = v5;
                v20 = new X2(p1 != null, a0, f, f1, f2, f4, null);
            }
            t t0 = w.Companion;
            int v9 = k.getCurrentCompositeKeyHash(o1, 0);
            s s0 = (s)o1;
            F f5 = s0.getCurrentCompositionLocalMap();
            w w0 = n.materializeModifier(s0, t0);
            f f6 = androidx.compose.ui.node.g.Companion;
            a a1 = f6.getConstructor();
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
            p p2 = z.e(f6, s0, v20, s0, f5);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v9)) {
                z.w(v9, s0, v9, p2);
            }
            Updater.set-impl(s0, w0, f6.getSetModifier());
            BoxKt.Box(IndicationKt.indication(androidx.compose.ui.draw.f.clip(P.layoutId(t0, "indicatorRipple"), w10), m0, N1.rippleOrFallbackImplementation-9IZ8Weo(false, 0.0f, 0L, s0, 0, 7)), s0, 0);
            w w1 = P.layoutId(t0, "indicator");
            if((v8 & 0x380000) != 0x100000) {
                z = false;
            }
            Object object0 = s0.rememberedValue();
            if(z || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object0 = new NavigationItemKt.NavigationItemLayout.1.1.1(a0);
                s0.updateRememberedValue(object0);
            }
            BoxKt.Box(BackgroundKt.background-bw27NRU(w0.graphicsLayer(w1, ((l)object0)), v, w10), s0, 0);
            w w2 = P.layoutId(t0, "icon");
            d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v10 = k.getCurrentCompositeKeyHash(s0, 0);
            F f7 = s0.getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(s0, w2);
            a a2 = f6.getConstructor();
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
            p p3 = z.e(f6, s0, n00, s0, f7);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v10)) {
                z.w(v10, s0, v10, p3);
            }
            Updater.set-impl(s0, w3, f6.getSetModifier());
            p0.invoke(s0, ((int)(v8 >> 9 & 14)));
            s0.endNode();
            s0.startReplaceGroup(-776741606);
            if(p1 != null) {
                w w4 = P.layoutId(t0, "label");
                n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                int v11 = k.getCurrentCompositeKeyHash(s0, 0);
                F f8 = s0.getCurrentCompositionLocalMap();
                w w5 = n.materializeModifier(s0, w4);
                a a3 = f6.getConstructor();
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
                p p4 = z.e(f6, s0, n01, s0, f8);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v11)) {
                    z.w(v11, s0, v11, p4);
                }
                Updater.set-impl(s0, w5, f6.getSetModifier());
                j0.x(v8 >> 15 & 14, p1, s0);
            }
            boolean z1 = !z.B(s0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new NavigationItemKt.NavigationItemLayout.2(m0, v, w10, p0, v1, p1, a0, f, f1, f2, f3, f4, v2, v3));
        }
    }

    public static final void access$NavigationItemLayout-KmRX-Dg(m m0, long v, w1 w10, p p0, int v1, p p1, a a0, float f, float f1, float f2, float f3, float f4, androidx.compose.runtime.o o0, int v2, int v3) {
        NavigationItemKt.a(m0, v, w10, p0, v1, p1, a0, f, f1, f2, f3, f4, o0, v2, v3);
    }

    public static final void access$NavigationItem_SHbi2eg$lambda$3(A0 a00, int v) {
        a00.setIntValue(v);
    }

    public static final o0 access$placeIcon-X9ElhV4(q0 q00, N0 n00, N0 n01, N0 n02, long v) {
        int v1 = g0.d.constrainWidth-K40F9xA(v, n01.getWidth());
        int v2 = g0.d.constrainHeight-K40F9xA(v, n01.getHeight());
        return q0.layout$default(q00, v1, v2, null, new NavigationItemKt.placeIcon.1(n02, j0.C(n02, v1, 2), j0.g(n02, v2, 2), n00, j0.C(n00, v1, 2), j0.g(n00, v2, 2), n01, j0.C(n01, v1, 2), j0.g(n01, v2, 2)), 4, null);
    }

    public static final o0 access$placeLabelAndStartIcon-nru01g4(q0 q00, N0 n00, N0 n01, N0 n02, N0 n03, long v, float f) {
        int v1 = g0.d.constrainWidth-K40F9xA(v, n02.getWidth());
        int v2 = g0.d.constrainHeight-K40F9xA(v, n02.getHeight());
        int v3 = j0.C(n03, v1, 2);
        int v4 = j0.g(n03, v2, 2);
        int v5 = j0.g(n01, v2, 2);
        int v6 = j0.g(n00, v2, 2);
        int v7 = (v1 - (n00.getWidth() + (q00.roundToPx-0680j_4(f) + n01.getWidth()))) / 2;
        return q0.layout$default(q00, v1, v2, null, new NavigationItemKt.placeLabelAndStartIcon.1(n03, v3, v4, n00, n01.getWidth() + v7 + q00.roundToPx-0680j_4(f), v6, n01, v7, v5, n02, j0.C(n02, v1, 2), j0.g(n02, v2, 2)), 4, null);
    }

    public static final o0 access$placeLabelAndTopIcon-qoqLrGI(q0 q00, N0 n00, N0 n01, N0 n02, N0 n03, long v, float f, float f1, float f2) {
        int v1 = g0.d.constrainWidth-K40F9xA(v, Math.max(n00.getWidth(), n02.getWidth()));
        float f3 = q00.toPx-0680j_4(f);
        int v2 = g0.d.constrainHeight-K40F9xA(v, W7.d.roundToInt(q00.toPx-0680j_4(f2) * 2.0f + (f3 + ((float)n02.getHeight()) + ((float)n00.getHeight()))));
        int v3 = q00.roundToPx-0680j_4(f2 + f1);
        int v4 = j0.C(n01, v1, 2);
        int v5 = j0.C(n03, v1, 2);
        int v6 = q00.roundToPx-0680j_4(f1);
        return q0.layout$default(q00, v1, v2, null, new NavigationItemKt.placeLabelAndTopIcon.1(n03, v5, v3 - v6, n00, j0.C(n00, v1, 2), q00.roundToPx-0680j_4(f + f1) + (n01.getHeight() + v3), n01, v4, v3, n02, j0.C(n02, v1, 2), v3 - v6), 4, null);
    }

    public static final float getNavigationItemMinHeight() {
        return NavigationItemKt.b;
    }

    public static final float getNavigationItemMinWidth() {
        return NavigationItemKt.a;
    }
}

