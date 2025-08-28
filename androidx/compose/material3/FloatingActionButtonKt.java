package androidx.compose.material3;

import B.e;
import G.D;
import G.m;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.animation.A;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.f;
import androidx.compose.animation.j0;
import androidx.compose.animation.x;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.layout.i1;
import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.j;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public abstract class FloatingActionButtonKt {
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final A e;
    public static final x f;

    static {
        FloatingActionButtonKt.a = 16.0f;
        FloatingActionButtonKt.b = 12.0f;
        FloatingActionButtonKt.c = 20.0f;
        FloatingActionButtonKt.d = 80.0f;
        FloatingActionButtonKt.e = EnterExitTransitionKt.fadeOut$default(f.tween$default(100, 0, D.INSTANCE.getEasingLinearCubicBezier(), 2, null), 0.0f, 2, null).plus(EnterExitTransitionKt.shrinkHorizontally$default(f.tween$default(500, 0, D.INSTANCE.getEasingEmphasizedCubicBezier(), 2, null), g.Companion.getStart(), false, null, 12, null));
        FloatingActionButtonKt.f = EnterExitTransitionKt.fadeIn$default(f.tween(200, 100, D.INSTANCE.getEasingLinearCubicBezier()), 0.0f, 2, null).plus(EnterExitTransitionKt.expandHorizontally$default(f.tween$default(500, 0, D.INSTANCE.getEasingEmphasizedCubicBezier(), 2, null), g.Companion.getStart(), false, null, 12, null));
    }

    public static final void ExtendedFloatingActionButton-ElI5-7k(p p0, p p1, a a0, w w0, boolean z, w1 w10, long v, long v1, H0 h00, o o0, androidx.compose.runtime.o o1, int v2, int v3) {
        long v10;
        long v9;
        H0 h02;
        w1 w11;
        boolean z2;
        w w1;
        o o3;
        long v13;
        long v12;
        w1 w12;
        int v11;
        w w2;
        o o4;
        long v15;
        int v14;
        int v8;
        H0 h01;
        int v7;
        int v6;
        int v5;
        boolean z1;
        int v4;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(-1387401842);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o2).changedInstance(p0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v4 |= (((s)o2).changedInstance(p1) ? 0x20 : 16);
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
        }
        else if((v2 & 0x180) == 0) {
            v4 |= (((s)o2).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
        }
        else if((v2 & 0xC00) == 0) {
            v4 |= (((s)o2).changed(w0) ? 0x800 : 0x400);
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
            z1 = z;
        }
        else if((v2 & 0x6000) == 0) {
            z1 = z;
            v4 |= (((s)o2).changed(z1) ? 0x4000 : 0x2000);
        }
        else {
            z1 = z;
        }
        if((0x30000 & v2) == 0) {
            v4 |= ((v3 & 0x20) != 0 || !((s)o2).changed(w10) ? 0x10000 : 0x20000);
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
            v7 = v6 | v5;
        }
        else {
            v7 = v4;
        }
        if((v2 & 0xC00000) == 0) {
            v7 |= ((v3 & 0x80) != 0 || !((s)o2).changed(v1) ? 0x400000 : 0x800000);
        }
        if((v2 & 0x6000000) == 0) {
            if((v3 & 0x100) == 0) {
                h01 = h00;
                v8 = ((s)o2).changed(h01) ? 0x4000000 : 0x2000000;
            }
            else {
                h01 = h00;
                v8 = 0x2000000;
            }
            v7 |= v8;
        }
        else {
            h01 = h00;
        }
        if((v3 & 0x200) != 0) {
            v7 |= 0x30000000;
        }
        else if((v2 & 0x30000000) == 0) {
            v7 |= (((s)o2).changed(o0) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v7) != 306783378 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v2 & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v3 & 8) == 0 ? w0 : w.Companion;
                if((v3 & 16) != 0) {
                    z1 = true;
                }
                if((v3 & 0x20) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = G0.INSTANCE.getExtendedFabShape(((s)o2), 6);
                    v7 &= 0xFFF8FFFF;
                }
                if((v3 & 0x40) == 0) {
                    v14 = v7;
                    v12 = v;
                }
                else {
                    v14 = v7 & 0xFFC7FFFF;
                    v12 = G0.INSTANCE.getContainerColor(((s)o2), 6);
                }
                if((v3 & 0x80) == 0) {
                    v15 = v1;
                }
                else {
                    v15 = I.contentColorFor-ek8zF_U(v12, ((s)o2), v14 >> 18 & 14);
                    v14 &= 0xFE3FFFFF;
                }
                if((v3 & 0x100) != 0) {
                    h01 = G0.INSTANCE.elevation-xZ9-QkE(0.0f, 0.0f, 0.0f, 0.0f, ((s)o2), 0x6000, 15);
                    v14 &= 0xF1FFFFFF;
                }
                if((v3 & 0x200) == 0) {
                    o4 = o0;
                    v11 = v14;
                }
                else {
                    v11 = v14;
                    o4 = null;
                }
                v13 = v15;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v3 & 0x20) != 0) {
                    v7 &= 0xFFF8FFFF;
                }
                if((v3 & 0x40) != 0) {
                    v7 &= 0xFFC7FFFF;
                }
                if((v3 & 0x80) != 0) {
                    v7 &= 0xFE3FFFFF;
                }
                if((v3 & 0x100) != 0) {
                    v7 &= 0xF1FFFFFF;
                }
                o4 = o0;
                w2 = w0;
                v11 = v7;
                w12 = w10;
                v12 = v;
                v13 = v1;
            }
            ((s)o2).endDefaults();
            FloatingActionButtonKt.FloatingActionButton-X-z6DiA(a0, w2, w12, v12, v13, h01, o4, b.rememberComposableLambda(0x45DD1A10, true, new p(z1, p1, p0) {
                final boolean $expanded;
                final p $icon;
                final p $text;

                {
                    this.$expanded = z;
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
                    w w0 = PaddingKt.padding-qDBjuR0$default(SizeKt.sizeIn-qDBjuR0$default(w.Companion, (this.$expanded ? FloatingActionButtonKt.access$getExtendedFabMinimumWidth$p() : G.p.INSTANCE.getContainerWidth-D9Ej5fM()), 0.0f, 0.0f, 0.0f, 14, null), (this.$expanded ? FloatingActionButtonKt.access$getExtendedFabStartIconPadding$p() : 0.0f), 0.0f, (this.$expanded ? FloatingActionButtonKt.access$getExtendedFabTextPadding$p() : 0.0f), 0.0f, 10, null);
                    androidx.compose.ui.f f0 = g.Companion.getCenterVertically();
                    androidx.compose.foundation.layout.s s0 = this.$expanded ? Arrangement.INSTANCE.getStart() : Arrangement.INSTANCE.getCenter();
                    p p0 = this.$icon;
                    boolean z = this.$expanded;
                    p p1 = this.$text;
                    n0 n00 = W0.rowMeasurePolicy(s0, f0, o0, 0x30);
                    int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                    F f1 = ((s)o0).getCurrentCompositionLocalMap();
                    w w1 = n.materializeModifier(((s)o0), w0);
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
                    p p2 = z.e(f2, o1, n00, o1, f1);
                    if(((s)o1).getInserting() || !kotlin.jvm.internal.A.areEqual(((s)o1).rememberedValue(), v1)) {
                        z.w(v1, ((s)o1), v1, p2);
                    }
                    Updater.set-impl(((s)o1), w1, f2.getSetModifier());
                    p0.invoke(((s)o0), 0);
                    androidx.compose.runtime.internal.a a1 = b.rememberComposableLambda(0xA81404C, true, new q() {
                        final p $text;

                        {
                            this.$text = p0;
                            super(3);
                        }

                        @Override  // U7.q
                        public Object invoke(Object object0, Object object1, Object object2) {
                            this.invoke(((AnimatedVisibilityScope)object0), ((androidx.compose.runtime.o)object1), ((Number)object2).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(AnimatedVisibilityScope animatedVisibilityScope0, androidx.compose.runtime.o o0, int v) {
                            t t0 = w.Companion;
                            w w0 = androidx.compose.ui.semantics.q.clearAndSetSemantics(t0, androidx.compose.material3.FloatingActionButtonKt.ExtendedFloatingActionButton.3.1.1.1.INSTANCE);
                            p p0 = this.$text;
                            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getTop(), o0, 0);
                            int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                            F f0 = ((s)o0).getCurrentCompositionLocalMap();
                            w w1 = n.materializeModifier(((s)o0), w0);
                            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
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
                            if(((s)o1).getInserting() || !kotlin.jvm.internal.A.areEqual(((s)o1).rememberedValue(), v1)) {
                                z.w(v1, ((s)o1), v1, p1);
                            }
                            Updater.set-impl(((s)o1), w1, f1.getSetModifier());
                            i1.Spacer(SizeKt.width-3ABfNKs(t0, FloatingActionButtonKt.access$getExtendedFabEndIconPadding$p()), ((s)o0), 6);
                            p0.invoke(((s)o0), 0);
                            ((s)o0).endNode();

                            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                            final class androidx.compose.material3.FloatingActionButtonKt.ExtendedFloatingActionButton.3.1.1.1 extends Lambda implements l {
                                public static final androidx.compose.material3.FloatingActionButtonKt.ExtendedFloatingActionButton.3.1.1.1 INSTANCE;

                                static {
                                    androidx.compose.material3.FloatingActionButtonKt.ExtendedFloatingActionButton.3.1.1.1.INSTANCE = new androidx.compose.material3.FloatingActionButtonKt.ExtendedFloatingActionButton.3.1.1.1();
                                }

                                public androidx.compose.material3.FloatingActionButtonKt.ExtendedFloatingActionButton.3.1.1.1() {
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
                    }, ((s)o0), 54);
                    AnimatedVisibilityKt.AnimatedVisibility(Y0.INSTANCE, z, null, FloatingActionButtonKt.access$getExtendedFabExpandAnimation$p(), FloatingActionButtonKt.access$getExtendedFabCollapseAnimation$p(), null, a1, ((s)o0), 1600518, 18);
                    ((s)o0).endNode();
                }
            }, ((s)o2), 54), ((s)o2), v11 >> 6 & 0x70 | (v11 >> 6 & 14 | 0xC00000) | v11 >> 9 & 0x380 | v11 >> 9 & 0x1C00 | 0xE000 & v11 >> 9 | 0x70000 & v11 >> 9 | v11 >> 9 & 0x380000, 0);
            w1 = w2;
            w11 = w12;
            v9 = v12;
            z2 = z1;
            v10 = v13;
            h02 = h01;
            o3 = o4;
        }
        else {
            ((s)o2).skipToGroupEnd();
            o3 = o0;
            w1 = w0;
            z2 = z1;
            w11 = w10;
            h02 = h01;
            v9 = v;
            v10 = v1;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(p0, p1, a0, w1, z2, w11, v9, v10, h02, o3, v2, v3) {
                final int $$changed;
                final int $$default;
                final long $containerColor;
                final long $contentColor;
                final H0 $elevation;
                final boolean $expanded;
                final p $icon;
                final o $interactionSource;
                final w $modifier;
                final a $onClick;
                final w1 $shape;
                final p $text;

                {
                    this.$text = p0;
                    this.$icon = p1;
                    this.$onClick = a0;
                    this.$modifier = w0;
                    this.$expanded = z;
                    this.$shape = w10;
                    this.$containerColor = v;
                    this.$contentColor = v1;
                    this.$elevation = h00;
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
                    FloatingActionButtonKt.ExtendedFloatingActionButton-ElI5-7k(this.$text, this.$icon, this.$onClick, this.$modifier, this.$expanded, this.$shape, this.$containerColor, this.$contentColor, this.$elevation, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void ExtendedFloatingActionButton-X-z6DiA(a a0, w w0, w1 w10, long v, long v1, H0 h00, o o0, q q0, androidx.compose.runtime.o o1, int v2, int v3) {
        o o3;
        H0 h01;
        long v6;
        long v5;
        w1 w11;
        w w1;
        H0 h02;
        int v9;
        long v8;
        long v7;
        w1 w12;
        w w2;
        o o4;
        H0 h03;
        int v4;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0xEC8D509D);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o2).changedInstance(a0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v4 |= (((s)o2).changed(w0) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v4 |= ((v3 & 4) != 0 || !((s)o2).changed(w10) ? 0x80 : 0x100);
        }
        if((v2 & 0xC00) == 0) {
            v4 |= ((v3 & 8) != 0 || !((s)o2).changed(v) ? 0x400 : 0x800);
        }
        if((v2 & 0x6000) == 0) {
            v4 |= ((v3 & 16) != 0 || !((s)o2).changed(v1) ? 0x2000 : 0x4000);
        }
        if((0x30000 & v2) == 0) {
            v4 |= ((v3 & 0x20) != 0 || !((s)o2).changed(h00) ? 0x10000 : 0x20000);
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v4 |= (((s)o2).changed(o0) ? 0x100000 : 0x80000);
        }
        if((v3 & 0x80) != 0) {
            v4 |= 0xC00000;
        }
        else if((v2 & 0xC00000) == 0) {
            v4 |= (((s)o2).changedInstance(q0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v4) != 4793490 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v2 & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v3 & 2) == 0 ? w0 : w.Companion;
                if((v3 & 4) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = G0.INSTANCE.getExtendedFabShape(((s)o2), 6);
                    v4 &= -897;
                }
                if((v3 & 8) == 0) {
                    v7 = v;
                }
                else {
                    v7 = G0.INSTANCE.getContainerColor(((s)o2), 6);
                    v4 &= 0xFFFFE3FF;
                }
                if((v3 & 16) == 0) {
                    v8 = v1;
                }
                else {
                    v8 = I.contentColorFor-ek8zF_U(v7, ((s)o2), v4 >> 9 & 14);
                    v4 &= 0xFFFF1FFF;
                }
                if((v3 & 0x20) == 0) {
                    h03 = h00;
                }
                else {
                    h03 = G0.INSTANCE.elevation-xZ9-QkE(0.0f, 0.0f, 0.0f, 0.0f, ((s)o2), 0x6000, 15);
                    v4 &= 0xFFF8FFFF;
                }
                o4 = (v3 & 0x40) == 0 ? o0 : null;
                v9 = v4;
                h02 = h03;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v3 & 4) != 0) {
                    v4 &= -897;
                }
                if((v3 & 8) != 0) {
                    v4 &= 0xFFFFE3FF;
                }
                if((v3 & 16) != 0) {
                    v4 &= 0xFFFF1FFF;
                }
                if((v3 & 0x20) != 0) {
                    v4 &= 0xFFF8FFFF;
                }
                o4 = o0;
                w2 = w0;
                w12 = w10;
                v7 = v;
                v8 = v1;
                v9 = v4;
                h02 = h00;
            }
            ((s)o2).endDefaults();
            FloatingActionButtonKt.FloatingActionButton-X-z6DiA(a0, w2, w12, v7, v8, h02, o4, b.rememberComposableLambda(0x17BFF99F, true, new p(q0) {
                final q $content;

                {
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
                    w w0 = PaddingKt.padding-VpY3zN4$default(SizeKt.sizeIn-qDBjuR0$default(w.Companion, FloatingActionButtonKt.access$getExtendedFabMinimumWidth$p(), 0.0f, 0.0f, 0.0f, 14, null), FloatingActionButtonKt.access$getExtendedFabTextPadding$p(), 0.0f, 2, null);
                    q q0 = this.$content;
                    n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getCenter(), g.Companion.getCenterVertically(), o0, 54);
                    int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                    F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w1 = n.materializeModifier(((s)o0), w0);
                    androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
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
                    if(((s)o1).getInserting() || !kotlin.jvm.internal.A.areEqual(((s)o1).rememberedValue(), v1)) {
                        z.w(v1, ((s)o1), v1, p0);
                    }
                    Updater.set-impl(((s)o1), w1, f1.getSetModifier());
                    q0.invoke(Y0.INSTANCE, ((s)o0), 6);
                    ((s)o0).endNode();
                }
            }, ((s)o2), 54), ((s)o2), v9 & 14 | 0xC00000 | v9 & 0x70 | v9 & 0x380 | v9 & 0x1C00 | 0xE000 & v9 | 0x70000 & v9 | 0x380000 & v9, 0);
            h01 = h02;
            w1 = w2;
            w11 = w12;
            o3 = o4;
            v5 = v7;
            v6 = v8;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            w11 = w10;
            v5 = v;
            v6 = v1;
            h01 = h00;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w1, w11, v5, v6, h01, o3, q0, v2, v3) {
                final int $$changed;
                final int $$default;
                final long $containerColor;
                final q $content;
                final long $contentColor;
                final H0 $elevation;
                final o $interactionSource;
                final w $modifier;
                final a $onClick;
                final w1 $shape;

                {
                    this.$onClick = a0;
                    this.$modifier = w0;
                    this.$shape = w10;
                    this.$containerColor = v;
                    this.$contentColor = v1;
                    this.$elevation = h00;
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
                    FloatingActionButtonKt.ExtendedFloatingActionButton-X-z6DiA(this.$onClick, this.$modifier, this.$shape, this.$containerColor, this.$contentColor, this.$elevation, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void FloatingActionButton-X-z6DiA(a a0, w w0, w1 w10, long v, long v1, H0 h00, o o0, p p0, androidx.compose.runtime.o o1, int v2, int v3) {
        o o3;
        H0 h01;
        long v6;
        long v5;
        w1 w11;
        w w1;
        o o5;
        H0 h02;
        int v9;
        long v8;
        long v7;
        w1 w12;
        w w2;
        o o4;
        H0 h03;
        int v4;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0xD462C777);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o2).changedInstance(a0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v4 |= (((s)o2).changed(w0) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v4 |= ((v3 & 4) != 0 || !((s)o2).changed(w10) ? 0x80 : 0x100);
        }
        if((v2 & 0xC00) == 0) {
            v4 |= ((v3 & 8) != 0 || !((s)o2).changed(v) ? 0x400 : 0x800);
        }
        if((v2 & 0x6000) == 0) {
            v4 |= ((v3 & 16) != 0 || !((s)o2).changed(v1) ? 0x2000 : 0x4000);
        }
        if((0x30000 & v2) == 0) {
            v4 |= ((v3 & 0x20) != 0 || !((s)o2).changed(h00) ? 0x10000 : 0x20000);
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v4 |= (((s)o2).changed(o0) ? 0x100000 : 0x80000);
        }
        if((v3 & 0x80) != 0) {
            v4 |= 0xC00000;
        }
        else if((v2 & 0xC00000) == 0) {
            v4 |= (((s)o2).changedInstance(p0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v4) != 4793490 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v2 & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v3 & 2) == 0 ? w0 : w.Companion;
                if((v3 & 4) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = G0.INSTANCE.getShape(((s)o2), 6);
                    v4 &= -897;
                }
                if((v3 & 8) == 0) {
                    v7 = v;
                }
                else {
                    v7 = G0.INSTANCE.getContainerColor(((s)o2), 6);
                    v4 &= 0xFFFFE3FF;
                }
                if((v3 & 16) == 0) {
                    v8 = v1;
                }
                else {
                    v8 = I.contentColorFor-ek8zF_U(v7, ((s)o2), v4 >> 9 & 14);
                    v4 &= 0xFFFF1FFF;
                }
                if((v3 & 0x20) == 0) {
                    h03 = h00;
                }
                else {
                    h03 = G0.INSTANCE.elevation-xZ9-QkE(0.0f, 0.0f, 0.0f, 0.0f, ((s)o2), 0x6000, 15);
                    v4 &= 0xFFF8FFFF;
                }
                o4 = (v3 & 0x40) == 0 ? o0 : null;
                v9 = v4;
                h02 = h03;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v3 & 4) != 0) {
                    v4 &= -897;
                }
                if((v3 & 8) != 0) {
                    v4 &= 0xFFFFE3FF;
                }
                if((v3 & 16) != 0) {
                    v4 &= 0xFFFF1FFF;
                }
                if((v3 & 0x20) != 0) {
                    v4 &= 0xFFF8FFFF;
                }
                o4 = o0;
                w2 = w0;
                w12 = w10;
                v7 = v;
                v8 = v1;
                v9 = v4;
                h02 = h00;
            }
            ((s)o2).endDefaults();
            ((s)o2).startReplaceGroup(0x1EFAD54D);
            if(o4 == null) {
                Object object0 = ((s)o2).rememberedValue();
                if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object0 = androidx.compose.foundation.interaction.n.MutableInteractionSource();
                    ((s)o2).updateRememberedValue(object0);
                }
                o5 = (o)object0;
            }
            else {
                o5 = o4;
            }
            ((s)o2).endReplaceGroup();
            SurfaceKt.Surface-o_FOJdg(a0, androidx.compose.ui.semantics.q.semantics$default(w2, false, androidx.compose.material3.FloatingActionButtonKt.FloatingActionButton.1.INSTANCE, 1, null), false, w12, v7, v8, h02.tonalElevation-D9Ej5fM$material3_release(), ((j)h02.shadowElevation$material3_release(o5, ((s)o2), v9 >> 12 & 0x70).getValue()).unbox-impl(), null, o5, b.rememberComposableLambda(0x4A770E02, true, new p(v8, p0) {
                final p $content;
                final long $contentColor;

                {
                    this.$contentColor = v;
                    this.$content = p0;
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
                    k0 k00 = a3.getValue(m.INSTANCE.getLabelTextFont(), o0, 6);
                    androidx.compose.runtime.internal.a a0 = b.rememberComposableLambda(-1771489750, true, new p() {
                        final p $content;

                        {
                            this.$content = p0;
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
                            w w0 = SizeKt.defaultMinSize-VpY3zN4(w.Companion, G.p.INSTANCE.getContainerWidth-D9Ej5fM(), G.p.INSTANCE.getContainerHeight-D9Ej5fM());
                            p p0 = this.$content;
                            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
                            int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                            F f0 = ((s)o0).getCurrentCompositionLocalMap();
                            w w1 = n.materializeModifier(((s)o0), w0);
                            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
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
                            if(((s)o1).getInserting() || !kotlin.jvm.internal.A.areEqual(((s)o1).rememberedValue(), v1)) {
                                z.w(v1, ((s)o1), v1, p1);
                            }
                            boolean z = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w1, 0));
                        }
                    }, o0, 54);
                    ProvideContentColorTextStyleKt.ProvideContentColorTextStyle-3J-VO9M(this.$contentColor, k00, a0, o0, 0x180);
                }
            }, ((s)o2), 54), ((s)o2), v9 & 14 | v9 << 3 & 0x1C00 | 0xE000 & v9 << 3 | v9 << 3 & 0x70000, 6, 260);
            w1 = w2;
            w11 = w12;
            v5 = v7;
            v6 = v8;
            o3 = o4;
            h01 = h02;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            w11 = w10;
            v5 = v;
            v6 = v1;
            h01 = h00;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w1, w11, v5, v6, h01, o3, p0, v2, v3) {
                final int $$changed;
                final int $$default;
                final long $containerColor;
                final p $content;
                final long $contentColor;
                final H0 $elevation;
                final o $interactionSource;
                final w $modifier;
                final a $onClick;
                final w1 $shape;

                {
                    this.$onClick = a0;
                    this.$modifier = w0;
                    this.$shape = w10;
                    this.$containerColor = v;
                    this.$contentColor = v1;
                    this.$elevation = h00;
                    this.$interactionSource = o0;
                    this.$content = p0;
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
                    FloatingActionButtonKt.FloatingActionButton-X-z6DiA(this.$onClick, this.$modifier, this.$shape, this.$containerColor, this.$contentColor, this.$elevation, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.FloatingActionButtonKt.FloatingActionButton.1 extends Lambda implements l {
            public static final androidx.compose.material3.FloatingActionButtonKt.FloatingActionButton.1 INSTANCE;

            static {
                androidx.compose.material3.FloatingActionButtonKt.FloatingActionButton.1.INSTANCE = new androidx.compose.material3.FloatingActionButtonKt.FloatingActionButton.1();
            }

            public androidx.compose.material3.FloatingActionButtonKt.FloatingActionButton.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.semantics.w)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.w w0) {
                SemanticsPropertiesKt.setRole-kuIjeqM(w0, androidx.compose.ui.semantics.l.Companion.getButton-o7Vup1c());
            }
        }

    }

    public static final void LargeFloatingActionButton-X-z6DiA(a a0, w w0, w1 w10, long v, long v1, H0 h00, o o0, p p0, androidx.compose.runtime.o o1, int v2, int v3) {
        o o3;
        H0 h01;
        long v10;
        long v9;
        w1 w11;
        w w1;
        H0 h02;
        long v11;
        w w2;
        o o4;
        int v8;
        long v7;
        int v6;
        long v5;
        int v4;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(-1650866856);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o2).changedInstance(a0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v4 |= (((s)o2).changed(w0) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v4 |= ((v3 & 4) != 0 || !((s)o2).changed(w10) ? 0x80 : 0x100);
        }
        if((v2 & 0xC00) == 0) {
            if((v3 & 8) == 0) {
                v5 = v;
                v6 = ((s)o2).changed(v5) ? 0x800 : 0x400;
            }
            else {
                v5 = v;
                v6 = 0x400;
            }
            v4 |= v6;
        }
        else {
            v5 = v;
        }
        if((v2 & 0x6000) == 0) {
            if((v3 & 16) == 0) {
                v7 = v1;
                v8 = ((s)o2).changed(v7) ? 0x4000 : 0x2000;
            }
            else {
                v7 = v1;
                v8 = 0x2000;
            }
            v4 |= v8;
        }
        else {
            v7 = v1;
        }
        if((0x30000 & v2) == 0) {
            v4 |= ((v3 & 0x20) != 0 || !((s)o2).changed(h00) ? 0x10000 : 0x20000);
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((0x180000 & v2) == 0) {
            v4 |= (((s)o2).changed(o0) ? 0x100000 : 0x80000);
        }
        if((v3 & 0x80) != 0) {
            v4 |= 0xC00000;
        }
        else if((v2 & 0xC00000) == 0) {
            v4 |= (((s)o2).changedInstance(p0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v4) != 4793490 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v2 & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v3 & 2) == 0 ? w0 : w.Companion;
                if((v3 & 4) == 0) {
                    w11 = w10;
                }
                else {
                    w11 = G0.INSTANCE.getLargeShape(((s)o2), 6);
                    v4 &= -897;
                }
                if((v3 & 8) == 0) {
                    v11 = v5;
                }
                else {
                    v11 = G0.INSTANCE.getContainerColor(((s)o2), 6);
                    v4 &= 0xFFFFE3FF;
                }
                if((v3 & 16) != 0) {
                    v7 = I.contentColorFor-ek8zF_U(v11, ((s)o2), v4 >> 9 & 14);
                    v4 &= 0xFFFF1FFF;
                }
                if((v3 & 0x20) == 0) {
                    h02 = h00;
                }
                else {
                    h02 = G0.INSTANCE.elevation-xZ9-QkE(0.0f, 0.0f, 0.0f, 0.0f, ((s)o2), 0x6000, 15);
                    v4 &= 0xFFF8FFFF;
                }
                o4 = (v3 & 0x40) == 0 ? o0 : null;
                v10 = v7;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v3 & 4) != 0) {
                    v4 &= -897;
                }
                if((v3 & 8) != 0) {
                    v4 &= 0xFFFFE3FF;
                }
                if((v3 & 16) != 0) {
                    v4 &= 0xFFFF1FFF;
                }
                if((v3 & 0x20) != 0) {
                    v4 &= 0xFFF8FFFF;
                }
                o4 = o0;
                w2 = w0;
                w11 = w10;
                v11 = v5;
                v10 = v7;
                h02 = h00;
            }
            ((s)o2).endDefaults();
            FloatingActionButtonKt.FloatingActionButton-X-z6DiA(a0, SizeKt.sizeIn-qDBjuR0$default(w2, G.n.INSTANCE.getContainerWidth-D9Ej5fM(), G.n.INSTANCE.getContainerHeight-D9Ej5fM(), 0.0f, 0.0f, 12, null), w11, v11, v10, h02, o4, p0, ((s)o2), v4 & 0x1FFFF8E, 0);
            w1 = w2;
            o3 = o4;
            v9 = v11;
            h01 = h02;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            w11 = w10;
            v9 = v5;
            v10 = v7;
            h01 = h00;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w1, w11, v9, v10, h01, o3, p0, v2, v3) {
                final int $$changed;
                final int $$default;
                final long $containerColor;
                final p $content;
                final long $contentColor;
                final H0 $elevation;
                final o $interactionSource;
                final w $modifier;
                final a $onClick;
                final w1 $shape;

                {
                    this.$onClick = a0;
                    this.$modifier = w0;
                    this.$shape = w10;
                    this.$containerColor = v;
                    this.$contentColor = v1;
                    this.$elevation = h00;
                    this.$interactionSource = o0;
                    this.$content = p0;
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
                    FloatingActionButtonKt.LargeFloatingActionButton-X-z6DiA(this.$onClick, this.$modifier, this.$shape, this.$containerColor, this.$contentColor, this.$elevation, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void SmallFloatingActionButton-X-z6DiA(a a0, w w0, w1 w10, long v, long v1, H0 h00, o o0, p p0, androidx.compose.runtime.o o1, int v2, int v3) {
        o o3;
        H0 h01;
        long v10;
        long v9;
        w1 w11;
        w w1;
        H0 h02;
        long v11;
        w w2;
        o o4;
        int v8;
        long v7;
        int v6;
        long v5;
        int v4;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(1444748300);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o2).changedInstance(a0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v4 |= (((s)o2).changed(w0) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v4 |= ((v3 & 4) != 0 || !((s)o2).changed(w10) ? 0x80 : 0x100);
        }
        if((v2 & 0xC00) == 0) {
            if((v3 & 8) == 0) {
                v5 = v;
                v6 = ((s)o2).changed(v5) ? 0x800 : 0x400;
            }
            else {
                v5 = v;
                v6 = 0x400;
            }
            v4 |= v6;
        }
        else {
            v5 = v;
        }
        if((v2 & 0x6000) == 0) {
            if((v3 & 16) == 0) {
                v7 = v1;
                v8 = ((s)o2).changed(v7) ? 0x4000 : 0x2000;
            }
            else {
                v7 = v1;
                v8 = 0x2000;
            }
            v4 |= v8;
        }
        else {
            v7 = v1;
        }
        if((0x30000 & v2) == 0) {
            v4 |= ((v3 & 0x20) != 0 || !((s)o2).changed(h00) ? 0x10000 : 0x20000);
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((0x180000 & v2) == 0) {
            v4 |= (((s)o2).changed(o0) ? 0x100000 : 0x80000);
        }
        if((v3 & 0x80) != 0) {
            v4 |= 0xC00000;
        }
        else if((v2 & 0xC00000) == 0) {
            v4 |= (((s)o2).changedInstance(p0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v4) != 4793490 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v2 & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v3 & 2) == 0 ? w0 : w.Companion;
                if((v3 & 4) == 0) {
                    w11 = w10;
                }
                else {
                    w11 = G0.INSTANCE.getSmallShape(((s)o2), 6);
                    v4 &= -897;
                }
                if((v3 & 8) == 0) {
                    v11 = v5;
                }
                else {
                    v11 = G0.INSTANCE.getContainerColor(((s)o2), 6);
                    v4 &= 0xFFFFE3FF;
                }
                if((v3 & 16) != 0) {
                    v7 = I.contentColorFor-ek8zF_U(v11, ((s)o2), v4 >> 9 & 14);
                    v4 &= 0xFFFF1FFF;
                }
                if((v3 & 0x20) == 0) {
                    h02 = h00;
                }
                else {
                    h02 = G0.INSTANCE.elevation-xZ9-QkE(0.0f, 0.0f, 0.0f, 0.0f, ((s)o2), 0x6000, 15);
                    v4 &= 0xFFF8FFFF;
                }
                o4 = (v3 & 0x40) == 0 ? o0 : null;
                v10 = v7;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v3 & 4) != 0) {
                    v4 &= -897;
                }
                if((v3 & 8) != 0) {
                    v4 &= 0xFFFFE3FF;
                }
                if((v3 & 16) != 0) {
                    v4 &= 0xFFFF1FFF;
                }
                if((v3 & 0x20) != 0) {
                    v4 &= 0xFFF8FFFF;
                }
                o4 = o0;
                w2 = w0;
                w11 = w10;
                v11 = v5;
                v10 = v7;
                h02 = h00;
            }
            ((s)o2).endDefaults();
            FloatingActionButtonKt.FloatingActionButton-X-z6DiA(a0, SizeKt.sizeIn-qDBjuR0$default(w2, G.o.INSTANCE.getContainerWidth-D9Ej5fM(), G.o.INSTANCE.getContainerHeight-D9Ej5fM(), 0.0f, 0.0f, 12, null), w11, v11, v10, h02, o4, p0, ((s)o2), v4 & 0x1FFFF8E, 0);
            w1 = w2;
            o3 = o4;
            v9 = v11;
            h01 = h02;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            w11 = w10;
            v9 = v5;
            v10 = v7;
            h01 = h00;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w1, w11, v9, v10, h01, o3, p0, v2, v3) {
                final int $$changed;
                final int $$default;
                final long $containerColor;
                final p $content;
                final long $contentColor;
                final H0 $elevation;
                final o $interactionSource;
                final w $modifier;
                final a $onClick;
                final w1 $shape;

                {
                    this.$onClick = a0;
                    this.$modifier = w0;
                    this.$shape = w10;
                    this.$containerColor = v;
                    this.$contentColor = v1;
                    this.$elevation = h00;
                    this.$interactionSource = o0;
                    this.$content = p0;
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
                    FloatingActionButtonKt.SmallFloatingActionButton-X-z6DiA(this.$onClick, this.$modifier, this.$shape, this.$containerColor, this.$contentColor, this.$elevation, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final A access$getExtendedFabCollapseAnimation$p() {
        return FloatingActionButtonKt.e;
    }

    public static final float access$getExtendedFabEndIconPadding$p() {
        return FloatingActionButtonKt.b;
    }

    public static final x access$getExtendedFabExpandAnimation$p() {
        return FloatingActionButtonKt.f;
    }

    public static final float access$getExtendedFabMinimumWidth$p() {
        return FloatingActionButtonKt.d;
    }

    public static final float access$getExtendedFabStartIconPadding$p() {
        return FloatingActionButtonKt.a;
    }

    public static final float access$getExtendedFabTextPadding$p() {
        return FloatingActionButtonKt.c;
    }
}

