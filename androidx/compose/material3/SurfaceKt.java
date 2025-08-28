package androidx.compose.material3;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.U;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.r;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.Z0;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.m1;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.e;
import g0.j;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public abstract class SurfaceKt {
    public static final Z0 a;

    static {
        SurfaceKt.a = CompositionLocalKt.compositionLocalOf$default(null, SurfaceKt.LocalAbsoluteTonalElevation.1.INSTANCE, 1, null);
    }

    public static final void Surface-T9BRK9s(w w0, w1 w10, long v, long v1, float f, float f1, r r0, p p0, o o0, int v2, int v3) {
        w w1 = (v3 & 1) == 0 ? w0 : w.Companion;
        long v4 = (v3 & 4) == 0 ? v : W0.INSTANCE.getColorScheme(o0, 6).getSurface-0d7_KjU();
        long v5 = (v3 & 8) == 0 ? v1 : I.contentColorFor-ek8zF_U(v4, o0, v2 >> 6 & 14);
        float f2 = j.constructor-impl(((j)((s)o0).consume(SurfaceKt.a)).unbox-impl() + ((v3 & 16) == 0 ? f : 0.0f));
        a1 a10 = Z.getLocalContentColor().provides(b0.box-impl(v5));
        j j0 = j.box-impl(f2);
        CompositionLocalKt.CompositionLocalProvider(new a1[]{a10, SurfaceKt.a.provides(j0)}, b.rememberComposableLambda(-70914509, true, new p(w1, ((v3 & 2) == 0 ? w10 : m1.getRectangleShape()), v4, f2, ((v3 & 0x40) == 0 ? r0 : null), ((v3 & 0x20) == 0 ? f1 : 0.0f), p0) {
            final float $absoluteElevation;
            final r $border;
            final long $color;
            final p $content;
            final w $modifier;
            final float $shadowElevation;
            final w1 $shape;

            {
                this.$modifier = w0;
                this.$shape = w10;
                this.$color = v;
                this.$absoluteElevation = f;
                this.$border = r0;
                this.$shadowElevation = f1;
                this.$content = p0;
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
                long v1 = SurfaceKt.access$surfaceColorAtElevation-CLU3JFs(this.$color, this.$absoluteElevation, o0, 0);
                float f = ((e)((s)o0).consume(CompositionLocalsKt.getLocalDensity())).toPx-0680j_4(this.$shadowElevation);
                w w0 = q.semantics(SurfaceKt.access$surface-XO-JAsU(this.$modifier, this.$shape, v1, this.$border, f), false, androidx.compose.material3.SurfaceKt.Surface.1.2.INSTANCE);
                androidx.compose.material3.SurfaceKt.Surface.1.3 surfaceKt$Surface$1$30 = new p() {
                    int label;

                    {
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.material3.SurfaceKt.Surface.1.3(d0);
                    }

                    public final Object invoke(H h0, d d0) {
                        return ((androidx.compose.material3.SurfaceKt.Surface.1.3)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((H)object0), ((d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                };
                w w1 = Q.pointerInput(w0, L.INSTANCE, surfaceKt$Surface$1$30);
                p p0 = this.$content;
                n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), true);
                int v2 = k.getCurrentCompositeKeyHash(((s)o0), 0);
                F f1 = ((s)o0).getCurrentCompositionLocalMap();
                w w2 = n.materializeModifier(((s)o0), w1);
                f f2 = androidx.compose.ui.node.g.Companion;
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
                o o1 = Updater.constructor-impl(((s)o0));
                p p1 = z.e(f2, o1, n00, o1, f1);
                if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v2)) {
                    z.w(v2, ((s)o1), v2, p1);
                }
                boolean z = !j0.A(p0, ((s)o0), B.e.g(f2, ((s)o1), w2, 0));

                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                final class androidx.compose.material3.SurfaceKt.Surface.1.2 extends Lambda implements l {
                    public static final androidx.compose.material3.SurfaceKt.Surface.1.2 INSTANCE;

                    static {
                        androidx.compose.material3.SurfaceKt.Surface.1.2.INSTANCE = new androidx.compose.material3.SurfaceKt.Surface.1.2();
                    }

                    public androidx.compose.material3.SurfaceKt.Surface.1.2() {
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.ui.semantics.w)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.semantics.w w0) {
                        SemanticsPropertiesKt.setContainer(w0, true);
                    }
                }

            }
        }, ((s)o0), 54), ((s)o0), a1.$stable | 0x30);
    }

    public static final void Surface-d85dljk(boolean z, a a0, w w0, boolean z1, w1 w10, long v, long v1, float f, float f1, r r0, androidx.compose.foundation.interaction.o o0, p p0, o o1, int v2, int v3, int v4) {
        w w1 = (v4 & 4) == 0 ? w0 : w.Companion;
        long v5 = (v4 & 0x20) == 0 ? v : W0.INSTANCE.getColorScheme(o1, 6).getSurface-0d7_KjU();
        long v6 = (v4 & 0x40) == 0 ? v1 : I.contentColorFor-ek8zF_U(v5, o1, v2 >> 15 & 14);
        float f2 = j.constructor-impl(((j)((s)o1).consume(SurfaceKt.a)).unbox-impl() + ((v4 & 0x80) == 0 ? f : 0.0f));
        a1 a10 = Z.getLocalContentColor().provides(b0.box-impl(v6));
        j j0 = j.box-impl(f2);
        CompositionLocalKt.CompositionLocalProvider(new a1[]{a10, SurfaceKt.a.provides(j0)}, b.rememberComposableLambda(0xBA966880, true, new p(w1, ((v4 & 16) == 0 ? w10 : m1.getRectangleShape()), v5, f2, ((v4 & 0x200) == 0 ? r0 : null), z, ((v4 & 0x400) == 0 ? o0 : null), ((v4 & 8) == 0 ? z1 : true), a0, ((v4 & 0x100) == 0 ? f1 : 0.0f), p0) {
            final float $absoluteElevation;
            final r $border;
            final long $color;
            final p $content;
            final boolean $enabled;
            final androidx.compose.foundation.interaction.o $interactionSource;
            final w $modifier;
            final a $onClick;
            final boolean $selected;
            final float $shadowElevation;
            final w1 $shape;

            {
                this.$modifier = w0;
                this.$shape = w10;
                this.$color = v;
                this.$absoluteElevation = f;
                this.$border = r0;
                this.$selected = z;
                this.$interactionSource = o0;
                this.$enabled = z1;
                this.$onClick = a0;
                this.$shadowElevation = f1;
                this.$content = p0;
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
                w w0 = O0.minimumInteractiveComponentSize(this.$modifier);
                long v1 = SurfaceKt.access$surfaceColorAtElevation-CLU3JFs(this.$color, this.$absoluteElevation, o0, 0);
                float f = ((e)((s)o0).consume(CompositionLocalsKt.getLocalDensity())).toPx-0680j_4(this.$shadowElevation);
                w w1 = SurfaceKt.access$surface-XO-JAsU(w0, this.$shape, v1, this.$border, f);
                U u0 = N1.rippleOrFallbackImplementation-9IZ8Weo(false, 0.0f, 0L, ((s)o0), 0, 7);
                w w2 = SelectableKt.selectable-O2vRcR0$default(w1, this.$selected, this.$interactionSource, u0, this.$enabled, null, this.$onClick, 16, null);
                p p0 = this.$content;
                n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), true);
                int v2 = k.getCurrentCompositeKeyHash(((s)o0), 0);
                F f1 = ((s)o0).getCurrentCompositionLocalMap();
                w w3 = n.materializeModifier(((s)o0), w2);
                f f2 = androidx.compose.ui.node.g.Companion;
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
                o o1 = Updater.constructor-impl(((s)o0));
                p p1 = z.e(f2, o1, n00, o1, f1);
                if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v2)) {
                    z.w(v2, ((s)o1), v2, p1);
                }
                boolean z = !j0.A(p0, ((s)o0), B.e.g(f2, ((s)o1), w3, 0));
            }
        }, ((s)o1), 54), ((s)o1), a1.$stable | 0x30);
    }

    public static final void Surface-d85dljk(boolean z, l l0, w w0, boolean z1, w1 w10, long v, long v1, float f, float f1, r r0, androidx.compose.foundation.interaction.o o0, p p0, o o1, int v2, int v3, int v4) {
        w w1 = (v4 & 4) == 0 ? w0 : w.Companion;
        long v5 = (v4 & 0x20) == 0 ? v : W0.INSTANCE.getColorScheme(o1, 6).getSurface-0d7_KjU();
        long v6 = (v4 & 0x40) == 0 ? v1 : I.contentColorFor-ek8zF_U(v5, o1, v2 >> 15 & 14);
        float f2 = j.constructor-impl(((j)((s)o1).consume(SurfaceKt.a)).unbox-impl() + ((v4 & 0x80) == 0 ? f : 0.0f));
        a1 a10 = Z.getLocalContentColor().provides(b0.box-impl(v6));
        j j0 = j.box-impl(f2);
        CompositionLocalKt.CompositionLocalProvider(new a1[]{a10, SurfaceKt.a.provides(j0)}, b.rememberComposableLambda(0x2A7B421F, true, new p(w1, ((v4 & 16) == 0 ? w10 : m1.getRectangleShape()), v5, f2, ((v4 & 0x200) == 0 ? r0 : null), z, ((v4 & 0x400) == 0 ? o0 : null), ((v4 & 8) == 0 ? z1 : true), l0, ((v4 & 0x100) == 0 ? f1 : 0.0f), p0) {
            final float $absoluteElevation;
            final r $border;
            final boolean $checked;
            final long $color;
            final p $content;
            final boolean $enabled;
            final androidx.compose.foundation.interaction.o $interactionSource;
            final w $modifier;
            final l $onCheckedChange;
            final float $shadowElevation;
            final w1 $shape;

            {
                this.$modifier = w0;
                this.$shape = w10;
                this.$color = v;
                this.$absoluteElevation = f;
                this.$border = r0;
                this.$checked = z;
                this.$interactionSource = o0;
                this.$enabled = z1;
                this.$onCheckedChange = l0;
                this.$shadowElevation = f1;
                this.$content = p0;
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
                w w0 = O0.minimumInteractiveComponentSize(this.$modifier);
                long v1 = SurfaceKt.access$surfaceColorAtElevation-CLU3JFs(this.$color, this.$absoluteElevation, o0, 0);
                float f = ((e)((s)o0).consume(CompositionLocalsKt.getLocalDensity())).toPx-0680j_4(this.$shadowElevation);
                w w1 = SurfaceKt.access$surface-XO-JAsU(w0, this.$shape, v1, this.$border, f);
                U u0 = N1.rippleOrFallbackImplementation-9IZ8Weo(false, 0.0f, 0L, ((s)o0), 0, 7);
                w w2 = ToggleableKt.toggleable-O2vRcR0$default(w1, this.$checked, this.$interactionSource, u0, this.$enabled, null, this.$onCheckedChange, 16, null);
                p p0 = this.$content;
                n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), true);
                int v2 = k.getCurrentCompositeKeyHash(((s)o0), 0);
                F f1 = ((s)o0).getCurrentCompositionLocalMap();
                w w3 = n.materializeModifier(((s)o0), w2);
                f f2 = androidx.compose.ui.node.g.Companion;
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
                o o1 = Updater.constructor-impl(((s)o0));
                p p1 = z.e(f2, o1, n00, o1, f1);
                if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v2)) {
                    z.w(v2, ((s)o1), v2, p1);
                }
                boolean z = !j0.A(p0, ((s)o0), B.e.g(f2, ((s)o1), w3, 0));
            }
        }, ((s)o1), 54), ((s)o1), a1.$stable | 0x30);
    }

    public static final void Surface-o_FOJdg(a a0, w w0, boolean z, w1 w10, long v, long v1, float f, float f1, r r0, androidx.compose.foundation.interaction.o o0, p p0, o o1, int v2, int v3, int v4) {
        w w1 = (v4 & 2) == 0 ? w0 : w.Companion;
        long v5 = (v4 & 16) == 0 ? v : W0.INSTANCE.getColorScheme(o1, 6).getSurface-0d7_KjU();
        long v6 = (v4 & 0x20) == 0 ? v1 : I.contentColorFor-ek8zF_U(v5, o1, v2 >> 12 & 14);
        float f2 = j.constructor-impl(((j)((s)o1).consume(SurfaceKt.a)).unbox-impl() + ((v4 & 0x40) == 0 ? f : 0.0f));
        a1 a10 = Z.getLocalContentColor().provides(b0.box-impl(v6));
        j j0 = j.box-impl(f2);
        CompositionLocalKt.CompositionLocalProvider(new a1[]{a10, SurfaceKt.a.provides(j0)}, b.rememberComposableLambda(1279702876, true, new p(w1, ((v4 & 8) == 0 ? w10 : m1.getRectangleShape()), v5, f2, ((v4 & 0x100) == 0 ? r0 : null), ((v4 & 0x200) == 0 ? o0 : null), ((v4 & 4) == 0 ? z : true), a0, ((v4 & 0x80) == 0 ? f1 : 0.0f), p0) {
            final float $absoluteElevation;
            final r $border;
            final long $color;
            final p $content;
            final boolean $enabled;
            final androidx.compose.foundation.interaction.o $interactionSource;
            final w $modifier;
            final a $onClick;
            final float $shadowElevation;
            final w1 $shape;

            {
                this.$modifier = w0;
                this.$shape = w10;
                this.$color = v;
                this.$absoluteElevation = f;
                this.$border = r0;
                this.$interactionSource = o0;
                this.$enabled = z;
                this.$onClick = a0;
                this.$shadowElevation = f1;
                this.$content = p0;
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
                w w0 = O0.minimumInteractiveComponentSize(this.$modifier);
                long v1 = SurfaceKt.access$surfaceColorAtElevation-CLU3JFs(this.$color, this.$absoluteElevation, o0, 0);
                float f = ((e)((s)o0).consume(CompositionLocalsKt.getLocalDensity())).toPx-0680j_4(this.$shadowElevation);
                w w1 = SurfaceKt.access$surface-XO-JAsU(w0, this.$shape, v1, this.$border, f);
                U u0 = N1.rippleOrFallbackImplementation-9IZ8Weo(false, 0.0f, 0L, ((s)o0), 0, 7);
                w w2 = ClickableKt.clickable-O2vRcR0$default(w1, this.$interactionSource, u0, this.$enabled, null, null, this.$onClick, 24, null);
                p p0 = this.$content;
                n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), true);
                int v2 = k.getCurrentCompositeKeyHash(((s)o0), 0);
                F f1 = ((s)o0).getCurrentCompositionLocalMap();
                w w3 = n.materializeModifier(((s)o0), w2);
                f f2 = androidx.compose.ui.node.g.Companion;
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
                o o1 = Updater.constructor-impl(((s)o0));
                p p1 = z.e(f2, o1, n00, o1, f1);
                if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v2)) {
                    z.w(v2, ((s)o1), v2, p1);
                }
                boolean z = !j0.A(p0, ((s)o0), B.e.g(f2, ((s)o1), w3, 0));
            }
        }, ((s)o1), 54), ((s)o1), a1.$stable | 0x30);
    }

    public static final w access$surface-XO-JAsU(w w0, w1 w10, long v, r r0, float f) {
        w w1 = f > 0.0f ? w0.graphicsLayer-Ap8cVGQ$default(w.Companion, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, w10, false, null, 0L, 0L, 0, 0x1E7DF, null) : w.Companion;
        w w2 = w0.then(w1);
        return r0 == null ? androidx.compose.ui.draw.f.clip(BackgroundKt.background-bw27NRU(w2.then(w.Companion), v, w10), w10) : androidx.compose.ui.draw.f.clip(BackgroundKt.background-bw27NRU(w2.then(androidx.compose.foundation.p.border(w.Companion, r0, w10)), v, w10), w10);
    }

    public static final long access$surfaceColorAtElevation-CLU3JFs(long v, float f, o o0, int v1) {
        return I.applyTonalElevation-RFCenO8(W0.INSTANCE.getColorScheme(o0, 6), v, f, o0, v1 << 3 & 0x3F0);
    }

    public static final Z0 getLocalAbsoluteTonalElevation() {
        return SurfaceKt.a;
    }
}

