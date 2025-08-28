package androidx.compose.material3;

import G.c;
import G.h0;
import G.i0;
import G.k0;
import U7.l;
import U7.p;
import U7.q;
import Z7.B;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.animation.core.e;
import androidx.compose.animation.core.h;
import androidx.compose.animation.core.x;
import androidx.compose.animation.core.z;
import androidx.compose.animation.e0;
import androidx.compose.foundation.gestures.D;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.layout.p1;
import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.P;
import androidx.compose.ui.layout.W;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import g0.J;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.FloatRef;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.r;
import kotlinx.coroutines.V;

public abstract class AppBarKt {
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final x e;
    public static final float f;
    public static final float g;
    public static final float h;
    public static final float i;

    static {
        AppBarKt.a = 4.0f;
        AppBarKt.b = 4.0f;
        AppBarKt.c = 12.0f;
        AppBarKt.d = 8.0f;
        AppBarKt.e = new x(0.8f, 0.0f, 0.8f, 0.15f);
        AppBarKt.f = 24.0f;
        AppBarKt.g = 28.0f;
        AppBarKt.h = 4.0f;
        AppBarKt.i = 12.0f;
    }

    public static final void BottomAppBar-1oL4kX8(w w0, long v, long v1, float f, O0 o00, p1 p10, q q0, o o0, int v2, int v3) {
        int v9;
        p1 p11;
        O0 o01;
        float f1;
        int v8;
        long v7;
        int v6;
        long v5;
        w w1;
        int v4;
        o o1 = ((s)o0).startRestartGroup(-1391700845);
        if((v3 & 1) != 0) {
            v4 = v2 | 6;
            w1 = w0;
        }
        else if((v2 & 6) == 0) {
            w1 = w0;
            v4 = (((s)o1).changed(w1) ? 4 : 2) | v2;
        }
        else {
            w1 = w0;
            v4 = v2;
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
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
            o01 = o00;
        }
        else if((v2 & 0x6000) == 0) {
            o01 = o00;
            v4 |= (((s)o1).changed(o01) ? 0x4000 : 0x2000);
        }
        else {
            o01 = o00;
        }
        if((0x30000 & v2) == 0) {
            if((v3 & 0x20) == 0) {
                p11 = p10;
                v9 = ((s)o1).changed(p11) ? 0x20000 : 0x10000;
            }
            else {
                p11 = p10;
                v9 = 0x10000;
            }
            v4 |= v9;
        }
        else {
            p11 = p10;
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
                if((v3 & 1) != 0) {
                    w1 = w.Companion;
                }
                if((v3 & 2) != 0) {
                    v5 = BottomAppBarDefaults.INSTANCE.getContainerColor(((s)o1), 6);
                    v4 &= 0xFFFFFF8F;
                }
                if((v3 & 4) != 0) {
                    v7 = I.contentColorFor-ek8zF_U(v5, ((s)o1), v4 >> 3 & 14);
                    v4 &= -897;
                }
                if((v3 & 8) != 0) {
                    f1 = BottomAppBarDefaults.INSTANCE.getContainerElevation-D9Ej5fM();
                }
                if((v3 & 16) != 0) {
                    o01 = BottomAppBarDefaults.INSTANCE.getContentPadding();
                }
                if((v3 & 0x20) != 0) {
                    v4 &= 0xFFF8FFFF;
                    p11 = BottomAppBarDefaults.INSTANCE.getWindowInsets(((s)o1), 6);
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
                if((v3 & 0x20) != 0) {
                    v4 &= 0xFFF8FFFF;
                }
            }
            ((s)o1).endDefaults();
            AppBarKt.BottomAppBar-e-3WI5M(w1, v5, v7, f1, o01, p11, null, q0, ((s)o1), v4 & 14 | 0x180000 | v4 & 0x70 | v4 & 0x380 | v4 & 0x1C00 | 0xE000 & v4 | 0x70000 & v4 | v4 << 3 & 0x1C00000, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, v5, v7, f1, o01, p11, q0, v2, v3) {
                final int $$changed;
                final int $$default;
                final long $containerColor;
                final q $content;
                final long $contentColor;
                final O0 $contentPadding;
                final w $modifier;
                final float $tonalElevation;
                final p1 $windowInsets;

                {
                    this.$modifier = w0;
                    this.$containerColor = v;
                    this.$contentColor = v1;
                    this.$tonalElevation = f;
                    this.$contentPadding = o00;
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
                    AppBarKt.BottomAppBar-1oL4kX8(this.$modifier, this.$containerColor, this.$contentColor, this.$tonalElevation, this.$contentPadding, this.$windowInsets, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void BottomAppBar-Snr_uVM(q q0, w w0, p p0, long v, long v1, float f, O0 o00, p1 p10, o o0, int v2, int v3) {
        p1 p11;
        O0 o01;
        float f1;
        long v8;
        long v7;
        p p1;
        w w1;
        float f2;
        int v11;
        long v10;
        long v9;
        p p2;
        w w2;
        O0 o02;
        int v6;
        long v5;
        int v4;
        o o1 = ((s)o0).startRestartGroup(0x7FA857C1);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changedInstance(q0) ? 4 : 2) | v2 : v2;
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
            v4 |= (((s)o1).changedInstance(p0) ? 0x100 : 0x80);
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
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v4 |= (((s)o1).changed(o00) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v2) == 0) {
            v4 |= ((v3 & 0x80) != 0 || !((s)o1).changed(p10) ? 0x400000 : 0x800000);
        }
        if((0x492493 & v4) != 4793490 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v3 & 2) == 0 ? w0 : w.Companion;
                p2 = (v3 & 4) == 0 ? p0 : null;
                if((v3 & 8) == 0) {
                    v9 = v;
                }
                else {
                    v9 = BottomAppBarDefaults.INSTANCE.getContainerColor(((s)o1), 6);
                    v4 &= 0xFFFFE3FF;
                }
                if((v3 & 16) != 0) {
                    v5 = I.contentColorFor-ek8zF_U(v9, ((s)o1), v4 >> 9 & 14);
                    v4 &= 0xFFFF1FFF;
                }
                float f3 = (v3 & 0x20) == 0 ? f : BottomAppBarDefaults.INSTANCE.getContainerElevation-D9Ej5fM();
                o02 = (v3 & 0x40) == 0 ? o00 : BottomAppBarDefaults.INSTANCE.getContentPadding();
                if((v3 & 0x80) == 0) {
                    p11 = p10;
                }
                else {
                    v4 &= 0xFE3FFFFF;
                    p11 = BottomAppBarDefaults.INSTANCE.getWindowInsets(((s)o1), 6);
                }
                v11 = v4;
                f2 = f3;
                v10 = v5;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v3 & 8) != 0) {
                    v4 &= 0xFFFFE3FF;
                }
                if((v3 & 16) != 0) {
                    v4 &= 0xFFFF1FFF;
                }
                if((v3 & 0x80) != 0) {
                    v4 &= 0xFE3FFFFF;
                }
                o02 = o00;
                w2 = w0;
                p2 = p0;
                v9 = v;
                v10 = v5;
                p11 = p10;
                v11 = v4;
                f2 = f;
            }
            ((s)o1).endDefaults();
            AppBarKt.BottomAppBar-qhFBPw4(q0, w2, p2, v9, v10, f2, o02, p11, null, ((s)o1), v11 & 14 | 0x6000000 | v11 & 0x70 | v11 & 0x380 | v11 & 0x1C00 | 0xE000 & v11 | 0x70000 & v11 | 0x380000 & v11 | v11 & 0x1C00000, 0);
            f1 = f2;
            w1 = w2;
            p1 = p2;
            o01 = o02;
            v8 = v10;
            v7 = v9;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            p1 = p0;
            v7 = v;
            v8 = v5;
            f1 = f;
            o01 = o00;
            p11 = p10;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(q0, w1, p1, v7, v8, f1, o01, p11, v2, v3) {
                final int $$changed;
                final int $$default;
                final q $actions;
                final long $containerColor;
                final long $contentColor;
                final O0 $contentPadding;
                final p $floatingActionButton;
                final w $modifier;
                final float $tonalElevation;
                final p1 $windowInsets;

                {
                    this.$actions = q0;
                    this.$modifier = w0;
                    this.$floatingActionButton = p0;
                    this.$containerColor = v;
                    this.$contentColor = v1;
                    this.$tonalElevation = f;
                    this.$contentPadding = o00;
                    this.$windowInsets = p10;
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
                    AppBarKt.BottomAppBar-Snr_uVM(this.$actions, this.$modifier, this.$floatingActionButton, this.$containerColor, this.$contentColor, this.$tonalElevation, this.$contentPadding, this.$windowInsets, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void BottomAppBar-e-3WI5M(w w0, long v, long v1, float f, O0 o00, p1 p10, g g0, q q0, o o0, int v2, int v3) {
        g g1;
        p1 p11;
        O0 o01;
        float f1;
        long v8;
        long v7;
        w w1;
        w w3;
        p1 p12;
        long v10;
        float f2;
        int v9;
        g g2;
        O0 o02;
        w w2;
        int v11;
        int v6;
        long v5;
        int v4;
        o o1 = ((s)o0).startRestartGroup(0x192DE775);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v2 & 0x30) == 0) {
            v4 |= ((v3 & 2) != 0 || !((s)o1).changed(v) ? 16 : 0x20);
        }
        if((v2 & 0x180) == 0) {
            if((v3 & 4) == 0) {
                v5 = v1;
                v6 = ((s)o1).changed(v5) ? 0x100 : 0x80;
            }
            else {
                v5 = v1;
                v6 = 0x80;
            }
            v4 |= v6;
        }
        else {
            v5 = v1;
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
        }
        else if((v2 & 0xC00) == 0) {
            v4 |= (((s)o1).changed(f) ? 0x800 : 0x400);
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
        }
        else if((v2 & 0x6000) == 0) {
            v4 |= (((s)o1).changed(o00) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v2) == 0) {
            v4 |= ((v3 & 0x20) != 0 || !((s)o1).changed(p10) ? 0x10000 : 0x20000);
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v4 |= (((s)o1).changed(g0) ? 0x100000 : 0x80000);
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
                w2 = (v3 & 1) == 0 ? w0 : w.Companion;
                if((v3 & 2) == 0) {
                    v11 = v4;
                    v10 = v;
                }
                else {
                    v11 = v4 & 0xFFFFFF8F;
                    v10 = BottomAppBarDefaults.INSTANCE.getContainerColor(((s)o1), 6);
                }
                if((v3 & 4) != 0) {
                    v5 = I.contentColorFor-ek8zF_U(v10, ((s)o1), v11 >> 3 & 14);
                    v11 &= -897;
                }
                f2 = (v3 & 8) == 0 ? f : BottomAppBarDefaults.INSTANCE.getContainerElevation-D9Ej5fM();
                o02 = (v3 & 16) == 0 ? o00 : BottomAppBarDefaults.INSTANCE.getContentPadding();
                if((v3 & 0x20) == 0) {
                    p12 = p10;
                }
                else {
                    p12 = BottomAppBarDefaults.INSTANCE.getWindowInsets(((s)o1), 6);
                    v11 &= 0xFFF8FFFF;
                }
                if((v3 & 0x40) == 0) {
                    v9 = v11;
                    g2 = g0;
                }
                else {
                    v9 = v11;
                    g2 = null;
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
                if((v3 & 0x20) != 0) {
                    v4 &= 0xFFF8FFFF;
                }
                w2 = w0;
                o02 = o00;
                g2 = g0;
                v9 = v4;
                f2 = f;
                v10 = v;
                p12 = p10;
            }
            ((s)o1).endDefaults();
            ((s)o1).startReplaceGroup(1393560009);
            if(g2 == null || ((ExitAlwaysScrollBehavior)g2).isPinned()) {
                w3 = w.Companion;
            }
            else {
                t t0 = w.Companion;
                Orientation orientation0 = Orientation.Vertical;
                Object object0 = ((s)o1).rememberedValue();
                if((v9 & 0x380000) == 0x100000 || object0 == o.Companion.getEmpty()) {
                    object0 = new l(g2) {
                        final g $scrollBehavior;

                        {
                            this.$scrollBehavior = g0;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((Number)object0).floatValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(float f) {
                            j j0 = (j)((ExitAlwaysScrollBehavior)this.$scrollBehavior).getState();
                            j0.setHeightOffset(j0.getHeightOffset() - f);
                        }
                    };
                    ((s)o1).updateRememberedValue(object0);
                }
                D d0 = DraggableKt.rememberDraggableState(((l)object0), ((s)o1), 0);
                Object object1 = ((s)o1).rememberedValue();
                if((v9 & 0x380000) == 0x100000 || object1 == o.Companion.getEmpty()) {
                    object1 = new q(g2, null) {
                        final g $scrollBehavior;
                        float F$0;
                        int label;

                        {
                            this.$scrollBehavior = g0;
                            super(3, d0);
                        }

                        @Override  // U7.q
                        public Object invoke(Object object0, Object object1, Object object2) {
                            return this.invoke(((V)object0), ((Number)object1).floatValue(), ((d)object2));
                        }

                        public final Object invoke(V v0, float f, d d0) {
                            androidx.compose.material3.AppBarKt.BottomAppBar.appBarDragModifier.2.1 appBarKt$BottomAppBar$appBarDragModifier$2$10 = new androidx.compose.material3.AppBarKt.BottomAppBar.appBarDragModifier.2.1(this.$scrollBehavior, d0);
                            appBarKt$BottomAppBar$appBarDragModifier$2$10.F$0 = f;
                            return appBarKt$BottomAppBar$appBarDragModifier$2$10.invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    float f = this.F$0;
                                    i i0 = ((ExitAlwaysScrollBehavior)this.$scrollBehavior).getState();
                                    z z0 = ((ExitAlwaysScrollBehavior)this.$scrollBehavior).getFlingAnimationSpec();
                                    e e0 = ((ExitAlwaysScrollBehavior)this.$scrollBehavior).getSnapAnimationSpec();
                                    this.label = 1;
                                    return AppBarKt.access$settleAppBarBottom(i0, f, z0, e0, this) == object1 ? object1 : L.INSTANCE;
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
                    ((s)o1).updateRememberedValue(object1);
                }
                w3 = DraggableKt.draggable$default(t0, d0, orientation0, false, null, false, null, ((q)object1), false, 0xBC, null);
            }
            ((s)o1).endReplaceGroup();
            w1 w10 = f2.getValue(c.INSTANCE.getContainerShape(), ((s)o1), 6);
            Object object2 = ((s)o1).rememberedValue();
            if((0x380000 & v9) == 0x100000 || object2 == o.Companion.getEmpty()) {
                object2 = new q(g2) {
                    final g $scrollBehavior;

                    {
                        this.$scrollBehavior = g0;
                        super(3);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        return this.invoke-3p2s80s(((q0)object0), ((m0)object1), ((g0.c)object2).unbox-impl());
                    }

                    public final o0 invoke-3p2s80s(q0 q00, m0 m00, long v) {
                        i i0 = this.$scrollBehavior == null ? null : ((ExitAlwaysScrollBehavior)this.$scrollBehavior).getState();
                        if(i0 != null) {
                            ((j)i0).setHeightOffsetLimit(-q00.toPx-0680j_4(c.INSTANCE.getContainerHeight-D9Ej5fM()));
                        }
                        N0 n00 = m00.measure-BRTryo0(v);
                        float f = (float)n00.getHeight();
                        g g0 = this.$scrollBehavior;
                        if(g0 != null) {
                            i i1 = ((ExitAlwaysScrollBehavior)g0).getState();
                            return i1 == null ? q0.layout$default(q00, n00.getWidth(), W7.d.roundToInt(f + 0.0f), null, new l() {
                                final N0 $placeable;

                                {
                                    this.$placeable = n00;
                                    super(1);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    this.invoke(((M0)object0));
                                    return L.INSTANCE;
                                }

                                public final void invoke(M0 m00) {
                                    M0.place$default(m00, this.$placeable, 0, 0, 0.0f, 4, null);
                                }
                            }, 4, null) : q0.layout$default(q00, n00.getWidth(), W7.d.roundToInt(f + ((j)i1).getHeightOffset()), null, new l() {
                                final N0 $placeable;

                                {
                                    this.$placeable = n00;
                                    super(1);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    this.invoke(((M0)object0));
                                    return L.INSTANCE;
                                }

                                public final void invoke(M0 m00) {
                                    M0.place$default(m00, this.$placeable, 0, 0, 0.0f, 4, null);
                                }
                            }, 4, null);
                        }
                        return q0.layout$default(q00, n00.getWidth(), W7.d.roundToInt(f + 0.0f), null, new l() {
                            final N0 $placeable;

                            {
                                this.$placeable = n00;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((M0)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(M0 m00) {
                                M0.place$default(m00, this.$placeable, 0, 0, 0.0f, 4, null);
                            }
                        }, 4, null);
                    }
                };
                ((s)o1).updateRememberedValue(object2);
            }
            SurfaceKt.Surface-T9BRK9s(W.layout(w2, ((q)object2)).then(w3), w10, v10, v5, f2, 0.0f, null, b.rememberComposableLambda(1243053520, true, new p(p12, o02, q0) {
                final q $content;
                final O0 $contentPadding;
                final p1 $windowInsets;

                {
                    this.$windowInsets = p10;
                    this.$contentPadding = o00;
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
                    w w0 = PaddingKt.padding(SizeKt.height-3ABfNKs(WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), this.$windowInsets), c.INSTANCE.getContainerHeight-D9Ej5fM()), this.$contentPadding);
                    q q0 = this.$content;
                    n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), androidx.compose.ui.g.Companion.getCenterVertically(), o0, 54);
                    int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                    F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w1 = n.materializeModifier(((s)o0), w0);
                    f f1 = androidx.compose.ui.node.g.Companion;
                    U7.a a0 = f1.getConstructor();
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
                    p p0 = com.google.common.base.z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                        com.google.common.base.z.w(v1, ((s)o1), v1, p0);
                    }
                    Updater.set-impl(((s)o1), w1, f1.getSetModifier());
                    q0.invoke(Y0.INSTANCE, ((s)o0), 6);
                    ((s)o0).endNode();
                }
            }, ((s)o1), 54), ((s)o1), v9 << 3 & 0x380 | 0xC00000 | v9 << 3 & 0x1C00 | v9 << 3 & 0xE000, 0x60);
            v7 = v10;
            f1 = f2;
            v8 = v5;
            p11 = p12;
            w1 = w2;
            g1 = g2;
            o01 = o02;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            v7 = v;
            v8 = v5;
            f1 = f;
            o01 = o00;
            p11 = p10;
            g1 = g0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, v7, v8, f1, o01, p11, g1, q0, v2, v3) {
                final int $$changed;
                final int $$default;
                final long $containerColor;
                final q $content;
                final long $contentColor;
                final O0 $contentPadding;
                final w $modifier;
                final g $scrollBehavior;
                final float $tonalElevation;
                final p1 $windowInsets;

                {
                    this.$modifier = w0;
                    this.$containerColor = v;
                    this.$contentColor = v1;
                    this.$tonalElevation = f;
                    this.$contentPadding = o00;
                    this.$windowInsets = p10;
                    this.$scrollBehavior = g0;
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
                    AppBarKt.BottomAppBar-e-3WI5M(this.$modifier, this.$containerColor, this.$contentColor, this.$tonalElevation, this.$contentPadding, this.$windowInsets, this.$scrollBehavior, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void BottomAppBar-qhFBPw4(q q0, w w0, p p0, long v, long v1, float f, O0 o00, p1 p10, g g0, o o0, int v2, int v3) {
        p1 p11;
        O0 o01;
        long v8;
        long v7;
        g g1;
        float f1;
        p p1;
        w w1;
        p1 p12;
        int v10;
        g g2;
        O0 o02;
        float f2;
        long v9;
        p p2;
        p1 p13;
        w w3;
        int v6;
        long v5;
        int v4;
        o o1 = ((s)o0).startRestartGroup(0xC1B90D01);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changedInstance(q0) ? 4 : 2) | v2 : v2;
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
            v4 |= (((s)o1).changedInstance(p0) ? 0x100 : 0x80);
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
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v4 |= (((s)o1).changed(o00) ? 0x100000 : 0x80000);
        }
        if((v2 & 0xC00000) == 0) {
            v4 |= ((v3 & 0x80) != 0 || !((s)o1).changed(p10) ? 0x400000 : 0x800000);
        }
        if((v3 & 0x100) != 0) {
            v4 |= 0x6000000;
        }
        else if((v2 & 0x6000000) == 0) {
            v4 |= (((s)o1).changed(g0) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v4) != 0x2492492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w2 = (v3 & 2) == 0 ? w0 : w.Companion;
                p2 = (v3 & 4) == 0 ? p0 : null;
                if((v3 & 8) == 0) {
                    v9 = v;
                }
                else {
                    v4 &= 0xFFFFE3FF;
                    v9 = BottomAppBarDefaults.INSTANCE.getContainerColor(((s)o1), 6);
                }
                if((v3 & 16) != 0) {
                    v5 = I.contentColorFor-ek8zF_U(v9, ((s)o1), v4 >> 9 & 14);
                    v4 &= 0xFFFF1FFF;
                }
                f2 = (v3 & 0x20) == 0 ? f : BottomAppBarDefaults.INSTANCE.getContainerElevation-D9Ej5fM();
                o02 = (v3 & 0x40) == 0 ? o00 : BottomAppBarDefaults.INSTANCE.getContentPadding();
                if((v3 & 0x80) == 0) {
                    w3 = w2;
                    p13 = p10;
                }
                else {
                    w3 = w2;
                    p13 = BottomAppBarDefaults.INSTANCE.getWindowInsets(((s)o1), 6);
                    v4 &= 0xFE3FFFFF;
                }
                if((v3 & 0x100) == 0) {
                    g2 = g0;
                    v10 = v4;
                    w1 = w3;
                    p12 = p13;
                }
                else {
                    v10 = v4;
                    w1 = w3;
                    p12 = p13;
                    g2 = null;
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
                if((v3 & 0x80) != 0) {
                    v4 &= 0xFE3FFFFF;
                }
                w1 = w0;
                p2 = p0;
                v9 = v;
                f2 = f;
                o02 = o00;
                g2 = g0;
                v10 = v4;
                p12 = p10;
            }
            ((s)o1).endDefaults();
            AppBarKt.BottomAppBar-e-3WI5M(w1, v9, v5, f2, o02, p12, g2, b.rememberComposableLambda(0x5D5D49FA, true, new q(q0, p2) {
                final q $actions;
                final p $floatingActionButton;

                {
                    this.$actions = q0;
                    this.$floatingActionButton = p0;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((X0)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(X0 x00, o o0, int v) {
                    if((((v & 6) == 0 ? v | (((s)o0).changed(x00) ? 4 : 2) : v) & 19) == 18 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    t t0 = w.Companion;
                    w w0 = X0.weight$default(x00, t0, 1.0f, false, 2, null);
                    androidx.compose.ui.d d0 = androidx.compose.ui.g.Companion;
                    q q0 = this.$actions;
                    n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), d0.getCenterVertically(), o0, 54);
                    int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                    s s0 = (s)o0;
                    F f0 = s0.getCurrentCompositionLocalMap();
                    w w1 = n.materializeModifier(s0, w0);
                    f f1 = androidx.compose.ui.node.g.Companion;
                    U7.a a0 = f1.getConstructor();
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
                    p p0 = com.google.common.base.z.e(f1, s0, n00, s0, f0);
                    if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v1)) {
                        com.google.common.base.z.w(v1, s0, v1, p0);
                    }
                    Updater.set-impl(s0, w1, f1.getSetModifier());
                    q0.invoke(Y0.INSTANCE, s0, 6);
                    s0.endNode();
                    if(this.$floatingActionButton != null) {
                        w w2 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxHeight$default(t0, 0.0f, 1, null), 0.0f, AppBarKt.access$getFABVerticalPadding$p(), AppBarKt.access$getFABHorizontalPadding$p(), 0.0f, 9, null);
                        p p1 = this.$floatingActionButton;
                        n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                        int v2 = k.getCurrentCompositeKeyHash(s0, 0);
                        F f2 = s0.getCurrentCompositionLocalMap();
                        w w3 = n.materializeModifier(s0, w2);
                        U7.a a1 = f1.getConstructor();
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
                        p p2 = com.google.common.base.z.e(f1, s0, n01, s0, f2);
                        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                            com.google.common.base.z.w(v2, s0, v2, p2);
                        }
                        p1.invoke(s0, B.e.g(f1, s0, w3, 0));
                        s0.endNode();
                    }
                }
            }, ((s)o1), 54), ((s)o1), v10 >> 3 & 14 | 0xC00000 | v10 >> 6 & 0x70 | v10 >> 6 & 0x380 | v10 >> 6 & 0x1C00 | 0xE000 & v10 >> 6 | 0x70000 & v10 >> 6 | v10 >> 6 & 0x380000, 0);
            p11 = p12;
            p1 = p2;
            g1 = g2;
            v7 = v9;
            o01 = o02;
            f1 = f2;
            v8 = v5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            p1 = p0;
            f1 = f;
            g1 = g0;
            v7 = v;
            v8 = v5;
            o01 = o00;
            p11 = p10;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(q0, w1, p1, v7, v8, f1, o01, p11, g1, v2, v3) {
                final int $$changed;
                final int $$default;
                final q $actions;
                final long $containerColor;
                final long $contentColor;
                final O0 $contentPadding;
                final p $floatingActionButton;
                final w $modifier;
                final g $scrollBehavior;
                final float $tonalElevation;
                final p1 $windowInsets;

                {
                    this.$actions = q0;
                    this.$modifier = w0;
                    this.$floatingActionButton = p0;
                    this.$containerColor = v;
                    this.$contentColor = v1;
                    this.$tonalElevation = f;
                    this.$contentPadding = o00;
                    this.$windowInsets = p10;
                    this.$scrollBehavior = g0;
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
                    AppBarKt.BottomAppBar-qhFBPw4(this.$actions, this.$modifier, this.$floatingActionButton, this.$containerColor, this.$contentColor, this.$tonalElevation, this.$contentPadding, this.$windowInsets, this.$scrollBehavior, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final i BottomAppBarState(float f, float f1, float f2) {
        return new j(f, f1, f2);
    }

    @kotlin.f
    public static final void CenterAlignedTopAppBar(p p0, w w0, p p1, q q0, p1 p10, T2 t20, U2 u20, o o0, int v, int v1) {
        U2 u21;
        T2 t22;
        p1 p12;
        q q2;
        w w2;
        T2 t23;
        U2 u22;
        int v4;
        T2 t21;
        int v3;
        p1 p11;
        q q1;
        p p2;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x807D1444);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(p0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
            w1 = w0;
        }
        else if((v & 0x30) == 0) {
            w1 = w0;
            v2 |= (((s)o1).changed(w1) ? 0x20 : 16);
        }
        else {
            w1 = w0;
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
            p2 = p1;
        }
        else if((v & 0x180) == 0) {
            p2 = p1;
            v2 |= (((s)o1).changedInstance(p2) ? 0x100 : 0x80);
        }
        else {
            p2 = p1;
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            q1 = q0;
        }
        else if((v & 0xC00) == 0) {
            q1 = q0;
            v2 |= (((s)o1).changedInstance(q1) ? 0x800 : 0x400);
        }
        else {
            q1 = q0;
        }
        if((v & 0x6000) == 0) {
            if((v1 & 16) == 0) {
                p11 = p10;
                v3 = ((s)o1).changed(p11) ? 0x4000 : 0x2000;
            }
            else {
                p11 = p10;
                v3 = 0x2000;
            }
            v2 |= v3;
        }
        else {
            p11 = p10;
        }
        if((0x30000 & v) == 0) {
            if((v1 & 0x20) == 0) {
                t21 = t20;
                v4 = ((s)o1).changed(t21) ? 0x20000 : 0x10000;
            }
            else {
                t21 = t20;
                v4 = 0x10000;
            }
            v2 |= v4;
        }
        else {
            t21 = t20;
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((0x180000 & v) == 0) {
            v2 |= (((s)o1).changed(u20) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v2) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v1 & 2) != 0) {
                    w1 = w.Companion;
                }
                if((v1 & 4) != 0) {
                    p2 = K.INSTANCE.getLambda-5$material3_release();
                }
                if((v1 & 8) != 0) {
                    q1 = K.INSTANCE.getLambda-6$material3_release();
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                    p11 = TopAppBarDefaults.INSTANCE.getWindowInsets(((s)o1), 6);
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                    t21 = TopAppBarDefaults.INSTANCE.centerAlignedTopAppBarColors(((s)o1), 6);
                }
                if((v1 & 0x40) == 0) {
                label_97:
                    q2 = q1;
                    p12 = p11;
                    t23 = t21;
                    u22 = u20;
                }
                else {
                    u22 = null;
                    q2 = q1;
                    p12 = p11;
                    t23 = t21;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                goto label_97;
            }
            ((s)o1).endDefaults();
            AppBarKt.CenterAlignedTopAppBar-GHTll3U(p0, w1, p2, q2, TopAppBarDefaults.INSTANCE.getTopAppBarExpandedHeight-D9Ej5fM(), p12, t23, u22, ((s)o1), v2 & 14 | 0x6000 | v2 & 0x70 | v2 & 0x380 | v2 & 0x1C00 | 0x70000 & v2 << 3 | 0x380000 & v2 << 3 | v2 << 3 & 0x1C00000, 0);
            w2 = w1;
            t22 = t23;
            u21 = u22;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w1;
            q2 = q1;
            p12 = p11;
            t22 = t21;
            u21 = u20;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(p0, w2, p2, q2, p12, t22, u21, v, v1) {
                final int $$changed;
                final int $$default;
                final q $actions;
                final T2 $colors;
                final w $modifier;
                final p $navigationIcon;
                final U2 $scrollBehavior;
                final p $title;
                final p1 $windowInsets;

                {
                    this.$title = p0;
                    this.$modifier = w0;
                    this.$navigationIcon = p1;
                    this.$actions = q0;
                    this.$windowInsets = p10;
                    this.$colors = t20;
                    this.$scrollBehavior = u20;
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
                    AppBarKt.CenterAlignedTopAppBar(this.$title, this.$modifier, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, this.$scrollBehavior, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void CenterAlignedTopAppBar-GHTll3U(p p0, w w0, p p1, q q0, float f, p1 p10, T2 t20, U2 u20, o o0, int v, int v1) {
        U2 u21;
        p1 p12;
        float f2;
        q q2;
        p p3;
        w w1;
        T2 t21;
        int v4;
        U2 u22;
        w w2;
        T2 t22;
        int v3;
        p1 p11;
        float f1;
        q q1;
        p p2;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x74683B90);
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
            p2 = p1;
        }
        else if((v & 0x180) == 0) {
            p2 = p1;
            v2 |= (((s)o1).changedInstance(p2) ? 0x100 : 0x80);
        }
        else {
            p2 = p1;
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            q1 = q0;
        }
        else if((v & 0xC00) == 0) {
            q1 = q0;
            v2 |= (((s)o1).changedInstance(q1) ? 0x800 : 0x400);
        }
        else {
            q1 = q0;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            f1 = f;
        }
        else if((v & 0x6000) == 0) {
            f1 = f;
            v2 |= (((s)o1).changed(f1) ? 0x4000 : 0x2000);
        }
        else {
            f1 = f;
        }
        if((0x30000 & v) == 0) {
            if((v1 & 0x20) == 0) {
                p11 = p10;
                v3 = ((s)o1).changed(p11) ? 0x20000 : 0x10000;
            }
            else {
                p11 = p10;
                v3 = 0x10000;
            }
            v2 |= v3;
        }
        else {
            p11 = p10;
        }
        if((0x180000 & v) == 0) {
            v2 |= ((v1 & 0x40) != 0 || !((s)o1).changed(t20) ? 0x80000 : 0x100000);
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o1).changed(u20) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v2) != 4793490 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v1 & 2) == 0 ? w0 : w.Companion;
                if((v1 & 4) != 0) {
                    p2 = K.INSTANCE.getLambda-7$material3_release();
                }
                if((v1 & 8) != 0) {
                    q1 = K.INSTANCE.getLambda-8$material3_release();
                }
                if((v1 & 16) != 0) {
                    f1 = TopAppBarDefaults.INSTANCE.getTopAppBarExpandedHeight-D9Ej5fM();
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                    p11 = TopAppBarDefaults.INSTANCE.getWindowInsets(((s)o1), 6);
                }
                if((v1 & 0x40) == 0) {
                    t22 = t20;
                }
                else {
                    t22 = TopAppBarDefaults.INSTANCE.centerAlignedTopAppBarColors(((s)o1), 6);
                    v2 &= 0xFFC7FFFF;
                }
                if((v1 & 0x80) == 0) {
                    u22 = u20;
                    v4 = v2;
                    t21 = t22;
                }
                else {
                    v4 = v2;
                    t21 = t22;
                    u22 = null;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                w2 = w0;
                t21 = t20;
                u22 = u20;
                v4 = v2;
            }
            ((s)o1).endDefaults();
            AppBarKt.a(w2, p0, a3.getValue(k0.INSTANCE.getHeadlineFont(), ((s)o1), 6), true, p2, q1, (g0.j.equals-impl0(f1, g0.j.Companion.getUnspecified-D9Ej5fM()) || g0.j.equals-impl0(f1, g0.j.Companion.getInfinity-D9Ej5fM()) ? TopAppBarDefaults.INSTANCE.getTopAppBarExpandedHeight-D9Ej5fM() : f1), p11, t21, u22, ((s)o1), 0xE000 & v4 << 6 | (v4 >> 3 & 14 | 0xC00 | v4 << 3 & 0x70) | 0x70000 & v4 << 6 | 0x1C00000 & v4 << 6 | 0xE000000 & v4 << 6 | v4 << 6 & 0x70000000, 0);
            p12 = p11;
            f2 = f1;
            q2 = q1;
            w1 = w2;
            p3 = p2;
            u21 = u22;
        }
        else {
            ((s)o1).skipToGroupEnd();
            t21 = t20;
            w1 = w0;
            p3 = p2;
            q2 = q1;
            f2 = f1;
            p12 = p11;
            u21 = u20;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(p0, w1, p3, q2, f2, p12, t21, u21, v, v1) {
                final int $$changed;
                final int $$default;
                final q $actions;
                final T2 $colors;
                final float $expandedHeight;
                final w $modifier;
                final p $navigationIcon;
                final U2 $scrollBehavior;
                final p $title;
                final p1 $windowInsets;

                {
                    this.$title = p0;
                    this.$modifier = w0;
                    this.$navigationIcon = p1;
                    this.$actions = q0;
                    this.$expandedHeight = f;
                    this.$windowInsets = p10;
                    this.$colors = t20;
                    this.$scrollBehavior = u20;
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
                    AppBarKt.CenterAlignedTopAppBar-GHTll3U(this.$title, this.$modifier, this.$navigationIcon, this.$actions, this.$expandedHeight, this.$windowInsets, this.$colors, this.$scrollBehavior, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @kotlin.f
    public static final void LargeTopAppBar(p p0, w w0, p p1, q q0, p1 p10, T2 t20, U2 u20, o o0, int v, int v1) {
        U2 u21;
        T2 t22;
        p1 p12;
        q q2;
        p p3;
        w w2;
        T2 t23;
        U2 u22;
        int v4;
        T2 t21;
        int v3;
        p1 p11;
        q q1;
        p p2;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xE3B71530);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(p0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
            w1 = w0;
        }
        else if((v & 0x30) == 0) {
            w1 = w0;
            v2 |= (((s)o1).changed(w1) ? 0x20 : 16);
        }
        else {
            w1 = w0;
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
            p2 = p1;
        }
        else if((v & 0x180) == 0) {
            p2 = p1;
            v2 |= (((s)o1).changedInstance(p2) ? 0x100 : 0x80);
        }
        else {
            p2 = p1;
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            q1 = q0;
        }
        else if((v & 0xC00) == 0) {
            q1 = q0;
            v2 |= (((s)o1).changedInstance(q1) ? 0x800 : 0x400);
        }
        else {
            q1 = q0;
        }
        if((v & 0x6000) == 0) {
            if((v1 & 16) == 0) {
                p11 = p10;
                v3 = ((s)o1).changed(p11) ? 0x4000 : 0x2000;
            }
            else {
                p11 = p10;
                v3 = 0x2000;
            }
            v2 |= v3;
        }
        else {
            p11 = p10;
        }
        if((0x30000 & v) == 0) {
            if((v1 & 0x20) == 0) {
                t21 = t20;
                v4 = ((s)o1).changed(t21) ? 0x20000 : 0x10000;
            }
            else {
                t21 = t20;
                v4 = 0x10000;
            }
            v2 |= v4;
        }
        else {
            t21 = t20;
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((0x180000 & v) == 0) {
            v2 |= (((s)o1).changed(u20) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v2) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v1 & 2) != 0) {
                    w1 = w.Companion;
                }
                if((v1 & 4) != 0) {
                    p2 = K.INSTANCE.getLambda-13$material3_release();
                }
                if((v1 & 8) != 0) {
                    q1 = K.INSTANCE.getLambda-14$material3_release();
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                    p11 = TopAppBarDefaults.INSTANCE.getWindowInsets(((s)o1), 6);
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                    t21 = TopAppBarDefaults.INSTANCE.largeTopAppBarColors(((s)o1), 6);
                }
                if((v1 & 0x40) == 0) {
                label_98:
                    q2 = q1;
                    p12 = p11;
                    t23 = t21;
                    u22 = u20;
                }
                else {
                    u22 = null;
                    q2 = q1;
                    p12 = p11;
                    t23 = t21;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                goto label_98;
            }
            ((s)o1).endDefaults();
            AppBarKt.LargeTopAppBar-oKE7A98(p0, w1, p2, q2, TopAppBarDefaults.INSTANCE.getLargeAppBarCollapsedHeight-D9Ej5fM(), TopAppBarDefaults.INSTANCE.getLargeAppBarExpandedHeight-D9Ej5fM(), p12, t23, u22, ((s)o1), 0x380000 & v2 << 6 | (v2 & 14 | 0x36000 | v2 & 0x70 | v2 & 0x380 | v2 & 0x1C00) | 0x1C00000 & v2 << 6 | v2 << 6 & 0xE000000, 0);
            p3 = p2;
            w2 = w1;
            t22 = t23;
            u21 = u22;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w1;
            p3 = p2;
            q2 = q1;
            p12 = p11;
            t22 = t21;
            u21 = u20;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(p0, w2, p3, q2, p12, t22, u21, v, v1) {
                final int $$changed;
                final int $$default;
                final q $actions;
                final T2 $colors;
                final w $modifier;
                final p $navigationIcon;
                final U2 $scrollBehavior;
                final p $title;
                final p1 $windowInsets;

                {
                    this.$title = p0;
                    this.$modifier = w0;
                    this.$navigationIcon = p1;
                    this.$actions = q0;
                    this.$windowInsets = p10;
                    this.$colors = t20;
                    this.$scrollBehavior = u20;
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
                    AppBarKt.LargeTopAppBar(this.$title, this.$modifier, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, this.$scrollBehavior, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void LargeTopAppBar-oKE7A98(p p0, w w0, p p1, q q0, float f, float f1, p1 p10, T2 t20, U2 u20, o o0, int v, int v1) {
        T2 t21;
        float f3;
        float f2;
        q q1;
        p p2;
        w w1;
        U2 u21;
        p1 p11;
        T2 t22;
        int v3;
        float f5;
        float f4;
        q q2;
        p p3;
        U2 u22;
        p1 p12;
        w w2;
        T2 t23;
        int v2;
        o o1 = ((s)o0).startRestartGroup(-630005584);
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
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(f) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changed(f1) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v2 |= ((v1 & 0x40) != 0 || !((s)o1).changed(p10) ? 0x80000 : 0x100000);
        }
        if((0xC00000 & v) == 0) {
            v2 |= ((v1 & 0x80) != 0 || !((s)o1).changed(t20) ? 0x400000 : 0x800000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o1).changed(u20) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v2) != 0x2492492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v1 & 2) == 0 ? w0 : w.Companion;
                p3 = (v1 & 4) == 0 ? p1 : K.INSTANCE.getLambda-15$material3_release();
                q2 = (v1 & 8) == 0 ? q0 : K.INSTANCE.getLambda-16$material3_release();
                f4 = (v1 & 16) == 0 ? f : TopAppBarDefaults.INSTANCE.getLargeAppBarCollapsedHeight-D9Ej5fM();
                f5 = (v1 & 0x20) == 0 ? f1 : TopAppBarDefaults.INSTANCE.getLargeAppBarExpandedHeight-D9Ej5fM();
                if((v1 & 0x40) == 0) {
                    p12 = p10;
                }
                else {
                    p12 = TopAppBarDefaults.INSTANCE.getWindowInsets(((s)o1), 6);
                    v2 &= 0xFFC7FFFF;
                }
                if((v1 & 0x80) == 0) {
                    t23 = t20;
                }
                else {
                    t23 = TopAppBarDefaults.INSTANCE.largeTopAppBarColors(((s)o1), 6);
                    v2 &= 0xFE3FFFFF;
                }
                u22 = (v1 & 0x100) == 0 ? u20 : null;
                v3 = v2;
                t22 = t23;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                if((v1 & 0x80) != 0) {
                    v2 &= 0xFE3FFFFF;
                }
                w2 = w0;
                p12 = p10;
                u22 = u20;
                p3 = p1;
                q2 = q0;
                f4 = f;
                f5 = f1;
                v3 = v2;
                t22 = t20;
            }
            ((s)o1).endDefaults();
            androidx.compose.ui.text.k0 k00 = a3.getValue(h0.INSTANCE.getHeadlineFont(), ((s)o1), 6);
            androidx.compose.ui.text.k0 k01 = a3.getValue(k0.INSTANCE.getHeadlineFont(), ((s)o1), 6);
            float f6 = g0.j.equals-impl0(f4, g0.j.Companion.getUnspecified-D9Ej5fM()) || g0.j.equals-impl0(f4, g0.j.Companion.getInfinity-D9Ej5fM()) ? TopAppBarDefaults.INSTANCE.getLargeAppBarCollapsedHeight-D9Ej5fM() : f4;
            float f7 = g0.j.equals-impl0(f5, g0.j.Companion.getUnspecified-D9Ej5fM()) || g0.j.equals-impl0(f5, g0.j.Companion.getInfinity-D9Ej5fM()) ? TopAppBarDefaults.INSTANCE.getLargeAppBarExpandedHeight-D9Ej5fM() : f5;
            AppBarKt.b(w2, p0, k00, AppBarKt.g, p0, k01, p3, q2, f6, f7, p12, t22, u22, ((s)o1), v3 >> 3 & 14 | 0xC00 | v3 << 3 & 0x70 | 0xE000 & v3 << 12 | 0x380000 & v3 << 12 | v3 << 12 & 0x1C00000, v3 >> 18 & 0x3FE, 0);
            f3 = f5;
            t21 = t22;
            w1 = w2;
            p2 = p3;
            q1 = q2;
            f2 = f4;
            p11 = p12;
            u21 = u22;
        }
        else {
            ((s)o1).skipToGroupEnd();
            p11 = p10;
            u21 = u20;
            w1 = w0;
            p2 = p1;
            q1 = q0;
            f2 = f;
            f3 = f1;
            t21 = t20;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(p0, w1, p2, q1, f2, f3, p11, t21, u21, v, v1) {
                final int $$changed;
                final int $$default;
                final q $actions;
                final float $collapsedHeight;
                final T2 $colors;
                final float $expandedHeight;
                final w $modifier;
                final p $navigationIcon;
                final U2 $scrollBehavior;
                final p $title;
                final p1 $windowInsets;

                {
                    this.$title = p0;
                    this.$modifier = w0;
                    this.$navigationIcon = p1;
                    this.$actions = q0;
                    this.$collapsedHeight = f;
                    this.$expandedHeight = f1;
                    this.$windowInsets = p10;
                    this.$colors = t20;
                    this.$scrollBehavior = u20;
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
                    AppBarKt.LargeTopAppBar-oKE7A98(this.$title, this.$modifier, this.$navigationIcon, this.$actions, this.$collapsedHeight, this.$expandedHeight, this.$windowInsets, this.$colors, this.$scrollBehavior, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @kotlin.f
    public static final void MediumTopAppBar(p p0, w w0, p p1, q q0, p1 p10, T2 t20, U2 u20, o o0, int v, int v1) {
        U2 u21;
        T2 t22;
        p1 p12;
        q q2;
        p p3;
        w w2;
        T2 t23;
        U2 u22;
        int v4;
        T2 t21;
        int v3;
        p1 p11;
        q q1;
        p p2;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(1805417862);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(p0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
            w1 = w0;
        }
        else if((v & 0x30) == 0) {
            w1 = w0;
            v2 |= (((s)o1).changed(w1) ? 0x20 : 16);
        }
        else {
            w1 = w0;
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
            p2 = p1;
        }
        else if((v & 0x180) == 0) {
            p2 = p1;
            v2 |= (((s)o1).changedInstance(p2) ? 0x100 : 0x80);
        }
        else {
            p2 = p1;
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            q1 = q0;
        }
        else if((v & 0xC00) == 0) {
            q1 = q0;
            v2 |= (((s)o1).changedInstance(q1) ? 0x800 : 0x400);
        }
        else {
            q1 = q0;
        }
        if((v & 0x6000) == 0) {
            if((v1 & 16) == 0) {
                p11 = p10;
                v3 = ((s)o1).changed(p11) ? 0x4000 : 0x2000;
            }
            else {
                p11 = p10;
                v3 = 0x2000;
            }
            v2 |= v3;
        }
        else {
            p11 = p10;
        }
        if((0x30000 & v) == 0) {
            if((v1 & 0x20) == 0) {
                t21 = t20;
                v4 = ((s)o1).changed(t21) ? 0x20000 : 0x10000;
            }
            else {
                t21 = t20;
                v4 = 0x10000;
            }
            v2 |= v4;
        }
        else {
            t21 = t20;
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((0x180000 & v) == 0) {
            v2 |= (((s)o1).changed(u20) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v2) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v1 & 2) != 0) {
                    w1 = w.Companion;
                }
                if((v1 & 4) != 0) {
                    p2 = K.INSTANCE.getLambda-9$material3_release();
                }
                if((v1 & 8) != 0) {
                    q1 = K.INSTANCE.getLambda-10$material3_release();
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                    p11 = TopAppBarDefaults.INSTANCE.getWindowInsets(((s)o1), 6);
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                    t21 = TopAppBarDefaults.INSTANCE.mediumTopAppBarColors(((s)o1), 6);
                }
                if((v1 & 0x40) == 0) {
                label_98:
                    q2 = q1;
                    p12 = p11;
                    t23 = t21;
                    u22 = u20;
                }
                else {
                    u22 = null;
                    q2 = q1;
                    p12 = p11;
                    t23 = t21;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                goto label_98;
            }
            ((s)o1).endDefaults();
            AppBarKt.MediumTopAppBar-oKE7A98(p0, w1, p2, q2, TopAppBarDefaults.INSTANCE.getMediumAppBarCollapsedHeight-D9Ej5fM(), TopAppBarDefaults.INSTANCE.getMediumAppBarExpandedHeight-D9Ej5fM(), p12, t23, u22, ((s)o1), 0x380000 & v2 << 6 | (v2 & 14 | 0x36000 | v2 & 0x70 | v2 & 0x380 | v2 & 0x1C00) | 0x1C00000 & v2 << 6 | v2 << 6 & 0xE000000, 0);
            p3 = p2;
            w2 = w1;
            t22 = t23;
            u21 = u22;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w1;
            p3 = p2;
            q2 = q1;
            p12 = p11;
            t22 = t21;
            u21 = u20;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(p0, w2, p3, q2, p12, t22, u21, v, v1) {
                final int $$changed;
                final int $$default;
                final q $actions;
                final T2 $colors;
                final w $modifier;
                final p $navigationIcon;
                final U2 $scrollBehavior;
                final p $title;
                final p1 $windowInsets;

                {
                    this.$title = p0;
                    this.$modifier = w0;
                    this.$navigationIcon = p1;
                    this.$actions = q0;
                    this.$windowInsets = p10;
                    this.$colors = t20;
                    this.$scrollBehavior = u20;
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
                    AppBarKt.MediumTopAppBar(this.$title, this.$modifier, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, this.$scrollBehavior, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void MediumTopAppBar-oKE7A98(p p0, w w0, p p1, q q0, float f, float f1, p1 p10, T2 t20, U2 u20, o o0, int v, int v1) {
        T2 t21;
        float f3;
        float f2;
        q q1;
        p p2;
        w w1;
        U2 u21;
        p1 p11;
        T2 t22;
        int v3;
        float f5;
        float f4;
        q q2;
        p p3;
        U2 u22;
        p1 p12;
        w w2;
        T2 t23;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x70023086);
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
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(f) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changed(f1) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v2 |= ((v1 & 0x40) != 0 || !((s)o1).changed(p10) ? 0x80000 : 0x100000);
        }
        if((0xC00000 & v) == 0) {
            v2 |= ((v1 & 0x80) != 0 || !((s)o1).changed(t20) ? 0x400000 : 0x800000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o1).changed(u20) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v2) != 0x2492492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v1 & 2) == 0 ? w0 : w.Companion;
                p3 = (v1 & 4) == 0 ? p1 : K.INSTANCE.getLambda-11$material3_release();
                q2 = (v1 & 8) == 0 ? q0 : K.INSTANCE.getLambda-12$material3_release();
                f4 = (v1 & 16) == 0 ? f : TopAppBarDefaults.INSTANCE.getMediumAppBarCollapsedHeight-D9Ej5fM();
                f5 = (v1 & 0x20) == 0 ? f1 : TopAppBarDefaults.INSTANCE.getMediumAppBarExpandedHeight-D9Ej5fM();
                if((v1 & 0x40) == 0) {
                    p12 = p10;
                }
                else {
                    p12 = TopAppBarDefaults.INSTANCE.getWindowInsets(((s)o1), 6);
                    v2 &= 0xFFC7FFFF;
                }
                if((v1 & 0x80) == 0) {
                    t23 = t20;
                }
                else {
                    t23 = TopAppBarDefaults.INSTANCE.mediumTopAppBarColors(((s)o1), 6);
                    v2 &= 0xFE3FFFFF;
                }
                u22 = (v1 & 0x100) == 0 ? u20 : null;
                v3 = v2;
                t22 = t23;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                if((v1 & 0x80) != 0) {
                    v2 &= 0xFE3FFFFF;
                }
                w2 = w0;
                p12 = p10;
                u22 = u20;
                p3 = p1;
                q2 = q0;
                f4 = f;
                f5 = f1;
                v3 = v2;
                t22 = t20;
            }
            ((s)o1).endDefaults();
            androidx.compose.ui.text.k0 k00 = a3.getValue(i0.INSTANCE.getHeadlineFont(), ((s)o1), 6);
            androidx.compose.ui.text.k0 k01 = a3.getValue(k0.INSTANCE.getHeadlineFont(), ((s)o1), 6);
            float f6 = g0.j.equals-impl0(f4, g0.j.Companion.getUnspecified-D9Ej5fM()) || g0.j.equals-impl0(f4, g0.j.Companion.getInfinity-D9Ej5fM()) ? TopAppBarDefaults.INSTANCE.getMediumAppBarCollapsedHeight-D9Ej5fM() : f4;
            float f7 = g0.j.equals-impl0(f5, g0.j.Companion.getUnspecified-D9Ej5fM()) || g0.j.equals-impl0(f5, g0.j.Companion.getInfinity-D9Ej5fM()) ? TopAppBarDefaults.INSTANCE.getMediumAppBarExpandedHeight-D9Ej5fM() : f5;
            AppBarKt.b(w2, p0, k00, AppBarKt.f, p0, k01, p3, q2, f6, f7, p12, t22, u22, ((s)o1), v3 >> 3 & 14 | 0xC00 | v3 << 3 & 0x70 | 0xE000 & v3 << 12 | 0x380000 & v3 << 12 | v3 << 12 & 0x1C00000, v3 >> 18 & 0x3FE, 0);
            f3 = f5;
            t21 = t22;
            w1 = w2;
            p2 = p3;
            q1 = q2;
            f2 = f4;
            p11 = p12;
            u21 = u22;
        }
        else {
            ((s)o1).skipToGroupEnd();
            p11 = p10;
            u21 = u20;
            w1 = w0;
            p2 = p1;
            q1 = q0;
            f2 = f;
            f3 = f1;
            t21 = t20;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(p0, w1, p2, q1, f2, f3, p11, t21, u21, v, v1) {
                final int $$changed;
                final int $$default;
                final q $actions;
                final float $collapsedHeight;
                final T2 $colors;
                final float $expandedHeight;
                final w $modifier;
                final p $navigationIcon;
                final U2 $scrollBehavior;
                final p $title;
                final p1 $windowInsets;

                {
                    this.$title = p0;
                    this.$modifier = w0;
                    this.$navigationIcon = p1;
                    this.$actions = q0;
                    this.$collapsedHeight = f;
                    this.$expandedHeight = f1;
                    this.$windowInsets = p10;
                    this.$colors = t20;
                    this.$scrollBehavior = u20;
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
                    AppBarKt.MediumTopAppBar-oKE7A98(this.$title, this.$modifier, this.$navigationIcon, this.$actions, this.$collapsedHeight, this.$expandedHeight, this.$windowInsets, this.$colors, this.$scrollBehavior, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @kotlin.f
    public static final void TopAppBar(p p0, w w0, p p1, q q0, p1 p10, T2 t20, U2 u20, o o0, int v, int v1) {
        U2 u21;
        T2 t22;
        p1 p12;
        q q2;
        w w2;
        T2 t23;
        U2 u22;
        int v4;
        T2 t21;
        int v3;
        p1 p11;
        q q1;
        p p2;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(1906353009);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(p0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
            w1 = w0;
        }
        else if((v & 0x30) == 0) {
            w1 = w0;
            v2 |= (((s)o1).changed(w1) ? 0x20 : 16);
        }
        else {
            w1 = w0;
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
            p2 = p1;
        }
        else if((v & 0x180) == 0) {
            p2 = p1;
            v2 |= (((s)o1).changedInstance(p2) ? 0x100 : 0x80);
        }
        else {
            p2 = p1;
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            q1 = q0;
        }
        else if((v & 0xC00) == 0) {
            q1 = q0;
            v2 |= (((s)o1).changedInstance(q1) ? 0x800 : 0x400);
        }
        else {
            q1 = q0;
        }
        if((v & 0x6000) == 0) {
            if((v1 & 16) == 0) {
                p11 = p10;
                v3 = ((s)o1).changed(p11) ? 0x4000 : 0x2000;
            }
            else {
                p11 = p10;
                v3 = 0x2000;
            }
            v2 |= v3;
        }
        else {
            p11 = p10;
        }
        if((0x30000 & v) == 0) {
            if((v1 & 0x20) == 0) {
                t21 = t20;
                v4 = ((s)o1).changed(t21) ? 0x20000 : 0x10000;
            }
            else {
                t21 = t20;
                v4 = 0x10000;
            }
            v2 |= v4;
        }
        else {
            t21 = t20;
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((0x180000 & v) == 0) {
            v2 |= (((s)o1).changed(u20) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v2) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v1 & 2) != 0) {
                    w1 = w.Companion;
                }
                if((v1 & 4) != 0) {
                    p2 = K.INSTANCE.getLambda-1$material3_release();
                }
                if((v1 & 8) != 0) {
                    q1 = K.INSTANCE.getLambda-2$material3_release();
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                    p11 = TopAppBarDefaults.INSTANCE.getWindowInsets(((s)o1), 6);
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                    t21 = TopAppBarDefaults.INSTANCE.topAppBarColors(((s)o1), 6);
                }
                if((v1 & 0x40) == 0) {
                label_97:
                    q2 = q1;
                    p12 = p11;
                    t23 = t21;
                    u22 = u20;
                }
                else {
                    u22 = null;
                    q2 = q1;
                    p12 = p11;
                    t23 = t21;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                goto label_97;
            }
            ((s)o1).endDefaults();
            AppBarKt.TopAppBar-GHTll3U(p0, w1, p2, q2, TopAppBarDefaults.INSTANCE.getTopAppBarExpandedHeight-D9Ej5fM(), p12, t23, u22, ((s)o1), v2 & 14 | 0x6000 | v2 & 0x70 | v2 & 0x380 | v2 & 0x1C00 | 0x70000 & v2 << 3 | 0x380000 & v2 << 3 | v2 << 3 & 0x1C00000, 0);
            w2 = w1;
            t22 = t23;
            u21 = u22;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w1;
            q2 = q1;
            p12 = p11;
            t22 = t21;
            u21 = u20;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(p0, w2, p2, q2, p12, t22, u21, v, v1) {
                final int $$changed;
                final int $$default;
                final q $actions;
                final T2 $colors;
                final w $modifier;
                final p $navigationIcon;
                final U2 $scrollBehavior;
                final p $title;
                final p1 $windowInsets;

                {
                    this.$title = p0;
                    this.$modifier = w0;
                    this.$navigationIcon = p1;
                    this.$actions = q0;
                    this.$windowInsets = p10;
                    this.$colors = t20;
                    this.$scrollBehavior = u20;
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
                    AppBarKt.TopAppBar(this.$title, this.$modifier, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, this.$scrollBehavior, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void TopAppBar-GHTll3U(p p0, w w0, p p1, q q0, float f, p1 p10, T2 t20, U2 u20, o o0, int v, int v1) {
        U2 u21;
        p1 p12;
        float f2;
        q q2;
        p p3;
        w w1;
        T2 t21;
        int v4;
        U2 u22;
        w w2;
        T2 t22;
        int v3;
        p1 p11;
        float f1;
        q q1;
        p p2;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xD7AC143);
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
            p2 = p1;
        }
        else if((v & 0x180) == 0) {
            p2 = p1;
            v2 |= (((s)o1).changedInstance(p2) ? 0x100 : 0x80);
        }
        else {
            p2 = p1;
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            q1 = q0;
        }
        else if((v & 0xC00) == 0) {
            q1 = q0;
            v2 |= (((s)o1).changedInstance(q1) ? 0x800 : 0x400);
        }
        else {
            q1 = q0;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            f1 = f;
        }
        else if((v & 0x6000) == 0) {
            f1 = f;
            v2 |= (((s)o1).changed(f1) ? 0x4000 : 0x2000);
        }
        else {
            f1 = f;
        }
        if((0x30000 & v) == 0) {
            if((v1 & 0x20) == 0) {
                p11 = p10;
                v3 = ((s)o1).changed(p11) ? 0x20000 : 0x10000;
            }
            else {
                p11 = p10;
                v3 = 0x10000;
            }
            v2 |= v3;
        }
        else {
            p11 = p10;
        }
        if((0x180000 & v) == 0) {
            v2 |= ((v1 & 0x40) != 0 || !((s)o1).changed(t20) ? 0x80000 : 0x100000);
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o1).changed(u20) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v2) != 4793490 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v1 & 2) == 0 ? w0 : w.Companion;
                if((v1 & 4) != 0) {
                    p2 = K.INSTANCE.getLambda-3$material3_release();
                }
                if((v1 & 8) != 0) {
                    q1 = K.INSTANCE.getLambda-4$material3_release();
                }
                if((v1 & 16) != 0) {
                    f1 = TopAppBarDefaults.INSTANCE.getTopAppBarExpandedHeight-D9Ej5fM();
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                    p11 = TopAppBarDefaults.INSTANCE.getWindowInsets(((s)o1), 6);
                }
                if((v1 & 0x40) == 0) {
                    t22 = t20;
                }
                else {
                    t22 = TopAppBarDefaults.INSTANCE.topAppBarColors(((s)o1), 6);
                    v2 &= 0xFFC7FFFF;
                }
                if((v1 & 0x80) == 0) {
                    u22 = u20;
                    v4 = v2;
                    t21 = t22;
                }
                else {
                    v4 = v2;
                    t21 = t22;
                    u22 = null;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                w2 = w0;
                t21 = t20;
                u22 = u20;
                v4 = v2;
            }
            ((s)o1).endDefaults();
            AppBarKt.a(w2, p0, a3.getValue(k0.INSTANCE.getHeadlineFont(), ((s)o1), 6), false, p2, q1, (g0.j.equals-impl0(f1, g0.j.Companion.getUnspecified-D9Ej5fM()) || g0.j.equals-impl0(f1, g0.j.Companion.getInfinity-D9Ej5fM()) ? TopAppBarDefaults.INSTANCE.getTopAppBarExpandedHeight-D9Ej5fM() : f1), p11, t21, u22, ((s)o1), 0xE000 & v4 << 6 | (v4 >> 3 & 14 | 0xC00 | v4 << 3 & 0x70) | 0x70000 & v4 << 6 | 0x1C00000 & v4 << 6 | 0xE000000 & v4 << 6 | v4 << 6 & 0x70000000, 0);
            p12 = p11;
            f2 = f1;
            q2 = q1;
            w1 = w2;
            p3 = p2;
            u21 = u22;
        }
        else {
            ((s)o1).skipToGroupEnd();
            t21 = t20;
            w1 = w0;
            p3 = p2;
            q2 = q1;
            f2 = f1;
            p12 = p11;
            u21 = u20;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(p0, w1, p3, q2, f2, p12, t21, u21, v, v1) {
                final int $$changed;
                final int $$default;
                final q $actions;
                final T2 $colors;
                final float $expandedHeight;
                final w $modifier;
                final p $navigationIcon;
                final U2 $scrollBehavior;
                final p $title;
                final p1 $windowInsets;

                {
                    this.$title = p0;
                    this.$modifier = w0;
                    this.$navigationIcon = p1;
                    this.$actions = q0;
                    this.$expandedHeight = f;
                    this.$windowInsets = p10;
                    this.$colors = t20;
                    this.$scrollBehavior = u20;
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
                    AppBarKt.TopAppBar-GHTll3U(this.$title, this.$modifier, this.$navigationIcon, this.$actions, this.$expandedHeight, this.$windowInsets, this.$colors, this.$scrollBehavior, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void a(w w0, p p0, androidx.compose.ui.text.k0 k00, boolean z, p p1, q q0, float f, p1 p10, T2 t20, U2 u20, o o0, int v, int v1) {
        w w3;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xEB9A8521);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(k00) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(p1) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o1).changed(f) ? 0x100000 : 0x80000);
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o1).changed(p10) ? 0x800000 : 0x400000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o1).changed(t20) ? 0x4000000 : 0x2000000);
        }
        if((v1 & 0x200) != 0) {
            v2 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v2 |= (((s)o1).changed(u20) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) == 306783378 && ((s)o1).getSkipping()) {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        else {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            if(Float.isNaN(f) || f == Infinityf) {
                throw new IllegalArgumentException("The expandedHeight is expected to be specified and finite");
            }
            float f1 = B.coerceAtLeast(((g0.e)((s)o1).consume(CompositionLocalsKt.getLocalDensity())).toPx-0680j_4(f), 0.0f);
            boolean z1 = ((s)o1).changed(f1);
            Object object0 = ((s)o1).rememberedValue();
            if(((v2 & 0x70000000) == 0x20000000 | z1) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new AppBarKt.SingleRowTopAppBar.2.1(u20, f1);
                ((s)o1).updateRememberedValue(object0);
            }
            EffectsKt.SideEffect(((U7.a)object0), ((s)o1), 0);
            Object object1 = ((s)o1).rememberedValue();
            if((v2 & 0x70000000) == 0x20000000 || object1 == o.Companion.getEmpty()) {
                object1 = N1.derivedStateOf(new AppBarKt.SingleRowTopAppBar.colorTransitionFraction.2.1(u20));
                ((s)o1).updateRememberedValue(object1);
            }
            a2 a20 = e0.animateColorAsState-euL9pac(t20.containerColor-vNxB06k$material3_release(((Number)((a2)object1).getValue()).floatValue()), androidx.compose.animation.core.f.spring$default(0.0f, 400.0f, null, 5, null), null, null, ((s)o1), 0x30, 12);
            androidx.compose.runtime.internal.a a0 = b.rememberComposableLambda(1370231018, true, new AppBarKt.SingleRowTopAppBar.actionsRow.1(q0), ((s)o1), 54);
            ((s)o1).startReplaceGroup(0xB8DB07DB);
            if(u20 == null || u20.isPinned()) {
                w3 = w.Companion;
            }
            else {
                t t0 = w.Companion;
                Orientation orientation0 = Orientation.Vertical;
                Object object2 = ((s)o1).rememberedValue();
                if((v2 & 0x70000000) == 0x20000000 || object2 == o.Companion.getEmpty()) {
                    object2 = new AppBarKt.SingleRowTopAppBar.appBarDragModifier.1.1(u20);
                    ((s)o1).updateRememberedValue(object2);
                }
                D d0 = DraggableKt.rememberDraggableState(((l)object2), ((s)o1), 0);
                Object object3 = ((s)o1).rememberedValue();
                if((v2 & 0x70000000) == 0x20000000 || object3 == o.Companion.getEmpty()) {
                    object3 = new AppBarKt.SingleRowTopAppBar.appBarDragModifier.2.1(u20, null);
                    ((s)o1).updateRememberedValue(object3);
                }
                w3 = DraggableKt.draggable$default(t0, d0, orientation0, false, null, false, null, ((q)object3), false, 0xBC, null);
            }
            ((s)o1).endReplaceGroup();
            SurfaceKt.Surface-T9BRK9s(w2.then(w3), null, ((b0)a20.getValue()).unbox-impl(), 0L, 0.0f, 0.0f, null, b.rememberComposableLambda(0x8C24E366, true, new AppBarKt.SingleRowTopAppBar.3(p10, f, u20, t20, p0, k00, z, p1, a0), ((s)o1), 54), ((s)o1), 0xC00000, 0x7A);
            w1 = w2;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new AppBarKt.SingleRowTopAppBar.4(w1, p0, k00, z, p1, q0, f, p10, t20, u20, v, v1));
        }
    }

    public static final void access$SingleRowTopAppBar-cJHQLPU(w w0, p p0, androidx.compose.ui.text.k0 k00, boolean z, p p1, q q0, float f, p1 p10, T2 t20, U2 u20, o o0, int v, int v1) {
        AppBarKt.a(w0, p0, k00, z, p1, q0, f, p10, t20, u20, o0, v, v1);
    }

    public static final void access$TopAppBarLayout-kXwM9vE(w w0, R1 r10, long v, long v1, long v2, p p0, androidx.compose.ui.text.k0 k00, float f, androidx.compose.foundation.layout.A a0, androidx.compose.foundation.layout.s s0, int v3, boolean z, p p1, p p2, o o0, int v4, int v5) {
        o o1 = ((s)o0).startRestartGroup(0xD3BF3AC8);
        int v6 = (v4 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v4 : v4;
        int v7 = 16;
        if((v4 & 0x30) == 0) {
            v6 |= (((v4 & 0x40) == 0 ? ((s)o1).changed(r10) : ((s)o1).changedInstance(r10)) ? 0x20 : 16);
        }
        int v8 = 0x80;
        if((v4 & 0x180) == 0) {
            v6 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        int v9 = 0x400;
        int v10 = (v4 & 0xC00) == 0 ? v6 | (((s)o1).changed(v1) ? 0x800 : 0x400) : v6;
        if((v4 & 0x6000) == 0) {
            v10 |= (((s)o1).changed(v2) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v4) == 0) {
            v10 |= (((s)o1).changedInstance(p0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v4) == 0) {
            v10 |= (((s)o1).changed(k00) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v4) == 0) {
            v10 |= (((s)o1).changed(f) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v4) == 0) {
            v10 |= (((s)o1).changed(a0) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v4) == 0) {
            v10 |= (((s)o1).changed(s0) ? 0x20000000 : 0x10000000);
        }
        int v11 = (v5 & 6) == 0 ? (((s)o1).changed(v3) ? 4 : 2) | v5 : v5;
        if((v5 & 0x30) == 0) {
            if(((s)o1).changed(z)) {
                v7 = 0x20;
            }
            v11 |= v7;
        }
        if((v5 & 0x180) == 0) {
            if(((s)o1).changedInstance(p1)) {
                v8 = 0x100;
            }
            v11 |= v8;
        }
        if((v5 & 0xC00) == 0) {
            if(((s)o1).changedInstance(p2)) {
                v9 = 0x800;
            }
            v11 |= v9;
        }
        if((306783379 & v10) != 306783378 || (v11 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            int v12 = (v10 & 0x70) == 0x20 || (v10 & 0x40) != 0 && ((s)o1).changedInstance(r10) ? 1 : 0;
            s s1 = (s)o1;
            Object object0 = s1.rememberedValue();
            if((v12 | ((0x70000000 & v10) == 0x20000000 ? 1 : 0) | ((0xE000000 & v10) == 0x4000000 ? 1 : 0) | ((v11 & 14) == 4 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new AppBarKt.TopAppBarLayout.2.1(r10, s0, a0, v3);
                s1.updateRememberedValue(object0);
            }
            int v13 = k.getCurrentCompositeKeyHash(s1, 0);
            F f1 = s1.getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(s1, w0);
            f f2 = androidx.compose.ui.node.g.Companion;
            U7.a a1 = f2.getConstructor();
            if(s1.getApplier() == null) {
                k.invalidApplier();
            }
            s1.startReusableNode();
            if(s1.getInserting()) {
                s1.createNode(a1);
            }
            else {
                s1.useNode();
            }
            p p3 = com.google.common.base.z.e(f2, s1, ((n0)object0), s1, f1);
            if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v13)) {
                com.google.common.base.z.w(v13, s1, v13, p3);
            }
            Updater.set-impl(s1, w1, f2.getSetModifier());
            t t0 = w.Companion;
            w w2 = P.layoutId(t0, "navigationIcon");
            float f3 = AppBarKt.h;
            w w3 = PaddingKt.padding-qDBjuR0$default(w2, f3, 0.0f, 0.0f, 0.0f, 14, null);
            androidx.compose.ui.d d0 = androidx.compose.ui.g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v14 = k.getCurrentCompositeKeyHash(s1, 0);
            F f4 = s1.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s1, w3);
            U7.a a2 = f2.getConstructor();
            if(s1.getApplier() == null) {
                k.invalidApplier();
            }
            s1.startReusableNode();
            if(s1.getInserting()) {
                s1.createNode(a2);
            }
            else {
                s1.useNode();
            }
            p p4 = com.google.common.base.z.e(f2, s1, n00, s1, f4);
            if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v14)) {
                com.google.common.base.z.w(v14, s1, v14, p4);
            }
            Updater.set-impl(s1, w4, f2.getSetModifier());
            CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(b0.box-impl(v)), p1, s1, v11 >> 3 & 0x70 | a1.$stable);
            s1.endNode();
            w w5 = PaddingKt.padding-VpY3zN4$default(P.layoutId(t0, "title"), f3, 0.0f, 2, null);
            w w6 = z ? androidx.compose.ui.semantics.q.clearAndSetSemantics(t0, AppBarKt.TopAppBarLayout.1.2.INSTANCE) : t0;
            w w7 = w0.graphicsLayer-Ap8cVGQ$default(w5.then(w6), 0.0f, 0.0f, f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0x1FFFB, null);
            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v15 = k.getCurrentCompositeKeyHash(s1, 0);
            F f5 = s1.getCurrentCompositionLocalMap();
            w w8 = n.materializeModifier(s1, w7);
            U7.a a3 = f2.getConstructor();
            if(s1.getApplier() == null) {
                k.invalidApplier();
            }
            s1.startReusableNode();
            if(s1.getInserting()) {
                s1.createNode(a3);
            }
            else {
                s1.useNode();
            }
            p p5 = com.google.common.base.z.e(f2, s1, n01, s1, f5);
            if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v15)) {
                com.google.common.base.z.w(v15, s1, v15, p5);
            }
            Updater.set-impl(s1, w8, f2.getSetModifier());
            ProvideContentColorTextStyleKt.ProvideContentColorTextStyle-3J-VO9M(v1, k00, p0, s1, v10 >> 15 & 0x70 | v10 >> 9 & 14 | v10 >> 9 & 0x380);
            s1.endNode();
            w w9 = PaddingKt.padding-qDBjuR0$default(P.layoutId(t0, "actionIcons"), 0.0f, 0.0f, f3, 0.0f, 11, null);
            n0 n02 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v16 = k.getCurrentCompositeKeyHash(s1, 0);
            F f6 = s1.getCurrentCompositionLocalMap();
            w w10 = n.materializeModifier(s1, w9);
            U7.a a4 = f2.getConstructor();
            if(s1.getApplier() == null) {
                k.invalidApplier();
            }
            s1.startReusableNode();
            if(s1.getInserting()) {
                s1.createNode(a4);
            }
            else {
                s1.useNode();
            }
            p p6 = com.google.common.base.z.e(f2, s1, n02, s1, f6);
            if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v16)) {
                com.google.common.base.z.w(v16, s1, v16, p6);
            }
            Updater.set-impl(s1, w10, f2.getSetModifier());
            CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(b0.box-impl(v2)), p2, s1, v11 >> 6 & 0x70 | 8);
            s1.endNode();
            s1.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new AppBarKt.TopAppBarLayout.3(w0, r10, v, v1, v2, p0, k00, f, a0, s0, v3, z, p1, p2, v4, v5));
        }
    }

    public static final void access$TwoRowsTopAppBar-nS6u9G4(w w0, p p0, androidx.compose.ui.text.k0 k00, float f, p p1, androidx.compose.ui.text.k0 k01, p p2, q q0, float f1, float f2, p1 p10, T2 t20, U2 u20, o o0, int v, int v1, int v2) {
        AppBarKt.b(w0, p0, k00, f, p1, k01, p2, q0, f1, f2, p10, t20, u20, o0, v, v1, v2);
    }

    public static final float access$getFABHorizontalPadding$p() {
        return AppBarKt.c;
    }

    public static final float access$getFABVerticalPadding$p() {
        return AppBarKt.d;
    }

    public static final float access$getTopAppBarTitleInset$p() {
        return AppBarKt.i;
    }

    public static final Object access$settleAppBar(W2 w20, float f, z z0, e e0, d d0) {
        e e1;
        Ref.FloatRef ref$FloatRef0;
        AppBarKt.settleAppBar.1 appBarKt$settleAppBar$10;
        W2 w21 = w20;
        if(d0 instanceof AppBarKt.settleAppBar.1) {
            appBarKt$settleAppBar$10 = (AppBarKt.settleAppBar.1)d0;
            int v = appBarKt$settleAppBar$10.label;
            if((v & 0x80000000) == 0) {
                appBarKt$settleAppBar$10 = new AppBarKt.settleAppBar.1(d0);
            }
            else {
                appBarKt$settleAppBar$10.label = v ^ 0x80000000;
            }
        }
        else {
            appBarKt$settleAppBar$10 = new AppBarKt.settleAppBar.1(d0);
        }
        Object object0 = appBarKt$settleAppBar$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(appBarKt$settleAppBar$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(w20.getCollapsedFraction() < 0.01f || w20.getCollapsedFraction() == 1.0f) {
                    return J.box-impl(J.Companion.getZero-9UxMQ8M());
                }
                ref$FloatRef0 = new Ref.FloatRef();
                ref$FloatRef0.element = f;
                if(z0 == null || Math.abs(f) <= 1.0f) {
                    e1 = e0;
                }
                else {
                    Ref.FloatRef ref$FloatRef1 = new Ref.FloatRef();
                    androidx.compose.animation.core.g g0 = h.AnimationState$default(0.0f, f, 0L, 0L, false, 28, null);
                    AppBarKt.settleAppBar.2 appBarKt$settleAppBar$20 = new AppBarKt.settleAppBar.2(ref$FloatRef1, w21, ref$FloatRef0);
                    appBarKt$settleAppBar$10.L$0 = w21;
                    e1 = e0;
                    appBarKt$settleAppBar$10.L$1 = e1;
                    appBarKt$settleAppBar$10.L$2 = ref$FloatRef0;
                    appBarKt$settleAppBar$10.label = 1;
                    if(SuspendAnimationKt.animateDecay$default(g0, z0, false, appBarKt$settleAppBar$20, appBarKt$settleAppBar$10, 2, null) == object1) {
                        return object1;
                    }
                }
                goto label_39;
            }
            case 1: {
                Ref.FloatRef ref$FloatRef2 = (Ref.FloatRef)appBarKt$settleAppBar$10.L$2;
                e e2 = (e)appBarKt$settleAppBar$10.L$1;
                W2 w22 = (W2)appBarKt$settleAppBar$10.L$0;
                r.throwOnFailure(object0);
                ref$FloatRef0 = ref$FloatRef2;
                e1 = e2;
                w21 = w22;
            label_39:
                if(e1 != null && w21.getHeightOffset() < 0.0f && w21.getHeightOffset() > w21.getHeightOffsetLimit()) {
                    androidx.compose.animation.core.g g1 = h.AnimationState$default(w21.getHeightOffset(), 0.0f, 0L, 0L, false, 30, null);
                    float f1 = w21.getCollapsedFraction() < 0.5f ? 0.0f : w21.getHeightOffsetLimit();
                    AppBarKt.settleAppBar.3 appBarKt$settleAppBar$30 = new AppBarKt.settleAppBar.3(w21);
                    appBarKt$settleAppBar$10.L$0 = ref$FloatRef0;
                    appBarKt$settleAppBar$10.L$1 = null;
                    appBarKt$settleAppBar$10.L$2 = null;
                    appBarKt$settleAppBar$10.label = 2;
                    if(SuspendAnimationKt.animateTo$default(g1, O7.a.boxFloat(f1), e1, false, appBarKt$settleAppBar$30, appBarKt$settleAppBar$10, 4, null) == object1) {
                        return object1;
                    }
                }
                break;
            }
            case 2: {
                Ref.FloatRef ref$FloatRef3 = (Ref.FloatRef)appBarKt$settleAppBar$10.L$0;
                r.throwOnFailure(object0);
                ref$FloatRef0 = ref$FloatRef3;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return J.box-impl(g0.K.Velocity(0.0f, ref$FloatRef0.element));
    }

    public static final Object access$settleAppBarBottom(i i0, float f, z z0, e e0, d d0) {
        e e1;
        Ref.FloatRef ref$FloatRef0;
        i i1;
        AppBarKt.settleAppBarBottom.1 appBarKt$settleAppBarBottom$10;
        if(d0 instanceof AppBarKt.settleAppBarBottom.1) {
            appBarKt$settleAppBarBottom$10 = (AppBarKt.settleAppBarBottom.1)d0;
            int v = appBarKt$settleAppBarBottom$10.label;
            if((v & 0x80000000) == 0) {
                appBarKt$settleAppBarBottom$10 = new AppBarKt.settleAppBarBottom.1(d0);
            }
            else {
                appBarKt$settleAppBarBottom$10.label = v ^ 0x80000000;
            }
        }
        else {
            appBarKt$settleAppBarBottom$10 = new AppBarKt.settleAppBarBottom.1(d0);
        }
        Object object0 = appBarKt$settleAppBarBottom$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(appBarKt$settleAppBarBottom$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                i1 = (j)i0;
                if(((j)i1).getCollapsedFraction() < 0.01f || ((j)i1).getCollapsedFraction() == 1.0f) {
                    return J.box-impl(J.Companion.getZero-9UxMQ8M());
                }
                ref$FloatRef0 = new Ref.FloatRef();
                ref$FloatRef0.element = f;
                if(z0 == null || Math.abs(f) <= 1.0f) {
                    e1 = e0;
                }
                else {
                    Ref.FloatRef ref$FloatRef1 = new Ref.FloatRef();
                    androidx.compose.animation.core.g g0 = h.AnimationState$default(0.0f, f, 0L, 0L, false, 28, null);
                    AppBarKt.settleAppBarBottom.2 appBarKt$settleAppBarBottom$20 = new AppBarKt.settleAppBarBottom.2(ref$FloatRef1, i1, ref$FloatRef0);
                    appBarKt$settleAppBarBottom$10.L$0 = i1;
                    e1 = e0;
                    appBarKt$settleAppBarBottom$10.L$1 = e1;
                    appBarKt$settleAppBarBottom$10.L$2 = ref$FloatRef0;
                    appBarKt$settleAppBarBottom$10.label = 1;
                    if(SuspendAnimationKt.animateDecay$default(g0, z0, false, appBarKt$settleAppBarBottom$20, appBarKt$settleAppBarBottom$10, 2, null) == object1) {
                        return object1;
                    }
                }
                goto label_39;
            }
            case 1: {
                Ref.FloatRef ref$FloatRef2 = (Ref.FloatRef)appBarKt$settleAppBarBottom$10.L$2;
                e e2 = (e)appBarKt$settleAppBarBottom$10.L$1;
                i i2 = (i)appBarKt$settleAppBarBottom$10.L$0;
                r.throwOnFailure(object0);
                e1 = e2;
                ref$FloatRef0 = ref$FloatRef2;
                i1 = i2;
            label_39:
                if(e1 != null && ((j)i1).getHeightOffset() < 0.0f && ((j)i1).getHeightOffset() > ((j)i1).getHeightOffsetLimit()) {
                    androidx.compose.animation.core.g g1 = h.AnimationState$default(((j)i1).getHeightOffset(), 0.0f, 0L, 0L, false, 30, null);
                    float f1 = ((j)i1).getCollapsedFraction() < 0.5f ? 0.0f : ((j)i1).getHeightOffsetLimit();
                    AppBarKt.settleAppBarBottom.3 appBarKt$settleAppBarBottom$30 = new AppBarKt.settleAppBarBottom.3(((j)i1));
                    appBarKt$settleAppBarBottom$10.L$0 = ref$FloatRef0;
                    appBarKt$settleAppBarBottom$10.L$1 = null;
                    appBarKt$settleAppBarBottom$10.L$2 = null;
                    appBarKt$settleAppBarBottom$10.label = 2;
                    if(SuspendAnimationKt.animateTo$default(g1, O7.a.boxFloat(f1), e1, false, appBarKt$settleAppBarBottom$30, appBarKt$settleAppBarBottom$10, 4, null) == object1) {
                        return object1;
                    }
                }
                break;
            }
            case 2: {
                Ref.FloatRef ref$FloatRef3 = (Ref.FloatRef)appBarKt$settleAppBarBottom$10.L$0;
                r.throwOnFailure(object0);
                ref$FloatRef0 = ref$FloatRef3;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return J.box-impl(g0.K.Velocity(0.0f, ref$FloatRef0.element));
    }

    public static final void b(w w0, p p0, androidx.compose.ui.text.k0 k00, float f, p p1, androidx.compose.ui.text.k0 k01, p p2, q q0, float f1, float f2, p1 p10, T2 t20, U2 u20, o o0, int v, int v1, int v2) {
        w w3;
        float f3;
        w w1;
        int v6;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x45B079A0);
        if((v2 & 1) == 0) {
            v3 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v3 = v | 6;
        }
        int v4 = 16;
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v3 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        int v5 = 0x80;
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v3 |= (((s)o1).changed(k00) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v3 |= (((s)o1).changed(f) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v3 |= (((s)o1).changedInstance(p1) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v3 |= (((s)o1).changed(k01) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v3 |= (((s)o1).changedInstance(p2) ? 0x100000 : 0x80000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v3 |= (((s)o1).changedInstance(q0) ? 0x800000 : 0x400000);
        }
        if((v2 & 0x100) != 0) {
            v3 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v3 |= (((s)o1).changed(f1) ? 0x4000000 : 0x2000000);
        }
        if((v2 & 0x200) != 0) {
            v3 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v3 |= (((s)o1).changed(f2) ? 0x20000000 : 0x10000000);
        }
        if((v2 & 0x400) == 0) {
            v6 = (v1 & 6) == 0 ? v1 | (((s)o1).changed(p10) ? 4 : 2) : v1;
        }
        else {
            v6 = v1 | 6;
        }
        if((v2 & 0x800) != 0) {
            v6 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            if(((s)o1).changed(t20)) {
                v4 = 0x20;
            }
            v6 |= v4;
        }
        if((v2 & 0x1000) != 0) {
            v6 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            if(((s)o1).changed(u20)) {
                v5 = 0x100;
            }
            v6 |= v5;
        }
        if((306783379 & v3) == 306783378 && (v6 & 0x93) == 0x92 && ((s)o1).getSkipping()) {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        else {
            w w2 = (v2 & 1) == 0 ? w0 : w.Companion;
            if(Float.isNaN(f1) || f1 == Infinityf) {
                throw new IllegalArgumentException("The collapsedHeight is expected to be specified and finite");
            }
            if(Float.isNaN(f2) || f2 == Infinityf) {
                throw new IllegalArgumentException("The expandedHeight is expected to be specified and finite");
            }
            if(g0.j.compareTo-0680j_4(f2, f1) < 0) {
                throw new IllegalArgumentException("The expandedHeight is expected to be greater or equal to the collapsedHeight");
            }
            Ref.FloatRef ref$FloatRef0 = new Ref.FloatRef();
            Ref.FloatRef ref$FloatRef1 = new Ref.FloatRef();
            Ref.IntRef ref$IntRef0 = new Ref.IntRef();
            g0.e e0 = (g0.e)((s)o1).consume(CompositionLocalsKt.getLocalDensity());
            ref$FloatRef0.element = e0.toPx-0680j_4(f2);
            ref$FloatRef1.element = e0.toPx-0680j_4(f1);
            ref$IntRef0.element = e0.roundToPx-0680j_4(f);
            boolean z = ((s)o1).changed(ref$FloatRef1.element);
            boolean z1 = ((s)o1).changed(ref$FloatRef0.element);
            Object object0 = ((s)o1).rememberedValue();
            if(((v6 & 0x380) == 0x100 | z | z1) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new AppBarKt.TwoRowsTopAppBar.5.1(u20, ref$FloatRef1, ref$FloatRef0);
                ((s)o1).updateRememberedValue(object0);
            }
            EffectsKt.SideEffect(((U7.a)object0), ((s)o1), 0);
            if(u20 == null) {
                f3 = 0.0f;
            }
            else {
                W2 w20 = u20.getState();
                f3 = w20 == null ? 0.0f : w20.getCollapsedFraction();
            }
            long v7 = t20.containerColor-vNxB06k$material3_release(f3);
            androidx.compose.runtime.internal.a a0 = b.rememberComposableLambda(0xFAAB5369, true, new AppBarKt.TwoRowsTopAppBar.actionsRow.1(q0), ((s)o1), 54);
            float f4 = AppBarKt.e.transform(f3);
            int v8 = f3 < 0.5f ? 1 : 0;
            ((s)o1).startReplaceGroup(0x61D3BEC8);
            if(u20 == null || u20.isPinned()) {
                w3 = w.Companion;
            }
            else {
                t t0 = w.Companion;
                Orientation orientation0 = Orientation.Vertical;
                Object object1 = ((s)o1).rememberedValue();
                if((v6 & 0x380) == 0x100 || object1 == o.Companion.getEmpty()) {
                    object1 = new AppBarKt.TwoRowsTopAppBar.appBarDragModifier.1.1(u20);
                    ((s)o1).updateRememberedValue(object1);
                }
                boolean z2 = false;
                D d0 = DraggableKt.rememberDraggableState(((l)object1), ((s)o1), 0);
                if((v6 & 0x380) == 0x100) {
                    z2 = true;
                }
                Object object2 = ((s)o1).rememberedValue();
                if(z2 || object2 == o.Companion.getEmpty()) {
                    object2 = new AppBarKt.TwoRowsTopAppBar.appBarDragModifier.2.1(u20, null);
                    ((s)o1).updateRememberedValue(object2);
                }
                w3 = DraggableKt.draggable$default(t0, d0, orientation0, false, null, false, null, ((q)object2), false, 0xBC, null);
            }
            ((s)o1).endReplaceGroup();
            SurfaceKt.Surface-T9BRK9s(w2.then(w3), null, v7, 0L, 0.0f, 0.0f, null, b.rememberComposableLambda(-1350062619, true, new AppBarKt.TwoRowsTopAppBar.6(p10, f1, t20, p1, k01, f4, ((boolean)v8), p2, a0, f2, u20, p0, k00, 1.0f - f3, ref$IntRef0, ((boolean)(v8 ^ 1))), ((s)o1), 54), ((s)o1), 0xC00000, 0x7A);
            w1 = w2;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new AppBarKt.TwoRowsTopAppBar.7(w1, p0, k00, f, p1, k01, p2, q0, f1, f2, p10, t20, u20, v, v1, v2));
        }
    }

    public static final float getBottomAppBarVerticalPadding() {
        return AppBarKt.b;
    }

    public static final x getTopTitleAlphaEasing() {
        return AppBarKt.e;
    }

    public static final i rememberBottomAppBarState(float f, float f1, float f2, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            f = -3.402823E+38f;
        }
        if((v1 & 2) != 0) {
            f1 = 0.0f;
        }
        if((v1 & 4) != 0) {
            f2 = 0.0f;
        }
        int v2 = 0;
        androidx.compose.runtime.saveable.i i0 = i.Companion.getSaver();
        int v3 = ((v & 14 ^ 6) <= 4 || !((s)o0).changed(f)) && (v & 6) != 4 ? 0 : 1;
        int v4 = ((v & 0x70 ^ 0x30) <= 0x20 || !((s)o0).changed(f1)) && (v & 0x30) != 0x20 ? 0 : 1;
        if((v & 0x380 ^ 0x180) > 0x100 && ((s)o0).changed(f2) || (v & 0x180) == 0x100) {
            v2 = 1;
        }
        Object object0 = ((s)o0).rememberedValue();
        if((v3 | v4 | v2) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new U7.a(f, f1, f2) {
                final float $initialContentOffset;
                final float $initialHeightOffset;
                final float $initialHeightOffsetLimit;

                {
                    this.$initialHeightOffsetLimit = f;
                    this.$initialHeightOffset = f1;
                    this.$initialContentOffset = f2;
                    super(0);
                }

                public final i invoke() {
                    return AppBarKt.BottomAppBarState(this.$initialHeightOffsetLimit, this.$initialHeightOffset, this.$initialContentOffset);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
            ((s)o0).updateRememberedValue(object0);
        }
        return (i)RememberSaveableKt.rememberSaveable(new Object[0], i0, null, ((U7.a)object0), ((s)o0), 0, 4);
    }

    public static final W2 rememberTopAppBarState(float f, float f1, float f2, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            f = -3.402823E+38f;
        }
        if((v1 & 2) != 0) {
            f1 = 0.0f;
        }
        if((v1 & 4) != 0) {
            f2 = 0.0f;
        }
        int v2 = 0;
        androidx.compose.runtime.saveable.i i0 = W2.Companion.getSaver();
        int v3 = ((v & 14 ^ 6) <= 4 || !((s)o0).changed(f)) && (v & 6) != 4 ? 0 : 1;
        int v4 = ((v & 0x70 ^ 0x30) <= 0x20 || !((s)o0).changed(f1)) && (v & 0x30) != 0x20 ? 0 : 1;
        if((v & 0x380 ^ 0x180) > 0x100 && ((s)o0).changed(f2) || (v & 0x180) == 0x100) {
            v2 = 1;
        }
        Object object0 = ((s)o0).rememberedValue();
        if((v3 | v4 | v2) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new U7.a(f, f1, f2) {
                final float $initialContentOffset;
                final float $initialHeightOffset;
                final float $initialHeightOffsetLimit;

                {
                    this.$initialHeightOffsetLimit = f;
                    this.$initialHeightOffset = f1;
                    this.$initialContentOffset = f2;
                    super(0);
                }

                public final W2 invoke() {
                    return new W2(this.$initialHeightOffsetLimit, this.$initialHeightOffset, this.$initialContentOffset);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
            ((s)o0).updateRememberedValue(object0);
        }
        return (W2)RememberSaveableKt.rememberSaveable(new Object[0], i0, null, ((U7.a)object0), ((s)o0), 0, 4);
    }
}

