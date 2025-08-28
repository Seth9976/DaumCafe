package androidx.compose.material3;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import Z7.B;
import androidx.compose.animation.core.E0;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.layout.i1;
import androidx.compose.foundation.layout.p1;
import androidx.compose.material3.internal.AnchoredDraggableKt;
import androidx.compose.material3.internal.P;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.U0;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.i;
import androidx.compose.runtime.u1;
import androidx.compose.runtime.z0;
import androidx.compose.ui.C;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.m1;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.t;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.e;
import g0.u;
import g0.v;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;

public abstract class NavigationDrawerKt {
    public static final float a;
    public static final float b;
    public static final E0 c;

    static {
        NavigationDrawerKt.a = 400.0f;
        NavigationDrawerKt.b = 240.0f;
        NavigationDrawerKt.c = new E0(0x100, 0, null, 6, null);
    }

    public static final void DismissibleDrawerSheet-Snr_uVM(DrawerState drawerState0, w w0, w1 w10, long v, long v1, float f, p1 p10, q q0, o o0, int v2, int v3) {
        float f1;
        long v8;
        w1 w11;
        w w1;
        p1 p11;
        long v7;
        long v10;
        int v9;
        p1 p12;
        w1 w12;
        w w2;
        float f2;
        int v6;
        long v5;
        int v4;
        o o1 = ((s)o0).startRestartGroup(1473549901);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(drawerState0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v4 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
        }
        else if((v2 & 0x180) == 0) {
            v4 |= (((s)o1).changed(w10) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            v4 |= ((v3 & 8) != 0 || !((s)o1).changed(v) ? 0x400 : 0x800);
        }
        if((v2 & 0x6000) == 0) {
            if((v3 & 16) == 0) {
                v5 = v1;
                v6 = ((s)o1).changed(v5) ? 0x4000 : 0x2000;
            }
            else {
                v5 = v1;
                v6 = 0x2000;
            }
            v4 |= v6;
        }
        else {
            v5 = v1;
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
        }
        else if((0x30000 & v2) == 0) {
            v4 |= (((s)o1).changed(f) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v2) == 0) {
            v4 |= ((v3 & 0x40) != 0 || !((s)o1).changed(p10) ? 0x80000 : 0x100000);
        }
        if((v3 & 0x80) != 0) {
            v4 |= 0xC00000;
        }
        else if((v2 & 0xC00000) == 0) {
            v4 |= (((s)o1).changedInstance(q0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v4) != 4793490 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v3 & 2) == 0 ? w0 : w.Companion;
                w12 = (v3 & 4) == 0 ? w10 : m1.getRectangleShape();
                if((v3 & 8) == 0) {
                    v9 = v4;
                    v10 = v;
                }
                else {
                    v9 = v4 & 0xFFFFE3FF;
                    v10 = s0.INSTANCE.getStandardContainerColor(((s)o1), 6);
                }
                if((v3 & 16) != 0) {
                    v5 = I.contentColorFor-ek8zF_U(v10, ((s)o1), v9 >> 9 & 14);
                    v9 &= 0xFFFF1FFF;
                }
                f2 = (v3 & 0x20) == 0 ? f : s0.INSTANCE.getDismissibleDrawerElevation-D9Ej5fM();
                if((v3 & 0x40) == 0) {
                    p12 = p10;
                }
                else {
                    p12 = s0.INSTANCE.getWindowInsets(((s)o1), 6);
                    v9 &= 0xFFC7FFFF;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v3 & 8) != 0) {
                    v4 &= 0xFFFFE3FF;
                }
                if((v3 & 16) != 0) {
                    v4 &= 0xFFFF1FFF;
                }
                if((v3 & 0x40) != 0) {
                    v4 &= 0xFFC7FFFF;
                }
                f2 = f;
                w2 = w0;
                w12 = w10;
                p12 = p10;
                v9 = v4;
                v10 = v;
            }
            ((s)o1).endDefaults();
            NavigationDrawer_androidKt.DrawerPredictiveBackHandler(drawerState0, b.rememberComposableLambda(0xCFD79302, true, new q(p12, w2, w12, v10, v5, f2, q0) {
                final q $content;
                final long $drawerContainerColor;
                final long $drawerContentColor;
                final w1 $drawerShape;
                final float $drawerTonalElevation;
                final w $modifier;
                final p1 $windowInsets;

                {
                    this.$windowInsets = p10;
                    this.$modifier = w0;
                    this.$drawerShape = w10;
                    this.$drawerContainerColor = v;
                    this.$drawerContentColor = v1;
                    this.$drawerTonalElevation = f;
                    this.$content = q0;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((t0)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(t0 t00, o o0, int v) {
                    int v1 = (v & 6) == 0 ? v | (((s)o0).changed(t00) ? 4 : 2) : v;
                    if((v1 & 19) == 18 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    NavigationDrawerKt.DrawerSheet-7zSek6w(t00, this.$windowInsets, this.$modifier, this.$drawerShape, this.$drawerContainerColor, this.$drawerContentColor, this.$drawerTonalElevation, this.$content, o0, v1 & 14, 0);
                }
            }, ((s)o1), 54), ((s)o1), v9 & 14 | 0x30);
            w1 = w2;
            w11 = w12;
            p11 = p12;
            v7 = v10;
            f1 = f2;
            v8 = v5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            v7 = v;
            p11 = p10;
            w1 = w0;
            w11 = w10;
            v8 = v5;
            f1 = f;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(drawerState0, w1, w11, v7, v8, f1, p11, q0, v2, v3) {
                final int $$changed;
                final int $$default;
                final q $content;
                final long $drawerContainerColor;
                final long $drawerContentColor;
                final w1 $drawerShape;
                final DrawerState $drawerState;
                final float $drawerTonalElevation;
                final w $modifier;
                final p1 $windowInsets;

                {
                    this.$drawerState = drawerState0;
                    this.$modifier = w0;
                    this.$drawerShape = w10;
                    this.$drawerContainerColor = v;
                    this.$drawerContentColor = v1;
                    this.$drawerTonalElevation = f;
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
                    NavigationDrawerKt.DismissibleDrawerSheet-Snr_uVM(this.$drawerState, this.$modifier, this.$drawerShape, this.$drawerContainerColor, this.$drawerContentColor, this.$drawerTonalElevation, this.$windowInsets, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void DismissibleDrawerSheet-afqeVBk(w w0, w1 w10, long v, long v1, float f, p1 p10, q q0, o o0, int v2, int v3) {
        float f1;
        p1 p11;
        long v8;
        long v7;
        w1 w11;
        w w1;
        p1 p12;
        long v9;
        w1 w12;
        float f2;
        w w2;
        int v6;
        long v5;
        int v4;
        o o1 = ((s)o0).startRestartGroup(-588600583);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v4 |= (((s)o1).changed(w10) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v4 |= ((v3 & 4) != 0 || !((s)o1).changed(v) ? 0x80 : 0x100);
        }
        if((v2 & 0xC00) == 0) {
            if((v3 & 8) == 0) {
                v5 = v1;
                v6 = ((s)o1).changed(v5) ? 0x800 : 0x400;
            }
            else {
                v5 = v1;
                v6 = 0x400;
            }
            v4 |= v6;
        }
        else {
            v5 = v1;
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
        }
        else if((v2 & 0x6000) == 0) {
            v4 |= (((s)o1).changed(f) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v2) == 0) {
            v4 |= ((v3 & 0x20) != 0 || !((s)o1).changed(p10) ? 0x10000 : 0x20000);
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v4 |= (((s)o1).changedInstance(q0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v4) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v3 & 1) == 0 ? w0 : w.Companion;
                w12 = (v3 & 2) == 0 ? w10 : m1.getRectangleShape();
                if((v3 & 4) == 0) {
                    v9 = v;
                }
                else {
                    v9 = s0.INSTANCE.getStandardContainerColor(((s)o1), 6);
                    v4 &= -897;
                }
                if((v3 & 8) != 0) {
                    v5 = I.contentColorFor-ek8zF_U(v9, ((s)o1), v4 >> 6 & 14);
                    v4 &= 0xFFFFE3FF;
                }
                f2 = (v3 & 16) == 0 ? f : s0.INSTANCE.getDismissibleDrawerElevation-D9Ej5fM();
                if((v3 & 0x20) == 0) {
                    p12 = p10;
                }
                else {
                    p12 = s0.INSTANCE.getWindowInsets(((s)o1), 6);
                    v4 &= 0xFFF8FFFF;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v3 & 4) != 0) {
                    v4 &= -897;
                }
                if((v3 & 8) != 0) {
                    v4 &= 0xFFFFE3FF;
                }
                if((v3 & 0x20) != 0) {
                    v4 &= 0xFFF8FFFF;
                }
                w2 = w0;
                f2 = f;
                w12 = w10;
                v9 = v;
                p12 = p10;
            }
            ((s)o1).endDefaults();
            NavigationDrawerKt.DrawerSheet-7zSek6w(null, p12, w2, w12, v9, v5, f2, q0, ((s)o1), v4 >> 12 & 0x70 | 6 | v4 << 6 & 0x380 | v4 << 6 & 0x1C00 | 0xE000 & v4 << 6 | 0x70000 & v4 << 6 | v4 << 6 & 0x380000 | v4 << 3 & 0x1C00000, 0);
            w1 = w2;
            w11 = w12;
            v7 = v9;
            p11 = p12;
            f1 = f2;
            v8 = v5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            w11 = w10;
            v7 = v;
            v8 = v5;
            p11 = p10;
            f1 = f;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, w11, v7, v8, f1, p11, q0, v2, v3) {
                final int $$changed;
                final int $$default;
                final q $content;
                final long $drawerContainerColor;
                final long $drawerContentColor;
                final w1 $drawerShape;
                final float $drawerTonalElevation;
                final w $modifier;
                final p1 $windowInsets;

                {
                    this.$modifier = w0;
                    this.$drawerShape = w10;
                    this.$drawerContainerColor = v;
                    this.$drawerContentColor = v1;
                    this.$drawerTonalElevation = f;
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
                    NavigationDrawerKt.DismissibleDrawerSheet-afqeVBk(this.$modifier, this.$drawerShape, this.$drawerContainerColor, this.$drawerContentColor, this.$drawerTonalElevation, this.$windowInsets, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void DismissibleNavigationDrawer(p p0, w w0, DrawerState drawerState0, boolean z, p p1, o o0, int v, int v1) {
        w w1;
        boolean z2;
        w w2;
        boolean z1;
        int v3;
        DrawerState drawerState1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x17C56426);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(p0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            if((v1 & 4) == 0) {
                drawerState1 = drawerState0;
                v3 = ((s)o1).changed(drawerState1) ? 0x100 : 0x80;
            }
            else {
                drawerState1 = drawerState0;
                v3 = 0x80;
            }
            v2 |= v3;
        }
        else {
            drawerState1 = drawerState0;
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            z1 = z;
        }
        else if((v & 0xC00) == 0) {
            z1 = z;
            v2 |= (((s)o1).changed(z1) ? 0x800 : 0x400);
        }
        else {
            z1 = z;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(p1) ? 0x4000 : 0x2000);
        }
        if((v2 & 9363) != 9362 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            s0.startDefaults();
            if((v & 1) == 0 || s0.getDefaultsInvalid()) {
                w2 = (v1 & 2) == 0 ? w0 : w.Companion;
                if((v1 & 4) != 0) {
                    v2 &= -897;
                    drawerState1 = NavigationDrawerKt.rememberDrawerState(DrawerValue.Closed, null, s0, 6, 2);
                }
                if((v1 & 8) != 0) {
                    z1 = true;
                }
            }
            else {
                s0.skipToGroupEnd();
                if((v1 & 4) != 0) {
                    v2 &= -897;
                }
                w2 = w0;
            }
            s0.endDefaults();
            Object object0 = s0.rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                s0.updateRememberedValue(object0);
            }
            e e0 = (e)s0.consume(CompositionLocalsKt.getLocalDensity());
            int v4 = v2 & 0x380 ^ 0x180;
            boolean z3 = v4 > 0x100 && s0.changed(drawerState1) || (v2 & 0x180) == 0x100;
            boolean z4 = s0.changed(e0);
            Object object1 = s0.rememberedValue();
            if((z3 | z4) != 0 || object1 == n0.getEmpty()) {
                object1 = new a(drawerState1, e0) {
                    final e $density;
                    final DrawerState $drawerState;

                    {
                        this.$drawerState = drawerState0;
                        this.$density = e0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        this.$drawerState.setDensity$material3_release(this.$density);
                    }
                };
                s0.updateRememberedValue(object1);
            }
            EffectsKt.SideEffect(((a)object1), s0, 0);
            Object object2 = s0.rememberedValue();
            if(object2 == n0.getEmpty()) {
                object2 = B.e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, s0), s0);
            }
            V v5 = ((androidx.compose.runtime.I)object2).getCoroutineScope();
            String s1 = P.getString-2EP1pXo(C.navigation_menu, s0, 0);
            boolean z5 = s0.consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl;
            w w3 = AnchoredDraggableKt.anchoredDraggable$default(w2, drawerState1.getAnchoredDraggableState$material3_release(), Orientation.Horizontal, z1, z5, null, 16, null);
            d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v6 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w4 = androidx.compose.ui.n.materializeModifier(s0, w3);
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
            p p2 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v6)) {
                z.w(v6, s0, v6, p2);
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            boolean z6 = v4 > 0x100 && s0.changed(drawerState1) || (v2 & 0x180) == 0x100;
            Object object3 = s0.rememberedValue();
            if(z6 || object3 == n0.getEmpty()) {
                object3 = new NavigationDrawerKt.DismissibleNavigationDrawer.2.2.1(drawerState1, ((D0)object0));
                s0.updateRememberedValue(object3);
            }
            t t0 = w.Companion;
            int v7 = k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w5 = androidx.compose.ui.n.materializeModifier(s0, t0);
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
            p p3 = z.e(f1, s0, ((n0)object3), s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v7)) {
                z.w(v7, s0, v7, p3);
            }
            Updater.set-impl(s0, w5, f1.getSetModifier());
            boolean z7 = s0.changed(s1);
            boolean z8 = v4 > 0x100 && s0.changed(drawerState1) || (v2 & 0x180) == 0x100;
            boolean z9 = s0.changedInstance(v5);
            Object object4 = s0.rememberedValue();
            if((z7 | z8 | z9) != 0 || object4 == n0.getEmpty()) {
                object4 = new l(s1, drawerState1, v5) {
                    final DrawerState $drawerState;
                    final String $navigationMenu;
                    final V $scope;

                    {
                        this.$navigationMenu = s;
                        this.$drawerState = drawerState0;
                        this.$scope = v0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.ui.semantics.w)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.semantics.w w0) {
                        SemanticsPropertiesKt.setPaneTitle(w0, this.$navigationMenu);
                        if(this.$drawerState.isOpen()) {
                            SemanticsPropertiesKt.dismiss$default(w0, null, new a(this.$scope) {
                                final DrawerState $drawerState;
                                final V $scope;

                                {
                                    this.$drawerState = drawerState0;
                                    this.$scope = v0;
                                    super(0);
                                }

                                public final Boolean invoke() {
                                    if(((Boolean)this.$drawerState.getAnchoredDraggableState$material3_release().getConfirmValueChange$material3_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                        androidx.compose.material3.NavigationDrawerKt.DismissibleNavigationDrawer.2.1.1.1.1.1 navigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1$1$10 = new p(null) {
                                            final DrawerState $drawerState;
                                            int label;

                                            {
                                                this.$drawerState = drawerState0;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                                return new androidx.compose.material3.NavigationDrawerKt.DismissibleNavigationDrawer.2.1.1.1.1.1(this.$drawerState, d0);
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                                            }

                                            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                                return ((androidx.compose.material3.NavigationDrawerKt.DismissibleNavigationDrawer.2.1.1.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                                switch(this.label) {
                                                    case 0: {
                                                        r.throwOnFailure(object0);
                                                        this.label = 1;
                                                        return this.$drawerState.close(this) == object1 ? object1 : L.INSTANCE;
                                                    }
                                                    case 1: {
                                                        r.throwOnFailure(object0);
                                                        return L.INSTANCE;
                                                    }
                                                    default: {
                                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                    }
                                                }
                                            }
                                        };
                                        kotlinx.coroutines.l.launch$default(this.$scope, null, null, navigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1$1$10, 3, null);
                                    }
                                    return true;
                                }

                                @Override  // U7.a
                                public Object invoke() {
                                    return this.invoke();
                                }
                            }, 1, null);
                        }
                    }
                };
                s0.updateRememberedValue(object4);
            }
            w w6 = androidx.compose.ui.semantics.q.semantics$default(t0, false, ((l)object4), 1, null);
            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v8 = k.getCurrentCompositeKeyHash(s0, 0);
            F f3 = s0.getCurrentCompositionLocalMap();
            w w7 = androidx.compose.ui.n.materializeModifier(s0, w6);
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
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v8)) {
                z.w(v8, s0, v8, p4);
            }
            Updater.set-impl(s0, w7, f1.getSetModifier());
            p0.invoke(s0, ((int)(v2 & 14)));
            s0.endNode();
            n0 n02 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v9 = k.getCurrentCompositeKeyHash(s0, 0);
            F f4 = s0.getCurrentCompositionLocalMap();
            w w8 = androidx.compose.ui.n.materializeModifier(s0, t0);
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
            p p5 = z.e(f1, s0, n02, s0, f4);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v9)) {
                z.w(v9, s0, v9, p5);
            }
            Updater.set-impl(s0, w8, f1.getSetModifier());
            p1.invoke(s0, ((int)(v2 >> 12 & 14)));
            s0.endNode();
            s0.endNode();
            s0.endNode();
            z2 = z1;
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            z2 = z1;
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(p0, w1, drawerState1, z2, p1, v, v1) {
                final int $$changed;
                final int $$default;
                final p $content;
                final p $drawerContent;
                final DrawerState $drawerState;
                final boolean $gesturesEnabled;
                final w $modifier;

                {
                    this.$drawerContent = p0;
                    this.$modifier = w0;
                    this.$drawerState = drawerState0;
                    this.$gesturesEnabled = z;
                    this.$content = p1;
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
                    NavigationDrawerKt.DismissibleNavigationDrawer(this.$drawerContent, this.$modifier, this.$drawerState, this.$gesturesEnabled, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void DrawerSheet-7zSek6w(t0 t00, p1 p10, w w0, w1 w10, long v, long v1, float f, q q0, o o0, int v2, int v3) {
        float f1;
        long v11;
        long v10;
        w1 w11;
        w w1;
        w w3;
        long v13;
        w1 w12;
        int v12;
        float f2;
        w w2;
        long v14;
        int v9;
        int v8;
        int v7;
        int v6;
        long v5;
        int v4;
        o o1 = ((s)o0).startRestartGroup(0xF6F76B83);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(t00) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v4 |= (((s)o1).changed(p10) ? 0x20 : 16);
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
        }
        else if((v2 & 0x180) == 0) {
            v4 |= (((s)o1).changed(w0) ? 0x100 : 0x80);
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
        }
        else if((v2 & 0xC00) == 0) {
            v4 |= (((s)o1).changed(w10) ? 0x800 : 0x400);
        }
        if((v2 & 0x6000) == 0) {
            if((v3 & 16) == 0) {
                v5 = v;
                v6 = ((s)o1).changed(v5) ? 0x4000 : 0x2000;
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
                v8 = ((s)o1).changed(v1) ? 0x20000 : 0x10000;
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
        else if((v2 & 0x180000) == 0) {
            v9 |= (((s)o1).changed(f) ? 0x100000 : 0x80000);
        }
        if((v3 & 0x80) != 0) {
            v9 |= 0xC00000;
        }
        else if((v2 & 0xC00000) == 0) {
            v9 |= (((s)o1).changedInstance(q0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v9) != 4793490 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v3 & 4) == 0 ? w0 : w.Companion;
                w12 = (v3 & 8) == 0 ? w10 : m1.getRectangleShape();
                if((v3 & 16) != 0) {
                    v5 = s0.INSTANCE.getStandardContainerColor(((s)o1), 6);
                    v9 &= 0xFFFF1FFF;
                }
                if((v3 & 0x20) == 0) {
                    v14 = v1;
                }
                else {
                    v14 = I.contentColorFor-ek8zF_U(v5, ((s)o1), v9 >> 12 & 14);
                    v9 &= 0xFFF8FFFF;
                }
                f2 = (v3 & 0x40) == 0 ? f : s0.INSTANCE.getPermanentDrawerElevation-D9Ej5fM();
                v12 = v9;
                v13 = v14;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v3 & 16) != 0) {
                    v9 &= 0xFFFF1FFF;
                }
                if((v3 & 0x20) != 0) {
                    v9 &= 0xFFF8FFFF;
                }
                w2 = w0;
                f2 = f;
                v12 = v9;
                w12 = w10;
                v13 = v1;
            }
            ((s)o1).endDefaults();
            boolean z = ((s)o1).consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl;
            if(t00 == null) {
                w3 = w.Companion;
            }
            else {
                NavigationDrawerKt.predictiveBackDrawerContainer.1 navigationDrawerKt$predictiveBackDrawerContainer$10 = new NavigationDrawerKt.predictiveBackDrawerContainer.1(t00, z);
                w3 = w0.graphicsLayer(w.Companion, navigationDrawerKt$predictiveBackDrawerContainer$10);
            }
            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxHeight$default(SizeKt.sizeIn-qDBjuR0$default(w2, NavigationDrawerKt.b, 0.0f, s0.INSTANCE.getMaximumDrawerWidth-D9Ej5fM(), 0.0f, 10, null).then(w3), 0.0f, 1, null), w12, v5, v13, f2, 0.0f, null, b.rememberComposableLambda(669057502, true, new p(t00, z, p10, q0) {
                final q $content;
                final t0 $drawerPredictiveBackState;
                final boolean $isRtl;
                final p1 $windowInsets;

                {
                    this.$drawerPredictiveBackState = t00;
                    this.$isRtl = z;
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
                    t0 t00 = this.$drawerPredictiveBackState;
                    w w0 = t00 == null ? w.Companion : NavigationDrawerKt.access$predictiveBackDrawerChild(w.Companion, t00, this.$isRtl);
                    w w1 = WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.sizeIn-qDBjuR0$default(w.Companion, NavigationDrawerKt.access$getMinimumDrawerWidth$p(), 0.0f, s0.INSTANCE.getMaximumDrawerWidth-D9Ej5fM(), 0.0f, 10, null).then(w0), this.$windowInsets);
                    q q0 = this.$content;
                    n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), o0, 0);
                    int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                    F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w2 = androidx.compose.ui.n.materializeModifier(((s)o0), w1);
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
                    Updater.set-impl(((s)o1), w2, f1.getSetModifier());
                    q0.invoke(H.INSTANCE, ((s)o0), 6);
                    ((s)o0).endNode();
                }
            }, ((s)o1), 54), ((s)o1), v12 >> 6 & 0x70 | 0xC00000 | v12 >> 6 & 0x380 | v12 >> 6 & 0x1C00 | v12 >> 6 & 0xE000, 0x60);
            w1 = w2;
            w11 = w12;
            v11 = v13;
            f1 = f2;
            v10 = v5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            w11 = w10;
            v10 = v5;
            v11 = v1;
            f1 = f;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(t00, p10, w1, w11, v10, v11, f1, q0, v2, v3) {
                final int $$changed;
                final int $$default;
                final q $content;
                final long $drawerContainerColor;
                final long $drawerContentColor;
                final t0 $drawerPredictiveBackState;
                final w1 $drawerShape;
                final float $drawerTonalElevation;
                final w $modifier;
                final p1 $windowInsets;

                {
                    this.$drawerPredictiveBackState = t00;
                    this.$windowInsets = p10;
                    this.$modifier = w0;
                    this.$drawerShape = w10;
                    this.$drawerContainerColor = v;
                    this.$drawerContentColor = v1;
                    this.$drawerTonalElevation = f;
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
                    NavigationDrawerKt.DrawerSheet-7zSek6w(this.$drawerPredictiveBackState, this.$windowInsets, this.$modifier, this.$drawerShape, this.$drawerContainerColor, this.$drawerContentColor, this.$drawerTonalElevation, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void ModalDrawerSheet-Snr_uVM(DrawerState drawerState0, w w0, w1 w10, long v, long v1, float f, p1 p10, q q0, o o0, int v2, int v3) {
        float f1;
        long v9;
        w1 w11;
        w w1;
        p1 p12;
        long v8;
        float f2;
        w1 w12;
        w w2;
        long v10;
        int v7;
        p1 p11;
        int v6;
        long v5;
        int v4;
        o o1 = ((s)o0).startRestartGroup(0x5A2EF71C);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(drawerState0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v4 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v4 |= ((v3 & 4) != 0 || !((s)o1).changed(w10) ? 0x80 : 0x100);
        }
        if((v2 & 0xC00) == 0) {
            v4 |= ((v3 & 8) != 0 || !((s)o1).changed(v) ? 0x400 : 0x800);
        }
        if((v2 & 0x6000) == 0) {
            if((v3 & 16) == 0) {
                v5 = v1;
                v6 = ((s)o1).changed(v5) ? 0x4000 : 0x2000;
            }
            else {
                v5 = v1;
                v6 = 0x2000;
            }
            v4 |= v6;
        }
        else {
            v5 = v1;
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
        }
        else if((0x30000 & v2) == 0) {
            v4 |= (((s)o1).changed(f) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v2) == 0) {
            if((v3 & 0x40) == 0) {
                p11 = p10;
                v7 = ((s)o1).changed(p11) ? 0x100000 : 0x80000;
            }
            else {
                p11 = p10;
                v7 = 0x80000;
            }
            v4 |= v7;
        }
        else {
            p11 = p10;
        }
        if((v3 & 0x80) != 0) {
            v4 |= 0xC00000;
        }
        else if((v2 & 0xC00000) == 0) {
            v4 |= (((s)o1).changedInstance(q0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v4) != 4793490 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v3 & 2) == 0 ? w0 : w.Companion;
                if((v3 & 4) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = s0.INSTANCE.getShape(((s)o1), 6);
                    v4 &= -897;
                }
                if((v3 & 8) == 0) {
                    v10 = v;
                }
                else {
                    v4 &= 0xFFFFE3FF;
                    v10 = s0.INSTANCE.getModalContainerColor(((s)o1), 6);
                }
                if((v3 & 16) != 0) {
                    v5 = I.contentColorFor-ek8zF_U(v10, ((s)o1), v4 >> 9 & 14);
                    v4 &= 0xFFFF1FFF;
                }
                f2 = (v3 & 0x20) == 0 ? f : s0.INSTANCE.getModalDrawerElevation-D9Ej5fM();
                if((v3 & 0x40) != 0) {
                    p11 = s0.INSTANCE.getWindowInsets(((s)o1), 6);
                    v4 &= 0xFFC7FFFF;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v3 & 4) != 0) {
                    v4 &= -897;
                }
                if((v3 & 8) != 0) {
                    v4 &= 0xFFFFE3FF;
                }
                if((v3 & 16) != 0) {
                    v4 &= 0xFFFF1FFF;
                }
                if((v3 & 0x40) != 0) {
                    v4 &= 0xFFC7FFFF;
                }
                v10 = v;
                w2 = w0;
                w12 = w10;
                f2 = f;
            }
            ((s)o1).endDefaults();
            NavigationDrawer_androidKt.DrawerPredictiveBackHandler(drawerState0, b.rememberComposableLambda(0x5C86DF91, true, new q(p11, w2, w12, v10, v5, f2, q0) {
                final q $content;
                final long $drawerContainerColor;
                final long $drawerContentColor;
                final w1 $drawerShape;
                final float $drawerTonalElevation;
                final w $modifier;
                final p1 $windowInsets;

                {
                    this.$windowInsets = p10;
                    this.$modifier = w0;
                    this.$drawerShape = w10;
                    this.$drawerContainerColor = v;
                    this.$drawerContentColor = v1;
                    this.$drawerTonalElevation = f;
                    this.$content = q0;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((t0)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(t0 t00, o o0, int v) {
                    int v1 = (v & 6) == 0 ? v | (((s)o0).changed(t00) ? 4 : 2) : v;
                    if((v1 & 19) == 18 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    NavigationDrawerKt.DrawerSheet-7zSek6w(t00, this.$windowInsets, this.$modifier, this.$drawerShape, this.$drawerContainerColor, this.$drawerContentColor, this.$drawerTonalElevation, this.$content, o0, v1 & 14, 0);
                }
            }, ((s)o1), 54), ((s)o1), v4 & 14 | 0x30);
            f1 = f2;
            p12 = p11;
            w1 = w2;
            w11 = w12;
            v8 = v10;
            v9 = v5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            v8 = v;
            p12 = p11;
            w1 = w0;
            w11 = w10;
            v9 = v5;
            f1 = f;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(drawerState0, w1, w11, v8, v9, f1, p12, q0, v2, v3) {
                final int $$changed;
                final int $$default;
                final q $content;
                final long $drawerContainerColor;
                final long $drawerContentColor;
                final w1 $drawerShape;
                final DrawerState $drawerState;
                final float $drawerTonalElevation;
                final w $modifier;
                final p1 $windowInsets;

                {
                    this.$drawerState = drawerState0;
                    this.$modifier = w0;
                    this.$drawerShape = w10;
                    this.$drawerContainerColor = v;
                    this.$drawerContentColor = v1;
                    this.$drawerTonalElevation = f;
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
                    NavigationDrawerKt.ModalDrawerSheet-Snr_uVM(this.$drawerState, this.$modifier, this.$drawerShape, this.$drawerContainerColor, this.$drawerContentColor, this.$drawerTonalElevation, this.$windowInsets, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void ModalDrawerSheet-afqeVBk(w w0, w1 w10, long v, long v1, float f, p1 p10, q q0, o o0, int v2, int v3) {
        p1 p11;
        float f1;
        long v11;
        long v10;
        w1 w12;
        w w1;
        p1 p12;
        float f2;
        long v12;
        w w2;
        int v9;
        long v8;
        int v7;
        long v6;
        int v5;
        w1 w11;
        int v4;
        o o1 = ((s)o0).startRestartGroup(1001163336);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v2 & 0x30) == 0) {
            if((v3 & 2) == 0) {
                w11 = w10;
                v5 = ((s)o1).changed(w11) ? 0x20 : 16;
            }
            else {
                w11 = w10;
                v5 = 16;
            }
            v4 |= v5;
        }
        else {
            w11 = w10;
        }
        if((v2 & 0x180) == 0) {
            if((v3 & 4) == 0) {
                v6 = v;
                v7 = ((s)o1).changed(v6) ? 0x100 : 0x80;
            }
            else {
                v6 = v;
                v7 = 0x80;
            }
            v4 |= v7;
        }
        else {
            v6 = v;
        }
        if((v2 & 0xC00) == 0) {
            if((v3 & 8) == 0) {
                v8 = v1;
                v9 = ((s)o1).changed(v8) ? 0x800 : 0x400;
            }
            else {
                v8 = v1;
                v9 = 0x400;
            }
            v4 |= v9;
        }
        else {
            v8 = v1;
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
        }
        else if((v2 & 0x6000) == 0) {
            v4 |= (((s)o1).changed(f) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v2) == 0) {
            v4 |= ((v3 & 0x20) != 0 || !((s)o1).changed(p10) ? 0x10000 : 0x20000);
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v4 |= (((s)o1).changedInstance(q0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v4) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v3 & 1) == 0 ? w0 : w.Companion;
                if((v3 & 2) != 0) {
                    w11 = s0.INSTANCE.getShape(((s)o1), 6);
                    v4 &= 0xFFFFFF8F;
                }
                if((v3 & 4) != 0) {
                    v6 = s0.INSTANCE.getModalContainerColor(((s)o1), 6);
                    v4 &= -897;
                }
                if((v3 & 8) != 0) {
                    v8 = I.contentColorFor-ek8zF_U(v6, ((s)o1), v4 >> 6 & 14);
                    v4 &= 0xFFFFE3FF;
                }
                f2 = (v3 & 16) == 0 ? f : s0.INSTANCE.getModalDrawerElevation-D9Ej5fM();
                if((v3 & 0x20) == 0) {
                    v12 = v8;
                    p12 = p10;
                }
                else {
                    p12 = s0.INSTANCE.getWindowInsets(((s)o1), 6);
                    v4 &= 0xFFF8FFFF;
                    v12 = v8;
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
                if((v3 & 8) != 0) {
                    v4 &= 0xFFFFE3FF;
                }
                if((v3 & 0x20) != 0) {
                    v4 &= 0xFFF8FFFF;
                }
                w2 = w0;
                v12 = v8;
                f2 = f;
                p12 = p10;
            }
            ((s)o1).endDefaults();
            NavigationDrawerKt.DrawerSheet-7zSek6w(null, p12, w2, w11, v6, v12, f2, q0, ((s)o1), 6 | v4 >> 12 & 0x70 | v4 << 6 & 0x380 | v4 << 6 & 0x1C00 | 0xE000 & v4 << 6 | 0x70000 & v4 << 6 | v4 << 6 & 0x380000 | v4 << 3 & 0x1C00000, 0);
            w1 = w2;
            w12 = w11;
            v10 = v6;
            p11 = p12;
            f1 = f2;
            v11 = v12;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            w12 = w11;
            v10 = v6;
            v11 = v8;
            f1 = f;
            p11 = p10;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, w12, v10, v11, f1, p11, q0, v2, v3) {
                final int $$changed;
                final int $$default;
                final q $content;
                final long $drawerContainerColor;
                final long $drawerContentColor;
                final w1 $drawerShape;
                final float $drawerTonalElevation;
                final w $modifier;
                final p1 $windowInsets;

                {
                    this.$modifier = w0;
                    this.$drawerShape = w10;
                    this.$drawerContainerColor = v;
                    this.$drawerContentColor = v1;
                    this.$drawerTonalElevation = f;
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
                    NavigationDrawerKt.ModalDrawerSheet-afqeVBk(this.$modifier, this.$drawerShape, this.$drawerContainerColor, this.$drawerContentColor, this.$drawerTonalElevation, this.$windowInsets, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void ModalNavigationDrawer-FHprtrg(p p0, w w0, DrawerState drawerState0, boolean z, long v, p p1, o o0, int v1, int v2) {
        w w1;
        long v8;
        boolean z2;
        z0 z00;
        boolean z4;
        D0 d00;
        w w2;
        int v7;
        long v6;
        int v5;
        boolean z1;
        int v4;
        DrawerState drawerState1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(-1169303680);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changedInstance(p0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            if((v2 & 4) == 0) {
                drawerState1 = drawerState0;
                v4 = ((s)o1).changed(drawerState1) ? 0x100 : 0x80;
            }
            else {
                drawerState1 = drawerState0;
                v4 = 0x80;
            }
            v3 |= v4;
        }
        else {
            drawerState1 = drawerState0;
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
            z1 = z;
        }
        else if((v1 & 0xC00) == 0) {
            z1 = z;
            v3 |= (((s)o1).changed(z1) ? 0x800 : 0x400);
        }
        else {
            z1 = z;
        }
        if((v1 & 0x6000) == 0) {
            if((v2 & 16) == 0) {
                v5 = v2 & 2;
                v6 = v;
                v7 = ((s)o1).changed(v6) ? 0x4000 : 0x2000;
            }
            else {
                v5 = v2 & 2;
                v6 = v;
                v7 = 0x2000;
            }
            v3 |= v7;
        }
        else {
            v5 = v2 & 2;
            v6 = v;
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v1 & 0x30000) == 0) {
            v3 |= (((s)o1).changedInstance(p1) ? 0x20000 : 0x10000);
        }
        if((74899 & v3) != 74898 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            s0.startDefaults();
            if((v1 & 1) == 0 || s0.getDefaultsInvalid()) {
                w2 = v5 == 0 ? w0 : w.Companion;
                if((v2 & 4) != 0) {
                    v3 &= -897;
                    drawerState1 = NavigationDrawerKt.rememberDrawerState(DrawerValue.Closed, null, s0, 6, 2);
                }
                if((v2 & 8) != 0) {
                    z1 = true;
                }
                if((v2 & 16) != 0) {
                    v6 = s0.INSTANCE.getScrimColor(s0, 6);
                    v3 &= 0xFFFF1FFF;
                }
            }
            else {
                s0.skipToGroupEnd();
                if((v2 & 4) != 0) {
                    v3 &= -897;
                }
                if((v2 & 16) != 0) {
                    v3 &= 0xFFFF1FFF;
                }
                w2 = w0;
            }
            s0.endDefaults();
            Object object0 = s0.rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = B.e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, s0), s0);
            }
            V v9 = ((androidx.compose.runtime.I)object0).getCoroutineScope();
            String s1 = P.getString-2EP1pXo(C.navigation_menu, s0, 0);
            e e0 = (e)s0.consume(CompositionLocalsKt.getLocalDensity());
            Object object1 = s0.rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                s0.updateRememberedValue(object1);
            }
            boolean z3 = s0.changed(e0);
            Object object2 = s0.rememberedValue();
            if(z3 || object2 == n0.getEmpty()) {
                object2 = U0.mutableFloatStateOf(0.0f);
                s0.updateRememberedValue(object2);
            }
            int v10 = v3 & 0x380 ^ 0x180;
            if(v10 > 0x100 && s0.changed(drawerState1)) {
                d00 = (D0)object1;
                z4 = true;
            }
            else {
                d00 = (D0)object1;
                z4 = (v3 & 0x180) == 0x100;
            }
            boolean z5 = s0.changed(e0);
            Object object3 = s0.rememberedValue();
            if((z4 | z5) != 0 || object3 == n0.getEmpty()) {
                object3 = new a(drawerState1, e0) {
                    final e $density;
                    final DrawerState $drawerState;

                    {
                        this.$drawerState = drawerState0;
                        this.$density = e0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        this.$drawerState.setDensity$material3_release(this.$density);
                    }
                };
                s0.updateRememberedValue(object3);
            }
            EffectsKt.SideEffect(((a)object3), s0, 0);
            boolean z6 = s0.consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl;
            w w3 = AnchoredDraggableKt.anchoredDraggable$default(SizeKt.fillMaxSize$default(w2, 0.0f, 1, null), drawerState1.getAnchoredDraggableState$material3_release(), Orientation.Horizontal, z1, z6, null, 16, null);
            d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v11 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w4 = androidx.compose.ui.n.materializeModifier(s0, w3);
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
            p p2 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting()) {
                z00 = (z0)object2;
                z.w(v11, s0, v11, p2);
            }
            else {
                Object object4 = s0.rememberedValue();
                z00 = (z0)object2;
                if(!A.areEqual(object4, v11)) {
                    z.w(v11, s0, v11, p2);
                }
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            t t0 = w.Companion;
            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v12 = k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w5 = androidx.compose.ui.n.materializeModifier(s0, t0);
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
            p p3 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v12)) {
                z.w(v12, s0, v12, p3);
            }
            Updater.set-impl(s0, w5, f1.getSetModifier());
            p1.invoke(s0, ((int)(v3 >> 15 & 14)));
            s0.endNode();
            boolean z7 = drawerState1.isOpen();
            int v13 = (v10 <= 0x100 || !s0.changed(drawerState1)) && (v3 & 0x180) != 0x100 ? 0 : 1;
            boolean z8 = s0.changedInstance(v9);
            Object object5 = s0.rememberedValue();
            if((((v3 & 0x1C00) == 0x800 ? 1 : 0) | v13 | z8) != 0 || object5 == n0.getEmpty()) {
                object5 = new a(z1, drawerState1, v9) {
                    final DrawerState $drawerState;
                    final boolean $gesturesEnabled;
                    final V $scope;

                    {
                        this.$gesturesEnabled = z;
                        this.$drawerState = drawerState0;
                        this.$scope = v0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        if(this.$gesturesEnabled && ((Boolean)this.$drawerState.getAnchoredDraggableState$material3_release().getConfirmValueChange$material3_release().invoke(DrawerValue.Closed)).booleanValue()) {
                            androidx.compose.material3.NavigationDrawerKt.ModalNavigationDrawer.2.2.1.1 navigationDrawerKt$ModalNavigationDrawer$2$2$1$10 = new p(null) {
                                final DrawerState $drawerState;
                                int label;

                                {
                                    this.$drawerState = drawerState0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                    return new androidx.compose.material3.NavigationDrawerKt.ModalNavigationDrawer.2.2.1.1(this.$drawerState, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                                }

                                public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                    return ((androidx.compose.material3.NavigationDrawerKt.ModalNavigationDrawer.2.2.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            r.throwOnFailure(object0);
                                            this.label = 1;
                                            return this.$drawerState.close(this) == object1 ? object1 : L.INSTANCE;
                                        }
                                        case 1: {
                                            r.throwOnFailure(object0);
                                            return L.INSTANCE;
                                        }
                                        default: {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                    }
                                }
                            };
                            kotlinx.coroutines.l.launch$default(this.$scope, null, null, navigationDrawerKt$ModalNavigationDrawer$2$2$1$10, 3, null);
                        }
                    }
                };
                s0.updateRememberedValue(object5);
            }
            boolean z9 = s0.changed(z00);
            boolean z10 = v10 > 0x100 && s0.changed(drawerState1) || (v3 & 0x180) == 0x100;
            Object object6 = s0.rememberedValue();
            if((z9 | z10) != 0 || object6 == n0.getEmpty()) {
                object6 = new a(0.0f, drawerState1, z00) {
                    final DrawerState $drawerState;
                    final float $maxValue;
                    final z0 $minValue$delegate;

                    {
                        this.$maxValue = f;
                        this.$drawerState = drawerState0;
                        this.$minValue$delegate = z00;
                        super(0);
                    }

                    public final Float invoke() {
                        float f = NavigationDrawerKt.access$ModalNavigationDrawer_FHprtrg$lambda$5(this.$minValue$delegate);
                        float f1 = this.$drawerState.requireOffset$material3_release();
                        return NavigationDrawerKt.access$calculateFraction(f, this.$maxValue, f1);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                };
                s0.updateRememberedValue(object6);
            }
            NavigationDrawerKt.a(z7, ((a)object5), ((a)object6), v6, s0, v3 >> 3 & 0x1C00);
            boolean z11 = v10 > 0x100 && s0.changed(drawerState1) || (v3 & 0x180) == 0x100;
            Object object7 = s0.rememberedValue();
            if(z11 || object7 == n0.getEmpty()) {
                object7 = new l(drawerState1) {
                    final DrawerState $drawerState;

                    {
                        this.$drawerState = drawerState0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return u.box-impl(this.invoke-Bjo55l4(((e)object0)));
                    }

                    public final long invoke-Bjo55l4(e e0) {
                        float f = this.$drawerState.getCurrentOffset();
                        DrawerState drawerState0 = this.$drawerState;
                        if(!Float.isNaN(f)) {
                            return v.IntOffset(W7.d.roundToInt(f), 0);
                        }
                        return drawerState0.isOpen() ? v.IntOffset(0, 0) : v.IntOffset(-e0.roundToPx-0680j_4(s0.INSTANCE.getMaximumDrawerWidth-D9Ej5fM()), 0);
                    }
                };
                s0.updateRememberedValue(object7);
            }
            w w6 = OffsetKt.offset(t0, ((l)object7));
            boolean z12 = s0.changed(s1);
            boolean z13 = v10 > 0x100 && s0.changed(drawerState1) || (v3 & 0x180) == 0x100;
            boolean z14 = s0.changedInstance(v9);
            Object object8 = s0.rememberedValue();
            if((z12 | z13 | z14) != 0 || object8 == n0.getEmpty()) {
                object8 = new l(s1, drawerState1, v9) {
                    final DrawerState $drawerState;
                    final String $navigationMenu;
                    final V $scope;

                    {
                        this.$navigationMenu = s;
                        this.$drawerState = drawerState0;
                        this.$scope = v0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.ui.semantics.w)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.semantics.w w0) {
                        SemanticsPropertiesKt.setPaneTitle(w0, this.$navigationMenu);
                        if(this.$drawerState.isOpen()) {
                            SemanticsPropertiesKt.dismiss$default(w0, null, new a(this.$scope) {
                                final DrawerState $drawerState;
                                final V $scope;

                                {
                                    this.$drawerState = drawerState0;
                                    this.$scope = v0;
                                    super(0);
                                }

                                public final Boolean invoke() {
                                    if(((Boolean)this.$drawerState.getAnchoredDraggableState$material3_release().getConfirmValueChange$material3_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                        androidx.compose.material3.NavigationDrawerKt.ModalNavigationDrawer.2.5.1.1.1 navigationDrawerKt$ModalNavigationDrawer$2$5$1$1$10 = new p(null) {
                                            final DrawerState $drawerState;
                                            int label;

                                            {
                                                this.$drawerState = drawerState0;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                                return new androidx.compose.material3.NavigationDrawerKt.ModalNavigationDrawer.2.5.1.1.1(this.$drawerState, d0);
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                                            }

                                            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                                return ((androidx.compose.material3.NavigationDrawerKt.ModalNavigationDrawer.2.5.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                                switch(this.label) {
                                                    case 0: {
                                                        r.throwOnFailure(object0);
                                                        this.label = 1;
                                                        return this.$drawerState.close(this) == object1 ? object1 : L.INSTANCE;
                                                    }
                                                    case 1: {
                                                        r.throwOnFailure(object0);
                                                        return L.INSTANCE;
                                                    }
                                                    default: {
                                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                    }
                                                }
                                            }
                                        };
                                        kotlinx.coroutines.l.launch$default(this.$scope, null, null, navigationDrawerKt$ModalNavigationDrawer$2$5$1$1$10, 3, null);
                                    }
                                    return true;
                                }

                                @Override  // U7.a
                                public Object invoke() {
                                    return this.invoke();
                                }
                            }, 1, null);
                        }
                    }
                };
                s0.updateRememberedValue(object8);
            }
            w w7 = androidx.compose.ui.semantics.q.semantics$default(w6, false, ((l)object8), 1, null);
            boolean z15 = v10 > 0x100 && s0.changed(drawerState1) || (v3 & 0x180) == 0x100;
            boolean z16 = s0.changed(z00);
            Object object9 = s0.rememberedValue();
            if((z16 | z15) != 0 || object9 == n0.getEmpty()) {
                object9 = new NavigationDrawerKt.ModalNavigationDrawer.2.6.1(drawerState1, d00, z00);
                s0.updateRememberedValue(object9);
            }
            int v14 = k.getCurrentCompositeKeyHash(s0, 0);
            F f3 = s0.getCurrentCompositionLocalMap();
            w w8 = androidx.compose.ui.n.materializeModifier(s0, w7);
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
            p p4 = z.e(f1, s0, ((n0)object9), s0, f3);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v14)) {
                z.w(v14, s0, v14, p4);
            }
            Updater.set-impl(s0, w8, f1.getSetModifier());
            p0.invoke(s0, ((int)(((v3 & 14) << 6 & 0x380 | 6) >> 6 & 14)));
            s0.endNode();
            s0.endNode();
            z2 = z1;
            w1 = w2;
            v8 = v6;
        }
        else {
            ((s)o1).skipToGroupEnd();
            z2 = z1;
            v8 = v6;
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(p0, w1, drawerState1, z2, v8, p1, v1, v2) {
                final int $$changed;
                final int $$default;
                final p $content;
                final p $drawerContent;
                final DrawerState $drawerState;
                final boolean $gesturesEnabled;
                final w $modifier;
                final long $scrimColor;

                {
                    this.$drawerContent = p0;
                    this.$modifier = w0;
                    this.$drawerState = drawerState0;
                    this.$gesturesEnabled = z;
                    this.$scrimColor = v;
                    this.$content = p1;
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
                    NavigationDrawerKt.ModalNavigationDrawer-FHprtrg(this.$drawerContent, this.$modifier, this.$drawerState, this.$gesturesEnabled, this.$scrimColor, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void NavigationDrawerItem(p p0, boolean z, a a0, w w0, p p1, p p2, w1 w10, t1 t10, androidx.compose.foundation.interaction.o o0, o o1, int v, int v1) {
        t1 t11;
        w1 w12;
        p p6;
        p p5;
        w w1;
        androidx.compose.foundation.interaction.o o3;
        w w2;
        w1 w13;
        p p8;
        p p7;
        int v4;
        androidx.compose.foundation.interaction.o o4;
        t1 t12;
        int v3;
        w1 w11;
        p p4;
        p p3;
        int v2;
        o o2 = ((s)o1).startRestartGroup(0xB23CFA91);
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
            v2 |= (((s)o2).changed(z) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o2).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o2).changed(w0) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            p3 = p1;
        }
        else if((v & 0x6000) == 0) {
            p3 = p1;
            v2 |= (((s)o2).changedInstance(p3) ? 0x4000 : 0x2000);
        }
        else {
            p3 = p1;
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
            p4 = p2;
        }
        else if((0x30000 & v) == 0) {
            p4 = p2;
            v2 |= (((s)o2).changedInstance(p4) ? 0x20000 : 0x10000);
        }
        else {
            p4 = p2;
        }
        if((0x180000 & v) == 0) {
            if((v1 & 0x40) == 0) {
                w11 = w10;
                v3 = ((s)o2).changed(w11) ? 0x100000 : 0x80000;
            }
            else {
                w11 = w10;
                v3 = 0x80000;
            }
            v2 |= v3;
        }
        else {
            w11 = w10;
        }
        if((0xC00000 & v) == 0) {
            v2 |= ((v1 & 0x80) != 0 || !((s)o2).changed(t10) ? 0x400000 : 0x800000);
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
                w w3 = (v1 & 8) == 0 ? w0 : w.Companion;
                if((v1 & 16) != 0) {
                    p3 = null;
                }
                if((v1 & 0x20) != 0) {
                    p4 = null;
                }
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                    w11 = f2.getValue(G.F.INSTANCE.getActiveIndicatorShape(), ((s)o2), 6);
                }
                if((v1 & 0x80) == 0) {
                    t12 = t10;
                }
                else {
                    t12 = androidx.compose.material3.u1.INSTANCE.colors-oq7We08(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, ((s)o2), 0x6000000, 0xFF);
                    v2 &= 0xFE3FFFFF;
                }
                if((v1 & 0x100) == 0) {
                    o4 = o0;
                    v4 = v2;
                    w2 = w3;
                }
                else {
                    v4 = v2;
                    w2 = w3;
                    o4 = null;
                }
                p7 = p3;
                p8 = p4;
                w13 = w11;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                if((v1 & 0x80) != 0) {
                    v2 &= 0xFE3FFFFF;
                }
                t12 = t10;
                o4 = o0;
                v4 = v2;
                p7 = p3;
                p8 = p4;
                w13 = w11;
                w2 = w0;
            }
            ((s)o2).endDefaults();
            SurfaceKt.Surface-d85dljk(z, a0, SizeKt.fillMaxWidth$default(SizeKt.heightIn-VpY3zN4$default(androidx.compose.ui.semantics.q.semantics$default(w2, false, androidx.compose.material3.NavigationDrawerKt.NavigationDrawerItem.1.INSTANCE, 1, null), G.F.INSTANCE.getActiveIndicatorHeight-D9Ej5fM(), 0.0f, 2, null), 0.0f, 1, null), false, w13, ((b0)((m0)t12).containerColor(z, ((s)o2), v4 >> 3 & 14 | v4 >> 18 & 0x70).getValue()).unbox-impl(), 0L, 0.0f, 0.0f, null, o4, b.rememberComposableLambda(0xB69E1A7, true, new p(p7, ((m0)t12), z, p8, p0) {
                final p $badge;
                final t1 $colors;
                final p $icon;
                final p $label;
                final boolean $selected;

                {
                    this.$icon = p0;
                    this.$colors = t10;
                    this.$selected = z;
                    this.$badge = p1;
                    this.$label = p2;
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
                    w w0 = PaddingKt.padding-qDBjuR0$default(t0, 16.0f, 0.0f, 24.0f, 0.0f, 10, null);
                    d d0 = g.Companion;
                    p p0 = this.$icon;
                    t1 t10 = this.$colors;
                    boolean z = this.$selected;
                    p p1 = this.$badge;
                    p p2 = this.$label;
                    n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), d0.getCenterVertically(), o0, 0x30);
                    int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                    s s0 = (s)o0;
                    F f0 = s0.getCurrentCompositionLocalMap();
                    w w1 = androidx.compose.ui.n.materializeModifier(s0, w0);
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
                    p p3 = z.e(f1, s0, n00, s0, f0);
                    if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v1)) {
                        z.w(v1, s0, v1, p3);
                    }
                    Updater.set-impl(s0, w1, f1.getSetModifier());
                    Y0 y00 = Y0.INSTANCE;
                    s0.startReplaceGroup(-449396056);
                    if(p0 != null) {
                        CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(b0.box-impl(((b0)((m0)t10).iconColor(z, s0, 0).getValue()).unbox-impl())), p0, s0, a1.$stable);
                        i1.Spacer(SizeKt.width-3ABfNKs(t0, 12.0f), s0, 6);
                    }
                    s0.endReplaceGroup();
                    w w2 = X0.weight$default(y00, t0, 1.0f, false, 2, null);
                    n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                    int v2 = k.getCurrentCompositeKeyHash(s0, 0);
                    F f2 = s0.getCurrentCompositionLocalMap();
                    w w3 = androidx.compose.ui.n.materializeModifier(s0, w2);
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
                    p p4 = z.e(f1, s0, n01, s0, f2);
                    if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                        z.w(v2, s0, v2, p4);
                    }
                    Updater.set-impl(s0, w3, f1.getSetModifier());
                    CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(b0.box-impl(((b0)((m0)t10).textColor(z, s0, 0).getValue()).unbox-impl())), p2, s0, a1.$stable);
                    s0.endNode();
                    s0.startReplaceGroup(0xE536FD2D);
                    if(p1 != null) {
                        i1.Spacer(SizeKt.width-3ABfNKs(t0, 12.0f), s0, 6);
                        CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(b0.box-impl(((b0)((m0)t10).badgeColor(z, s0, 0).getValue()).unbox-impl())), p1, s0, 8);
                    }
                    boolean z1 = !z.B(s0);
                }
            }, ((s)o2), 54), ((s)o2), v4 >> 3 & 0x7E | v4 >> 6 & 0xE000, v4 >> 24 & 14 | 0x30, 968);
            p5 = p7;
            p6 = p8;
            w12 = w13;
            o3 = o4;
            w1 = w2;
            t11 = (m0)t12;
        }
        else {
            ((s)o2).skipToGroupEnd();
            o3 = o0;
            w1 = w0;
            p5 = p3;
            p6 = p4;
            w12 = w11;
            t11 = t10;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(p0, z, a0, w1, p5, p6, w12, t11, o3, v, v1) {
                final int $$changed;
                final int $$default;
                final p $badge;
                final t1 $colors;
                final p $icon;
                final androidx.compose.foundation.interaction.o $interactionSource;
                final p $label;
                final w $modifier;
                final a $onClick;
                final boolean $selected;
                final w1 $shape;

                {
                    this.$label = p0;
                    this.$selected = z;
                    this.$onClick = a0;
                    this.$modifier = w0;
                    this.$icon = p1;
                    this.$badge = p2;
                    this.$shape = w10;
                    this.$colors = t10;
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
                    NavigationDrawerKt.NavigationDrawerItem(this.$label, this.$selected, this.$onClick, this.$modifier, this.$icon, this.$badge, this.$shape, this.$colors, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.NavigationDrawerKt.NavigationDrawerItem.1 extends Lambda implements l {
            public static final androidx.compose.material3.NavigationDrawerKt.NavigationDrawerItem.1 INSTANCE;

            static {
                androidx.compose.material3.NavigationDrawerKt.NavigationDrawerItem.1.INSTANCE = new androidx.compose.material3.NavigationDrawerKt.NavigationDrawerItem.1();
            }

            public androidx.compose.material3.NavigationDrawerKt.NavigationDrawerItem.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.semantics.w)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.w w0) {
                SemanticsPropertiesKt.setRole-kuIjeqM(w0, androidx.compose.ui.semantics.l.Companion.getTab-o7Vup1c());
            }
        }

    }

    public static final void PermanentDrawerSheet-afqeVBk(w w0, w1 w10, long v, long v1, float f, p1 p10, q q0, o o0, int v2, int v3) {
        w1 w12;
        w w1;
        float f2;
        p1 p11;
        w w2;
        p1 p12;
        float f1;
        int v8;
        long v7;
        int v6;
        long v5;
        w1 w11;
        int v4;
        o o1 = ((s)o0).startRestartGroup(0x98AF20E7);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
            w11 = w10;
        }
        else if((v2 & 0x30) == 0) {
            w11 = w10;
            v4 |= (((s)o1).changed(w11) ? 0x20 : 16);
        }
        else {
            w11 = w10;
        }
        if((v2 & 0x180) == 0) {
            if((v3 & 4) == 0) {
                v5 = v;
                v6 = ((s)o1).changed(v5) ? 0x100 : 0x80;
            }
            else {
                v5 = v;
                v6 = 0x80;
            }
            v4 |= v6;
        }
        else {
            v5 = v;
        }
        if((v2 & 0xC00) == 0) {
            if((v3 & 8) == 0) {
                v7 = v1;
                v8 = ((s)o1).changed(v7) ? 0x800 : 0x400;
            }
            else {
                v7 = v1;
                v8 = 0x400;
            }
            v4 |= v8;
        }
        else {
            v7 = v1;
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
            f1 = f;
        }
        else if((v2 & 0x6000) == 0) {
            f1 = f;
            v4 |= (((s)o1).changed(f1) ? 0x4000 : 0x2000);
        }
        else {
            f1 = f;
        }
        if((0x30000 & v2) == 0) {
            v4 |= ((v3 & 0x20) != 0 || !((s)o1).changed(p10) ? 0x10000 : 0x20000);
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v4 |= (((s)o1).changedInstance(q0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v4) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v3 & 1) == 0 ? w0 : w.Companion;
                if((v3 & 2) != 0) {
                    w11 = m1.getRectangleShape();
                }
                if((v3 & 4) != 0) {
                    v5 = s0.INSTANCE.getStandardContainerColor(((s)o1), 6);
                    v4 &= -897;
                }
                if((v3 & 8) != 0) {
                    v7 = I.contentColorFor-ek8zF_U(v5, ((s)o1), v4 >> 6 & 14);
                    v4 &= 0xFFFFE3FF;
                }
                if((v3 & 16) != 0) {
                    f1 = s0.INSTANCE.getPermanentDrawerElevation-D9Ej5fM();
                }
                if((v3 & 0x20) == 0) {
                    p12 = p10;
                }
                else {
                    p12 = s0.INSTANCE.getWindowInsets(((s)o1), 6);
                    v4 &= 0xFFF8FFFF;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v3 & 4) != 0) {
                    v4 &= -897;
                }
                if((v3 & 8) != 0) {
                    v4 &= 0xFFFFE3FF;
                }
                if((v3 & 0x20) != 0) {
                    v4 &= 0xFFF8FFFF;
                }
                p12 = p10;
                w2 = w0;
            }
            ((s)o1).endDefaults();
            String s = P.getString-2EP1pXo(C.navigation_menu, ((s)o1), 0);
            boolean z = ((s)o1).changed(s);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new l(s) {
                    final String $navigationMenu;

                    {
                        this.$navigationMenu = s;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.ui.semantics.w)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.semantics.w w0) {
                        SemanticsPropertiesKt.setPaneTitle(w0, this.$navigationMenu);
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            NavigationDrawerKt.DrawerSheet-7zSek6w(null, p12, androidx.compose.ui.semantics.q.semantics$default(w2, false, ((l)object0), 1, null), w11, v5, v7, f1, q0, ((s)o1), v4 >> 12 & 0x70 | 6 | v4 << 6 & 0x1C00 | 0xE000 & v4 << 6 | 0x70000 & v4 << 6 | v4 << 6 & 0x380000 | v4 << 3 & 0x1C00000, 0);
            p11 = p12;
            w1 = w2;
            w12 = w11;
            f2 = f1;
        }
        else {
            ((s)o1).skipToGroupEnd();
            p11 = p10;
            f2 = f1;
            w1 = w0;
            w12 = w11;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, w12, v5, v7, f2, p11, q0, v2, v3) {
                final int $$changed;
                final int $$default;
                final q $content;
                final long $drawerContainerColor;
                final long $drawerContentColor;
                final w1 $drawerShape;
                final float $drawerTonalElevation;
                final w $modifier;
                final p1 $windowInsets;

                {
                    this.$modifier = w0;
                    this.$drawerShape = w10;
                    this.$drawerContainerColor = v;
                    this.$drawerContentColor = v1;
                    this.$drawerTonalElevation = f;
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
                    NavigationDrawerKt.PermanentDrawerSheet-afqeVBk(this.$modifier, this.$drawerShape, this.$drawerContainerColor, this.$drawerContentColor, this.$drawerTonalElevation, this.$windowInsets, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void PermanentNavigationDrawer(p p0, w w0, p p1, o o0, int v, int v1) {
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xEF7FB3A8);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(p0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(p1) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 2) == 0 ? w0 : w.Companion;
            w w3 = SizeKt.fillMaxSize$default(w2, 0.0f, 1, null);
            d d0 = g.Companion;
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), d0.getTop(), o1, 0);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            s s0 = (s)o1;
            F f0 = s0.getCurrentCompositionLocalMap();
            w w4 = androidx.compose.ui.n.materializeModifier(s0, w3);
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
            p p2 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p2);
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            p0.invoke(s0, ((int)(v2 & 14)));
            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v4 = k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w5 = androidx.compose.ui.n.materializeModifier(s0, w.Companion);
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
            p p3 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p3);
            }
            Updater.set-impl(s0, w5, f1.getSetModifier());
            p1.invoke(s0, ((int)(v2 >> 6 & 14)));
            s0.endNode();
            s0.endNode();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(p0, w1, p1, v, v1) {
                final int $$changed;
                final int $$default;
                final p $content;
                final p $drawerContent;
                final w $modifier;

                {
                    this.$drawerContent = p0;
                    this.$modifier = w0;
                    this.$content = p1;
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
                    NavigationDrawerKt.PermanentNavigationDrawer(this.$drawerContent, this.$modifier, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void a(boolean z, a a0, a a1, long v, o o0, int v1) {
        w w1;
        o o1 = ((s)o0).startRestartGroup(2106487387);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(a1) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            String s = P.getString-2EP1pXo(C.close_drawer, o1, 0);
            ((s)o1).startReplaceGroup(0x959EFA1D);
            if(z) {
                t t0 = w.Companion;
                Object object0 = ((s)o1).rememberedValue();
                if((v2 & 0x70) == 0x20 || object0 == o.Companion.getEmpty()) {
                    object0 = new NavigationDrawerKt.Scrim.dismissDrawer.1.1(a0, null);
                    ((s)o1).updateRememberedValue(object0);
                }
                w w0 = Q.pointerInput(t0, a0, ((p)object0));
                boolean z1 = ((s)o1).changed(s);
                Object object1 = ((s)o1).rememberedValue();
                if(((v2 & 0x70) == 0x20 | z1) != 0 || object1 == o.Companion.getEmpty()) {
                    object1 = new NavigationDrawerKt.Scrim.dismissDrawer.2.1(s, a0);
                    ((s)o1).updateRememberedValue(object1);
                }
                w1 = androidx.compose.ui.semantics.q.semantics(w0, true, ((l)object1));
            }
            else {
                w1 = w.Companion;
            }
            ((s)o1).endReplaceGroup();
            w w2 = SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null).then(w1);
            Object object2 = ((s)o1).rememberedValue();
            if((((v2 & 0x1C00) == 0x800 ? 1 : 0) | ((v2 & 0x380) == 0x100 ? 1 : 0)) != 0 || object2 == o.Companion.getEmpty()) {
                object2 = new NavigationDrawerKt.Scrim.1.1(v, a1);
                ((s)o1).updateRememberedValue(object2);
            }
            CanvasKt.Canvas(w2, ((l)object2), ((s)o1), 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new NavigationDrawerKt.Scrim.2(z, a0, a1, v, v1));
        }
    }

    public static final boolean access$DismissibleNavigationDrawer$lambda$16(D0 d00) {
        return ((Boolean)d00.getValue()).booleanValue();
    }

    public static final void access$DismissibleNavigationDrawer$lambda$17(D0 d00, boolean z) {
        d00.setValue(Boolean.valueOf(z));
    }

    public static final boolean access$ModalNavigationDrawer_FHprtrg$lambda$2(D0 d00) {
        return ((Boolean)d00.getValue()).booleanValue();
    }

    public static final void access$ModalNavigationDrawer_FHprtrg$lambda$3(D0 d00, boolean z) {
        d00.setValue(Boolean.valueOf(z));
    }

    public static final float access$ModalNavigationDrawer_FHprtrg$lambda$5(z0 z00) {
        return z00.getFloatValue();
    }

    public static final void access$ModalNavigationDrawer_FHprtrg$lambda$6(z0 z00, float f) {
        z00.setFloatValue(f);
    }

    public static final void access$Scrim-Bx497Mc(boolean z, a a0, a a1, long v, o o0, int v1) {
        NavigationDrawerKt.a(z, a0, a1, v, o0, v1);
    }

    public static final float access$calculateFraction(float f, float f1, float f2) {
        return B.coerceIn((f2 - f) / (f1 - f), 0.0f, 1.0f);
    }

    public static final float access$calculatePredictiveBackScaleX(x0 x00, t0 t00) {
        float f = O.r.getWidth-impl(((q1)x00).getSize-NH-jbRc());
        if(!Float.isNaN(f) && f != 0.0f) {
            return t00.getSwipeEdgeMatchesDrawer() ? 1.0f + t00.getScaleXDistance() * 1.0f / f : 1.0f + t00.getScaleXDistance() * -1.0f / f;
        }
        return 1.0f;
    }

    public static final float access$calculatePredictiveBackScaleY(x0 x00, t0 t00) {
        float f = O.r.getHeight-impl(((q1)x00).getSize-NH-jbRc());
        return Float.isNaN(f) || f == 0.0f ? 1.0f : 1.0f - t00.getScaleYDistance() / f;
    }

    public static final E0 access$getAnimationSpec$p() {
        return NavigationDrawerKt.c;
    }

    public static final float access$getDrawerPositionalThreshold$p() [...] // Inlined contents

    public static final float access$getDrawerVelocityThreshold$p() {
        return NavigationDrawerKt.a;
    }

    public static final float access$getMinimumDrawerWidth$p() {
        return NavigationDrawerKt.b;
    }

    public static final w access$predictiveBackDrawerChild(w w0, t0 t00, boolean z) {
        return w0.graphicsLayer(w0, new NavigationDrawerKt.predictiveBackDrawerChild.1(t00, z));
    }

    public static final DrawerState rememberDrawerState(DrawerValue drawerValue0, l l0, o o0, int v, int v1) {
        if((v1 & 2) != 0) {
            l0 = androidx.compose.material3.NavigationDrawerKt.rememberDrawerState.1.INSTANCE;
        }
        int v2 = 0;
        i i0 = DrawerState.Companion.Saver(l0);
        int v3 = ((v & 14 ^ 6) <= 4 || !((s)o0).changed(drawerValue0)) && (v & 6) != 4 ? 0 : 1;
        if((v & 0x70 ^ 0x30) > 0x20 && ((s)o0).changed(l0) || (v & 0x30) == 0x20) {
            v2 = 1;
        }
        Object object0 = ((s)o0).rememberedValue();
        if((v3 | v2) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new a(drawerValue0, l0) {
                final l $confirmStateChange;
                final DrawerValue $initialValue;

                {
                    this.$initialValue = drawerValue0;
                    this.$confirmStateChange = l0;
                    super(0);
                }

                public final DrawerState invoke() {
                    return new DrawerState(this.$initialValue, this.$confirmStateChange);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
            ((s)o0).updateRememberedValue(object0);
        }
        return (DrawerState)RememberSaveableKt.rememberSaveable(new Object[0], i0, null, ((a)object0), ((s)o0), 0, 4);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.NavigationDrawerKt.rememberDrawerState.1 extends Lambda implements l {
            public static final androidx.compose.material3.NavigationDrawerKt.rememberDrawerState.1 INSTANCE;

            static {
                androidx.compose.material3.NavigationDrawerKt.rememberDrawerState.1.INSTANCE = new androidx.compose.material3.NavigationDrawerKt.rememberDrawerState.1();
            }

            public androidx.compose.material3.NavigationDrawerKt.rememberDrawerState.1() {
                super(1);
            }

            public final Boolean invoke(DrawerValue drawerValue0) {
                return true;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((DrawerValue)object0));
            }
        }

    }
}

