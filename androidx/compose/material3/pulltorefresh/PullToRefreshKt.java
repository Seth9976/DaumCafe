package androidx.compose.material3.pulltorefresh;

import B.e;
import O.i;
import O.j;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import Z7.B;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.E0;
import androidx.compose.animation.core.G;
import androidx.compose.animation.core.f;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.B1;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.Y0;
import androidx.compose.ui.graphics.Z;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.r;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public abstract class PullToRefreshKt {
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final float f;
    public static final E0 g;

    static {
        PullToRefreshKt.a = 2.5f;
        PullToRefreshKt.b = 5.5f;
        PullToRefreshKt.c = 16.0f;
        PullToRefreshKt.d = 40.0f;
        PullToRefreshKt.e = 10.0f;
        PullToRefreshKt.f = 5.0f;
        PullToRefreshKt.g = f.tween$default(300, 0, G.getLinearEasing(), 2, null);
    }

    public static final void PullToRefreshBox(boolean z, a a0, w w0, b b0, g g0, q q0, q q1, o o0, int v, int v1) {
        q q2;
        g g1;
        b b1;
        w w1;
        int v3;
        w w2;
        q q3;
        b b2;
        g g2;
        b b3;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x716CCFB3);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= ((v1 & 8) != 0 || !((s)o1).changed(b0) ? 0x400 : 0x800);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(g0) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o1).changedInstance(q1) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v2) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v1 & 4) == 0 ? w0 : w.Companion;
                if((v1 & 8) == 0) {
                    b3 = b0;
                }
                else {
                    b3 = PullToRefreshKt.rememberPullToRefreshState(((s)o1), 0);
                    v2 &= 0xFFFFE3FF;
                }
                g g3 = (v1 & 16) == 0 ? g0 : g.Companion.getTopStart();
                if((v1 & 0x20) == 0) {
                    g2 = g3;
                    b2 = b3;
                    q3 = q0;
                    v3 = v2;
                    w2 = w3;
                }
                else {
                    q3 = androidx.compose.runtime.internal.b.rememberComposableLambda(0x76905819, true, new q(b3, z) {
                        final boolean $isRefreshing;
                        final b $state;

                        {
                            this.$state = b0;
                            this.$isRefreshing = z;
                            super(3);
                        }

                        @Override  // U7.q
                        public Object invoke(Object object0, Object object1, Object object2) {
                            this.invoke(((C)object0), ((o)object1), ((Number)object2).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(C c0, o o0, int v) {
                            if((((v & 6) == 0 ? v | (((s)o0).changed(c0) ? 4 : 2) : v) & 19) == 18 && ((s)o0).getSkipping()) {
                                ((s)o0).skipToGroupEnd();
                                return;
                            }
                            w w0 = c0.align(w.Companion, g.Companion.getTopCenter());
                            PullToRefreshDefaults.INSTANCE.Indicator-2poqoh4(this.$state, this.$isRefreshing, w0, 0L, 0L, 0.0f, o0, 0x180000, 56);
                        }
                    }, ((s)o1), 54);
                    w2 = w3;
                    g2 = g3;
                    b2 = b3;
                    v3 = v2;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                }
                g2 = g0;
                b2 = b0;
                q3 = q0;
                w2 = w0;
                v3 = v2;
            }
            ((s)o1).endDefaults();
            w w4 = PullToRefreshKt.pullToRefresh-Z4HSEVQ$default(w2, z, b2, false, 0.0f, a0, 12, null);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g2, false);
            int v4 = k.getCurrentCompositeKeyHash(((s)o1), 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w5 = n.materializeModifier(((s)o1), w4);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            a a1 = f1.getConstructor();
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
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v4)) {
                z.w(v4, ((s)o2), v4, p0);
            }
            Updater.set-impl(((s)o2), w5, f1.getSetModifier());
            q1.invoke(BoxScopeInstance.INSTANCE, ((s)o1), ((int)(v3 >> 15 & 0x70 | 6)));
            q3.invoke(BoxScopeInstance.INSTANCE, ((s)o1), ((int)(v3 >> 12 & 0x70 | 6)));
            ((s)o1).endNode();
            q2 = q3;
            b1 = b2;
            g1 = g2;
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            b1 = b0;
            g1 = g0;
            q2 = q0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, a0, w1, b1, g1, q2, q1, v, v1) {
                final int $$changed;
                final int $$default;
                final q $content;
                final g $contentAlignment;
                final q $indicator;
                final boolean $isRefreshing;
                final w $modifier;
                final a $onRefresh;
                final b $state;

                {
                    this.$isRefreshing = z;
                    this.$onRefresh = a0;
                    this.$modifier = w0;
                    this.$state = b0;
                    this.$contentAlignment = g0;
                    this.$indicator = q0;
                    this.$content = q1;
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
                    PullToRefreshKt.PullToRefreshBox(this.$isRefreshing, this.$onRefresh, this.$modifier, this.$state, this.$contentAlignment, this.$indicator, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final b PullToRefreshState() {
        return new d();
    }

    public static final androidx.compose.material3.pulltorefresh.a access$ArrowValues(float f) {
        float f1 = Math.max(Math.min(1.0f, f) - 0.4f, 0.0f) * 5.0f / 3.0f;
        float f2 = B.coerceIn(Math.abs(f) - 1.0f, 0.0f, 2.0f);
        float f3 = (0.4f * f1 - 0.25f + (f2 - ((float)Math.pow(f2, 2.0)) / 4.0f)) * 0.5f;
        return new androidx.compose.material3.pulltorefresh.a(f3, f3 * 360.0f, (0.8f * f1 + f3) * 360.0f, Math.min(1.0f, f1));
    }

    public static final void access$CircularArrowProgressIndicator-RPmYEkk(a a0, long v, o o0, int v1) {
        s s0;
        o o1 = ((s)o0).startRestartGroup(0xDE0AC7E6);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v2 & 19) != 18 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).rememberedValue();
            androidx.compose.runtime.n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                U0 u00 = androidx.compose.ui.graphics.B.Path();
                int v3 = Y0.Companion.getEvenOdd-Rg-k1Os();
                object0 = (r)u00;
                ((r)object0).setFillType-oQ8Xj4U(v3);
                ((s)o1).updateRememberedValue(object0);
            }
            Object object1 = ((s)o1).rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = N1.derivedStateOf(new PullToRefreshKt.CircularArrowProgressIndicator.targetAlpha.2.1(a0));
                ((s)o1).updateRememberedValue(object1);
            }
            a2 a20 = AnimateAsStateKt.animateFloatAsState(((Number)((a2)object1).getValue()).floatValue(), PullToRefreshKt.g, 0.0f, null, null, ((s)o1), 0x30, 28);
            t t0 = w.Companion;
            int v4 = 1;
            Object object2 = ((s)o1).rememberedValue();
            if((v2 & 14) == 4 || object2 == n0.getEmpty()) {
                object2 = new PullToRefreshKt.CircularArrowProgressIndicator.1.1(a0);
                ((s)o1).updateRememberedValue(object2);
            }
            w w0 = SizeKt.size-3ABfNKs(androidx.compose.ui.semantics.q.semantics(t0, true, ((l)object2)), PullToRefreshKt.c);
            boolean z = ((s)o1).changed(a20);
            if((v2 & 0x70) != 0x20) {
                v4 = 0;
            }
            boolean z1 = ((s)o1).changedInstance(((U0)object0));
            Object object3 = ((s)o1).rememberedValue();
            if(((v2 & 14) == 4 | z | v4 | z1) != 0 || object3 == n0.getEmpty()) {
                s0 = (s)o1;
                PullToRefreshKt.CircularArrowProgressIndicator.2.1 pullToRefreshKt$CircularArrowProgressIndicator$2$10 = new PullToRefreshKt.CircularArrowProgressIndicator.2.1(a0, a20, v, ((U0)object0));
                s0.updateRememberedValue(pullToRefreshKt$CircularArrowProgressIndicator$2$10);
                object3 = pullToRefreshKt$CircularArrowProgressIndicator$2$10;
            }
            else {
                s0 = (s)o1;
            }
            CanvasKt.Canvas(w0, ((l)object3), s0, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new PullToRefreshKt.CircularArrowProgressIndicator.3(a0, v, v1));
        }
    }

    public static final void access$drawArrow-uDrxG_w(DrawScope drawScope0, U0 u00, O.l l0, long v, float f, androidx.compose.material3.pulltorefresh.a a0, float f1) {
        r r0 = (r)u00;
        r0.reset();
        r0.moveTo(0.0f, 0.0f);
        r0.lineTo(a0.getScale() * drawScope0.toPx-0680j_4(PullToRefreshKt.e) / 2.0f, a0.getScale() * drawScope0.toPx-0680j_4(PullToRefreshKt.f));
        r0.lineTo(a0.getScale() * drawScope0.toPx-0680j_4(PullToRefreshKt.e), 0.0f);
        r0.translate-k-4lQ0M(j.Offset(i.getX-impl(l0.getCenter-F1C5BW0()) + Math.min(l0.getWidth(), l0.getHeight()) / 2.0f - a0.getScale() * drawScope0.toPx-0680j_4(PullToRefreshKt.e) / 2.0f, i.getY-impl(l0.getCenter-F1C5BW0()) - drawScope0.toPx-0680j_4(f1)));
        float f2 = drawScope0.toPx-0680j_4(f1);
        long v1 = drawScope0.getCenter-F1C5BW0();
        androidx.compose.ui.graphics.drawscope.b b0 = (androidx.compose.ui.graphics.drawscope.b)drawScope0.getDrawContext();
        long v2 = b0.getSize-NH-jbRc();
        b0.getCanvas().save();
        try {
            ((androidx.compose.ui.graphics.drawscope.d)b0.getTransform()).rotate-Uv8p0NA(a0.getEndAngle() - f2, v1);
            DrawScope.drawPath-LG529CI$default(drawScope0, r0, v, f, new androidx.compose.ui.graphics.drawscope.o(drawScope0.toPx-0680j_4(f1), 0.0f, 0, 0, null, 30, null), null, 0, 0x30, null);
        }
        catch(Throwable throwable0) {
            e.A(b0, v2);
            throw throwable0;
        }
        e.A(b0, v2);
    }

    public static final void access$drawCircularIndicator-KzyDr3Q(DrawScope drawScope0, long v, float f, androidx.compose.material3.pulltorefresh.a a0, O.l l0, float f1) {
        DrawScope.drawArc-yD3GUKo$default(drawScope0, v, a0.getStartAngle(), a0.getEndAngle() - a0.getStartAngle(), false, l0.getTopLeft-F1C5BW0(), l0.getSize-NH-jbRc(), f, new androidx.compose.ui.graphics.drawscope.o(drawScope0.toPx-0680j_4(f1), 0.0f, B1.Companion.getButt-KaPHkGw(), 0, null, 26, null), null, 0, 0x300, null);
    }

    public static final float access$getArcRadius$p() {
        return PullToRefreshKt.b;
    }

    public static final float access$getStrokeWidth$p() {
        return PullToRefreshKt.a;
    }

    public static final float getSpinnerContainerSize() {
        return PullToRefreshKt.d;
    }

    public static final float getSpinnerSize() {
        return PullToRefreshKt.c;
    }

    public static final w pullToRefresh-Z4HSEVQ(w w0, boolean z, b b0, boolean z1, float f, a a0) {
        return w0.then(new PullToRefreshElement(z, a0, z1, b0, f, null));
    }

    public static w pullToRefresh-Z4HSEVQ$default(w w0, boolean z, b b0, boolean z1, float f, a a0, int v, Object object0) {
        if((v & 4) != 0) {
            z1 = true;
        }
        if((v & 8) != 0) {
            f = PullToRefreshDefaults.INSTANCE.getPositionalThreshold-D9Ej5fM();
        }
        return PullToRefreshKt.pullToRefresh-Z4HSEVQ(w0, z, b0, z1, f, a0);
    }

    public static final w pullToRefreshIndicator-wUdLESc(w w0, b b0, boolean z, float f, w1 w10, long v, float f1) {
        return BackgroundKt.background-bw27NRU(w0.graphicsLayer(androidx.compose.ui.draw.i.drawWithContent(SizeKt.size-3ABfNKs(w0, PullToRefreshKt.d), androidx.compose.material3.pulltorefresh.PullToRefreshKt.pullToRefreshIndicator.1.INSTANCE), new l(b0, z, f, f1, w10) {
            final float $elevation;
            final boolean $isRefreshing;
            final w1 $shape;
            final b $state;
            final float $threshold;

            {
                this.$state = b0;
                this.$isRefreshing = z;
                this.$threshold = f;
                this.$elevation = f1;
                this.$shape = w10;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((x0)object0));
                return L.INSTANCE;
            }

            public final void invoke(x0 x00) {
                float f = 0.0f;
                boolean z = Float.compare(((d)this.$state).getDistanceFraction(), 0.0f) > 0 || this.$isRefreshing;
                ((q1)x00).setTranslationY(((d)this.$state).getDistanceFraction() * ((float)((q1)x00).roundToPx-0680j_4(this.$threshold)) - O.r.getHeight-impl(((q1)x00).getSize-NH-jbRc()));
                if(z) {
                    f = ((q1)x00).toPx-0680j_4(this.$elevation);
                }
                ((q1)x00).setShadowElevation(f);
                ((q1)x00).setShape(this.$shape);
                ((q1)x00).setClip(true);
            }
        }), v, w10);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.pulltorefresh.PullToRefreshKt.pullToRefreshIndicator.1 extends Lambda implements l {
            public static final androidx.compose.material3.pulltorefresh.PullToRefreshKt.pullToRefreshIndicator.1 INSTANCE;

            static {
                androidx.compose.material3.pulltorefresh.PullToRefreshKt.pullToRefreshIndicator.1.INSTANCE = new androidx.compose.material3.pulltorefresh.PullToRefreshKt.pullToRefreshIndicator.1();
            }

            public androidx.compose.material3.pulltorefresh.PullToRefreshKt.pullToRefreshIndicator.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.graphics.drawscope.f)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.graphics.drawscope.f f0) {
                int v = Z.Companion.getIntersect-rtfAjoo();
                androidx.compose.ui.graphics.drawscope.b b0 = (androidx.compose.ui.graphics.drawscope.b)f0.getDrawContext();
                long v1 = b0.getSize-NH-jbRc();
                b0.getCanvas().save();
                try {
                    ((androidx.compose.ui.graphics.drawscope.d)b0.getTransform()).clipRect-N_I0leg(-3.402823E+38f, 0.0f, 3.402823E+38f, 3.402823E+38f, v);
                    ((Y)f0).drawContent();
                }
                catch(Throwable throwable0) {
                    e.A(b0, v1);
                    throw throwable0;
                }
                e.A(b0, v1);
            }
        }

    }

    public static w pullToRefreshIndicator-wUdLESc$default(w w0, b b0, boolean z, float f, w1 w10, long v, float f1, int v1, Object object0) {
        float f2 = (v1 & 4) == 0 ? f : PullToRefreshDefaults.INSTANCE.getPositionalThreshold-D9Ej5fM();
        w1 w11 = (v1 & 8) == 0 ? w10 : PullToRefreshDefaults.INSTANCE.getShape();
        long v2 = (v1 & 16) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
        return (v1 & 0x20) == 0 ? PullToRefreshKt.pullToRefreshIndicator-wUdLESc(w0, b0, z, f2, w11, v2, f1) : PullToRefreshKt.pullToRefreshIndicator-wUdLESc(w0, b0, z, f2, w11, v2, PullToRefreshDefaults.INSTANCE.getElevation-D9Ej5fM());
    }

    public static final b rememberPullToRefreshState(o o0, int v) {
        androidx.compose.runtime.saveable.i i0 = d.Companion.getSaver();
        return (d)RememberSaveableKt.rememberSaveable(new Object[0], i0, null, androidx.compose.material3.pulltorefresh.PullToRefreshKt.rememberPullToRefreshState.1.INSTANCE, o0, 0xC00, 4);

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/material3/pulltorefresh/d;", "invoke", "()Landroidx/compose/material3/pulltorefresh/d;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.pulltorefresh.PullToRefreshKt.rememberPullToRefreshState.1 extends Lambda implements a {
            public static final androidx.compose.material3.pulltorefresh.PullToRefreshKt.rememberPullToRefreshState.1 INSTANCE;

            static {
                androidx.compose.material3.pulltorefresh.PullToRefreshKt.rememberPullToRefreshState.1.INSTANCE = new androidx.compose.material3.pulltorefresh.PullToRefreshKt.rememberPullToRefreshState.1();
            }

            public androidx.compose.material3.pulltorefresh.PullToRefreshKt.rememberPullToRefreshState.1() {
                super(0);
            }

            public final d invoke() {
                return new d();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }
}

