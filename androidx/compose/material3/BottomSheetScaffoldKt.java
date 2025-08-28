package androidx.compose.material3;

import B.e;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.animation.j0;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.internal.AnchoredDraggableKt;
import androidx.compose.material3.internal.AnchoredDraggableState;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.w0;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;

public abstract class BottomSheetScaffoldKt {
    public static final void BottomSheetScaffold-sdMYb0k(q q0, w w0, m m0, float f, float f1, w1 w10, long v, long v1, float f2, float f3, p p0, boolean z, p p1, q q1, long v2, long v3, q q2, o o0, int v4, int v5, int v6) {
        float f7;
        q q4;
        long v19;
        long v18;
        p p3;
        boolean z1;
        p p2;
        float f6;
        long v17;
        long v16;
        w1 w11;
        float f5;
        float f4;
        m m1;
        w w1;
        p p5;
        long v23;
        w w2;
        q q5;
        int v22;
        int v21;
        p p4;
        boolean z2;
        float f11;
        float f10;
        long v20;
        w1 w12;
        float f9;
        float f8;
        m m2;
        long v25;
        float f14;
        int v24;
        m m3;
        w w4;
        int v15;
        int v14;
        q q3;
        int v13;
        int v12;
        int v10;
        int v7;
        o o1 = ((s)o0).startRestartGroup(0xA52AC359);
        if((v6 & 1) == 0) {
            v7 = (v4 & 6) == 0 ? (((s)o1).changedInstance(q0) ? 4 : 2) | v4 : v4;
        }
        else {
            v7 = v4 | 6;
        }
        if((v6 & 2) != 0) {
            v7 |= 0x30;
        }
        else if((v4 & 0x30) == 0) {
            v7 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v4 & 0x180) == 0) {
            v7 |= ((v6 & 4) != 0 || !((s)o1).changed(m0) ? 0x80 : 0x100);
        }
        int v8 = 0x400;
        if((v6 & 8) != 0) {
            v7 |= 0xC00;
        }
        else if((v4 & 0xC00) == 0) {
            v7 |= (((s)o1).changed(f) ? 0x800 : 0x400);
        }
        int v9 = 0x2000;
        if((v6 & 16) != 0) {
            v7 |= 0x6000;
        }
        else if((v4 & 0x6000) == 0) {
            v7 |= (((s)o1).changed(f1) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v4) == 0) {
            v7 |= ((v6 & 0x20) != 0 || !((s)o1).changed(w10) ? 0x10000 : 0x20000);
        }
        if((v4 & 0x180000) == 0) {
            v7 |= ((v6 & 0x40) != 0 || !((s)o1).changed(v) ? 0x80000 : 0x100000);
        }
        if((0xC00000 & v4) == 0) {
            v7 |= ((v6 & 0x80) != 0 || !((s)o1).changed(v1) ? 0x400000 : 0x800000);
        }
        if((v6 & 0x100) != 0) {
            v7 |= 0x6000000;
        }
        else if((v4 & 0x6000000) == 0) {
            v7 |= (((s)o1).changed(f2) ? 0x4000000 : 0x2000000);
        }
        if((v6 & 0x200) != 0) {
            v7 |= 0x30000000;
        }
        else if((v4 & 0x30000000) == 0) {
            v7 |= (((s)o1).changed(f3) ? 0x20000000 : 0x10000000);
        }
        if((v6 & 0x400) == 0) {
            v10 = (v5 & 6) == 0 ? v5 | (((s)o1).changedInstance(p0) ? 4 : 2) : v5;
        }
        else {
            v10 = v5 | 6;
        }
        if((v6 & 0x800) != 0) {
            v10 |= 0x30;
        }
        else if((v5 & 0x30) == 0) {
            v10 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        int v11 = v10;
        if((v6 & 0x1000) != 0) {
            v11 |= 0x180;
            v12 = v6 & 0x1000;
        }
        else if((v5 & 0x180) == 0) {
            v12 = v6 & 0x1000;
            v11 |= (((s)o1).changedInstance(p1) ? 0x100 : 0x80);
        }
        else {
            v12 = v6 & 0x1000;
        }
        if((v6 & 0x2000) != 0) {
            v11 |= 0xC00;
            v13 = v6 & 0x2000;
            q3 = q1;
        }
        else if((v5 & 0xC00) == 0) {
            v13 = v6 & 0x2000;
            q3 = q1;
            if(((s)o1).changedInstance(q3)) {
                v8 = 0x800;
            }
            v11 |= v8;
        }
        else {
            v13 = v6 & 0x2000;
            q3 = q1;
        }
        if((v5 & 0x6000) == 0) {
            if((v6 & 0x4000) == 0) {
                v14 = v6 & 0x800;
                v15 = v6 & 0x100;
                if(((s)o1).changed(v2)) {
                    v9 = 0x4000;
                }
            }
            else {
                v14 = v6 & 0x800;
                v15 = v6 & 0x100;
            }
            v11 |= v9;
        }
        else {
            v14 = v6 & 0x800;
            v15 = v6 & 0x100;
        }
        if((0x30000 & v5) == 0) {
            v11 |= ((v6 & 0x8000) != 0 || !((s)o1).changed(v3) ? 0x10000 : 0x20000);
        }
        if((v6 & 0x10000) != 0) {
            v11 |= 0x180000;
        }
        else if((0x180000 & v5) == 0) {
            v11 |= (((s)o1).changedInstance(q2) ? 0x100000 : 0x80000);
        }
        if((306783379 & v7) != 306783378 || (0x92493 & v11) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v4 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v6 & 2) == 0 ? w0 : w.Companion;
                if((v6 & 4) == 0) {
                    w4 = w3;
                    m3 = m0;
                }
                else {
                    w4 = w3;
                    m3 = BottomSheetScaffoldKt.rememberBottomSheetScaffoldState(null, null, ((s)o1), 0, 3);
                    v7 &= -897;
                }
                f8 = (v6 & 8) == 0 ? f : BottomSheetDefaults.INSTANCE.getSheetPeekHeight-D9Ej5fM();
                float f12 = (v6 & 16) == 0 ? f1 : BottomSheetDefaults.INSTANCE.getSheetMaxWidth-D9Ej5fM();
                if((v6 & 0x20) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = BottomSheetDefaults.INSTANCE.getExpandedShape(((s)o1), 6);
                    v7 &= 0xFFF8FFFF;
                }
                if((v6 & 0x40) == 0) {
                    v24 = v11;
                    v23 = v;
                }
                else {
                    v7 &= 0xFFC7FFFF;
                    v24 = v11;
                    v23 = BottomSheetDefaults.INSTANCE.getContainerColor(((s)o1), 6);
                }
                if((v6 & 0x80) == 0) {
                    v20 = v1;
                }
                else {
                    v20 = I.contentColorFor-ek8zF_U(v23, ((s)o1), v7 >> 18 & 14);
                    v7 &= 0xFE3FFFFF;
                }
                f10 = v15 == 0 ? f2 : 0.0f;
                float f13 = (v6 & 0x200) == 0 ? f3 : BottomSheetDefaults.INSTANCE.getElevation-D9Ej5fM();
                p p6 = (v6 & 0x400) == 0 ? p0 : L.INSTANCE.getLambda-1$material3_release();
                z2 = v14 == 0 ? z : true;
                p4 = v12 == 0 ? p1 : null;
                if(v13 != 0) {
                    q3 = L.INSTANCE.getLambda-2$material3_release();
                }
                if((v6 & 0x4000) == 0) {
                    f14 = f13;
                    v25 = v2;
                }
                else {
                    f14 = f13;
                    v25 = W0.INSTANCE.getColorScheme(((s)o1), 6).getSurface-0d7_KjU();
                    v24 &= 0xFFFF1FFF;
                }
                if((v6 & 0x8000) == 0) {
                    v21 = v7;
                    f11 = f14;
                    v19 = v3;
                    v18 = v25;
                    v22 = v24;
                    q5 = q3;
                    m2 = m3;
                    w2 = w4;
                    f9 = f12;
                    p5 = p6;
                }
                else {
                    v21 = v7;
                    f11 = f14;
                    v22 = v24 & 0xFFF8FFFF;
                    q5 = q3;
                    v19 = I.contentColorFor-ek8zF_U(v25, ((s)o1), v24 >> 12 & 14);
                    f9 = f12;
                    p5 = p6;
                    v18 = v25;
                    m2 = m3;
                    w2 = w4;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v6 & 4) != 0) {
                    v7 &= -897;
                }
                if((v6 & 0x20) != 0) {
                    v7 &= 0xFFF8FFFF;
                }
                if((v6 & 0x40) != 0) {
                    v7 &= 0xFFC7FFFF;
                }
                if((v6 & 0x80) != 0) {
                    v7 &= 0xFE3FFFFF;
                }
                if((v6 & 0x4000) != 0) {
                    v11 &= 0xFFFF1FFF;
                }
                if((v6 & 0x8000) != 0) {
                    v11 &= 0xFFF8FFFF;
                }
                m2 = m0;
                f8 = f;
                f9 = f1;
                w12 = w10;
                v20 = v1;
                f10 = f2;
                f11 = f3;
                z2 = z;
                p4 = p1;
                v18 = v2;
                v19 = v3;
                v21 = v7;
                v22 = v11;
                q5 = q3;
                w2 = w0;
                v23 = v;
                p5 = p0;
            }
            ((s)o1).endDefaults();
            SheetState sheetState0 = m2.getBottomSheetState();
            a a0 = b.rememberComposableLambda(0xE496C680, true, new p(q2, f8) {
                final q $content;
                final float $sheetPeekHeight;

                {
                    this.$content = q0;
                    this.$sheetPeekHeight = f;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return kotlin.L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    O0 o00 = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, this.$sheetPeekHeight, 7, null);
                    this.$content.invoke(o00, o0, 0);
                }
            }, ((s)o1), 54);
            boolean z3 = true;
            a a1 = b.rememberComposableLambda(0x74EFCE1F, true, new p(m2, f8, f9, z2, w12, v23, v20, f10, f11, p5, q0) {
                final m $scaffoldState;
                final long $sheetContainerColor;
                final q $sheetContent;
                final long $sheetContentColor;
                final p $sheetDragHandle;
                final float $sheetMaxWidth;
                final float $sheetPeekHeight;
                final float $sheetShadowElevation;
                final w1 $sheetShape;
                final boolean $sheetSwipeEnabled;
                final float $sheetTonalElevation;

                {
                    this.$scaffoldState = m0;
                    this.$sheetPeekHeight = f;
                    this.$sheetMaxWidth = f1;
                    this.$sheetSwipeEnabled = z;
                    this.$sheetShape = w10;
                    this.$sheetContainerColor = v;
                    this.$sheetContentColor = v1;
                    this.$sheetTonalElevation = f2;
                    this.$sheetShadowElevation = f3;
                    this.$sheetDragHandle = p0;
                    this.$sheetContent = q0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return kotlin.L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    BottomSheetScaffoldKt.access$StandardBottomSheet-w7I5h1o(this.$scaffoldState.getBottomSheetState(), this.$sheetPeekHeight, this.$sheetMaxWidth, this.$sheetSwipeEnabled, this.$sheetShape, this.$sheetContainerColor, this.$sheetContentColor, this.$sheetTonalElevation, this.$sheetShadowElevation, this.$sheetDragHandle, this.$sheetContent, o0, 0, 0);
                }
            }, ((s)o1), 54);
            a a2 = b.rememberComposableLambda(88659390, true, new p(q5, m2) {
                final m $scaffoldState;
                final q $snackbarHost;

                {
                    this.$snackbarHost = q0;
                    this.$scaffoldState = m0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return kotlin.L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    this.$snackbarHost.invoke(this.$scaffoldState.getSnackbarHostState(), o0, 0);
                }
            }, ((s)o1), 54);
            if(((v21 & 0x380 ^ 0x180) <= 0x100 || !((s)o1).changed(m2)) && (v21 & 0x180) != 0x100) {
                z3 = false;
            }
            Object object0 = ((s)o1).rememberedValue();
            if(z3 || object0 == o.Companion.getEmpty()) {
                object0 = new U7.a(m2) {
                    final m $scaffoldState;

                    {
                        this.$scaffoldState = m0;
                        super(0);
                    }

                    public final Float invoke() {
                        return this.$scaffoldState.getBottomSheetState().requireOffset();
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            BottomSheetScaffoldKt.a(w2, p4, a0, a1, a2, ((U7.a)object0), sheetState0, v18, v19, ((s)o1), v21 >> 3 & 14 | 0x6D80 | v22 >> 3 & 0x70 | 0x1C00000 & v22 << 9 | v22 << 9 & 0xE000000);
            m1 = m2;
            f4 = f8;
            w11 = w12;
            v16 = v23;
            p2 = p5;
            z1 = z2;
            p3 = p4;
            v17 = v20;
            w1 = w2;
            f7 = f10;
            q4 = q5;
            f5 = f9;
            f6 = f11;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            m1 = m0;
            f4 = f;
            f5 = f1;
            w11 = w10;
            v16 = v;
            v17 = v1;
            f6 = f3;
            p2 = p0;
            z1 = z;
            p3 = p1;
            v18 = v2;
            v19 = v3;
            q4 = q3;
            f7 = f2;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(q0, w1, m1, f4, f5, w11, v16, v17, f7, f6, p2, z1, p3, q4, v18, v19, q2, v4, v5, v6) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final long $containerColor;
                final q $content;
                final long $contentColor;
                final w $modifier;
                final m $scaffoldState;
                final long $sheetContainerColor;
                final q $sheetContent;
                final long $sheetContentColor;
                final p $sheetDragHandle;
                final float $sheetMaxWidth;
                final float $sheetPeekHeight;
                final float $sheetShadowElevation;
                final w1 $sheetShape;
                final boolean $sheetSwipeEnabled;
                final float $sheetTonalElevation;
                final q $snackbarHost;
                final p $topBar;

                {
                    this.$sheetContent = q0;
                    this.$modifier = w0;
                    this.$scaffoldState = m0;
                    this.$sheetPeekHeight = f;
                    this.$sheetMaxWidth = f1;
                    this.$sheetShape = w10;
                    this.$sheetContainerColor = v;
                    this.$sheetContentColor = v1;
                    this.$sheetTonalElevation = f2;
                    this.$sheetShadowElevation = f3;
                    this.$sheetDragHandle = p0;
                    this.$sheetSwipeEnabled = z;
                    this.$topBar = p1;
                    this.$snackbarHost = q1;
                    this.$containerColor = v2;
                    this.$contentColor = v3;
                    this.$content = q2;
                    this.$$changed = v4;
                    this.$$changed1 = v5;
                    this.$$default = v6;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return kotlin.L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    BottomSheetScaffoldKt.BottomSheetScaffold-sdMYb0k(this.$sheetContent, this.$modifier, this.$scaffoldState, this.$sheetPeekHeight, this.$sheetMaxWidth, this.$sheetShape, this.$sheetContainerColor, this.$sheetContentColor, this.$sheetTonalElevation, this.$sheetShadowElevation, this.$sheetDragHandle, this.$sheetSwipeEnabled, this.$topBar, this.$snackbarHost, this.$containerColor, this.$contentColor, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final void a(w w0, p p0, p p1, p p2, p p3, U7.a a0, SheetState sheetState0, long v, long v1, o o0, int v2) {
        o o1 = ((s)o0).startRestartGroup(0x9D9475D4);
        int v3 = (v2 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        if((v2 & 0x30) == 0) {
            v3 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v3 |= (((s)o1).changedInstance(p1) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            v3 |= (((s)o1).changedInstance(p2) ? 0x800 : 0x400);
        }
        if((v2 & 0x6000) == 0) {
            v3 |= (((s)o1).changedInstance(p3) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v2) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v2) == 0) {
            v3 |= (((s)o1).changed(sheetState0) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v2) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v2) == 0) {
            v3 |= (((s)o1).changed(v1) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v3) != 0x2492492 || !((s)o1).getSkipping()) {
            int v4 = 1;
            List list0 = h0.listOf(new p[]{(p0 == null ? L.INSTANCE.getLambda-3$material3_release() : p0), b.rememberComposableLambda(0x17C7B382, true, new BottomSheetScaffoldKt.BottomSheetScaffoldLayout.1(w0, v, v1, p1), o1, 54), p2, p3});
            if((0x70000 & v3) != 0x20000) {
                v4 = 0;
            }
            Object object0 = ((s)o1).rememberedValue();
            if((((0x380000 & v3) == 0x100000 ? 1 : 0) | v4) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new BottomSheetScaffoldKt.BottomSheetScaffoldLayout.2.1(sheetState0, a0);
                ((s)o1).updateRememberedValue(object0);
            }
            t t0 = w.Companion;
            p p4 = LayoutKt.combineAsVirtualLayouts(list0);
            boolean z = ((s)o1).changed(((w0)object0));
            Object object1 = ((s)o1).rememberedValue();
            if(z || object1 == o.Companion.getEmpty()) {
                object1 = y0.createMeasurePolicy(((w0)object0));
                ((s)o1).updateRememberedValue(object1);
            }
            int v5 = k.getCurrentCompositeKeyHash(((s)o1), 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((s)o1), t0);
            f f1 = g.Companion;
            U7.a a1 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a1);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p5 = z.e(f1, o2, ((n0)object1), o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v5)) {
                z.w(v5, ((s)o2), v5, p5);
            }
            boolean z1 = !j0.A(p4, ((s)o1), e.g(f1, ((s)o2), w1, 0));
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new BottomSheetScaffoldKt.BottomSheetScaffoldLayout.3(w0, p0, p1, p2, p3, a0, sheetState0, v, v1, v2));
        }
    }

    public static final void access$BottomSheetScaffoldLayout-2E65NiM(w w0, p p0, p p1, p p2, p p3, U7.a a0, SheetState sheetState0, long v, long v1, o o0, int v2) {
        BottomSheetScaffoldKt.a(w0, p0, p1, p2, p3, a0, sheetState0, v, v1, o0, v2);
    }

    public static final void access$StandardBottomSheet-w7I5h1o(SheetState sheetState0, float f, float f1, boolean z, w1 w10, long v, long v1, float f2, float f3, p p0, q q0, o o0, int v2, int v3) {
        w w0;
        o o1 = ((s)o0).startRestartGroup(0x2B00B886);
        int v4 = (v2 & 6) == 0 ? (((s)o1).changed(sheetState0) ? 4 : 2) | v2 : v2;
        if((v2 & 0x30) == 0) {
            v4 |= (((s)o1).changed(f) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v4 |= (((s)o1).changed(f1) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            v4 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v2 & 0x6000) == 0) {
            v4 |= (((s)o1).changed(w10) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v2) == 0) {
            v4 |= (((s)o1).changed(v) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v2) == 0) {
            v4 |= (((s)o1).changed(v1) ? 0x100000 : 0x80000);
        }
        if((v2 & 0xC00000) == 0) {
            v4 |= (((s)o1).changed(f2) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v2) == 0) {
            v4 |= (((s)o1).changed(f3) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v2) == 0) {
            v4 |= (((s)o1).changedInstance(p0) ? 0x20000000 : 0x10000000);
        }
        if((v4 & 306783379) != 306783378 || (((v3 & 6) == 0 ? v3 | (((s)o1).changedInstance(q0) ? 4 : 2) : v3) & 3) != 2 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).rememberedValue();
            androidx.compose.runtime.n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((s)o1)), ((s)o1));
            }
            V v5 = ((androidx.compose.runtime.I)object0).getCoroutineScope();
            Orientation orientation0 = Orientation.Vertical;
            float f4 = ((g0.e)((s)o1).consume(CompositionLocalsKt.getLocalDensity())).toPx-0680j_4(f);
            ((s)o1).startReplaceGroup(0x92D3D384);
            if(z) {
                t t0 = w.Companion;
                boolean z1 = ((s)o1).changed(sheetState0.getAnchoredDraggableState$material3_release());
                Object object1 = ((s)o1).rememberedValue();
                if(z1 || object1 == n0.getEmpty()) {
                    object1 = SheetDefaultsKt.ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(sheetState0, orientation0, new BottomSheetScaffoldKt.StandardBottomSheet.nestedScroll.1.1(v5, sheetState0));
                    ((s)o1).updateRememberedValue(object1);
                }
                w0 = androidx.compose.ui.input.nestedscroll.b.nestedScroll$default(t0, ((androidx.compose.ui.input.nestedscroll.a)object1), null, 2, null);
            }
            else {
                w0 = w.Companion;
            }
            ((s)o1).endReplaceGroup();
            w w1 = SizeKt.requiredHeightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(w.Companion, 0.0f, f1, 1, null), 0.0f, 1, null), f, 0.0f, 2, null).then(w0);
            AnchoredDraggableState anchoredDraggableState0 = sheetState0.getAnchoredDraggableState$material3_release();
            boolean z2 = ((s)o1).changed(f4);
            Object object2 = ((s)o1).rememberedValue();
            if(((v4 & 14) == 4 | z2) != 0 || object2 == n0.getEmpty()) {
                object2 = new BottomSheetScaffoldKt.StandardBottomSheet.1.1(sheetState0, f4);
                ((s)o1).updateRememberedValue(object2);
            }
            SurfaceKt.Surface-T9BRK9s(AnchoredDraggableKt.anchoredDraggable$default(AnchoredDraggableKt.draggableAnchors(w1, anchoredDraggableState0, orientation0, ((p)object2)), sheetState0.getAnchoredDraggableState$material3_release(), orientation0, z, false, null, 24, null), w10, v, v1, f2, f3, null, b.rememberComposableLambda(390720907, true, new BottomSheetScaffoldKt.StandardBottomSheet.2(p0, sheetState0, z, v5, q0), ((s)o1), 54), ((s)o1), v4 >> 9 & 0x70 | 0xC00000 | v4 >> 9 & 0x380 | v4 >> 9 & 0x1C00 | 0xE000 & v4 >> 9 | v4 >> 9 & 0x70000, 0x40);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new BottomSheetScaffoldKt.StandardBottomSheet.3(sheetState0, f, f1, z, w10, v, v1, f2, f3, p0, q0, v2, v3));
        }
    }

    public static final m rememberBottomSheetScaffoldState(SheetState sheetState0, SnackbarHostState snackbarHostState0, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            sheetState0 = BottomSheetScaffoldKt.rememberStandardBottomSheetState(null, null, false, o0, 0, 7);
        }
        if((v1 & 2) != 0) {
            Object object0 = ((s)o0).rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = new SnackbarHostState();
                ((s)o0).updateRememberedValue(object0);
            }
            snackbarHostState0 = (SnackbarHostState)object0;
        }
        int v2 = 0;
        int v3 = ((v & 14 ^ 6) <= 4 || !((s)o0).changed(sheetState0)) && (v & 6) != 4 ? 0 : 1;
        if((v & 0x70 ^ 0x30) > 0x20 && ((s)o0).changed(snackbarHostState0) || (v & 0x30) == 0x20) {
            v2 = 1;
        }
        Object object1 = ((s)o0).rememberedValue();
        if((v3 | v2) != 0 || object1 == o.Companion.getEmpty()) {
            object1 = new m(sheetState0, snackbarHostState0);
            ((s)o0).updateRememberedValue(object1);
        }
        return (m)object1;
    }

    public static final SheetState rememberStandardBottomSheetState(SheetValue sheetValue0, l l0, boolean z, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            sheetValue0 = SheetValue.PartiallyExpanded;
        }
        if((v1 & 2) != 0) {
            l0 = androidx.compose.material3.BottomSheetScaffoldKt.rememberStandardBottomSheetState.1.INSTANCE;
        }
        if((v1 & 4) != 0) {
            z = true;
        }
        return SheetDefaultsKt.rememberSheetState(false, l0, sheetValue0, z, o0, v & 0x70 | v << 6 & 0x380 | v << 3 & 0x1C00, 1);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.BottomSheetScaffoldKt.rememberStandardBottomSheetState.1 extends Lambda implements l {
            public static final androidx.compose.material3.BottomSheetScaffoldKt.rememberStandardBottomSheetState.1 INSTANCE;

            static {
                androidx.compose.material3.BottomSheetScaffoldKt.rememberStandardBottomSheetState.1.INSTANCE = new androidx.compose.material3.BottomSheetScaffoldKt.rememberStandardBottomSheetState.1();
            }

            public androidx.compose.material3.BottomSheetScaffoldKt.rememberStandardBottomSheetState.1() {
                super(1);
            }

            public final Boolean invoke(SheetValue sheetValue0) {
                return true;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((SheetValue)object0));
            }
        }

    }
}

