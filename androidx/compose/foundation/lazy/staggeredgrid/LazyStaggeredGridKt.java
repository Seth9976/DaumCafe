package androidx.compose.foundation.lazy.staggeredgrid;

import B.e;
import U7.l;
import U7.p;
import androidx.compose.foundation.gestures.E;
import androidx.compose.foundation.gestures.M;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.foundation.lazy.layout.e0;
import androidx.compose.foundation.lazy.layout.f0;
import androidx.compose.foundation.w0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.I;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;

public abstract class LazyStaggeredGridKt {
    public static final void LazyStaggeredGrid-LJWHXA8(LazyStaggeredGridState lazyStaggeredGridState0, Orientation orientation0, a a0, w w0, O0 o00, boolean z, E e0, boolean z1, float f, float f1, l l0, o o0, int v, int v1, int v2) {
        float f3;
        float f2;
        boolean z3;
        E e1;
        boolean z2;
        O0 o01;
        w w1;
        float f5;
        float f4;
        boolean z5;
        E e2;
        boolean z4;
        O0 o02;
        w w2;
        E e3;
        int v4;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x112F08D6);
        if((v2 & 1) == 0) {
            v3 = (v & 6) == 0 ? (((s)o1).changedInstance(lazyStaggeredGridState0) ? 4 : 2) | v : v;
        }
        else {
            v3 = v | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v3 |= (((s)o1).changed(orientation0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v3 |= (((v & 0x200) == 0 ? ((s)o1).changed(a0) : ((s)o1).changedInstance(a0)) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v3 |= (((s)o1).changed(w0) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v3 |= (((s)o1).changed(o00) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v3 |= (((s)o1).changed(z) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v3 |= ((v2 & 0x40) != 0 || !((s)o1).changed(e0) ? 0x80000 : 0x100000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v3 |= (((s)o1).changed(z1) ? 0x800000 : 0x400000);
        }
        if((v2 & 0x100) != 0) {
            v3 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v3 |= (((s)o1).changed(f) ? 0x4000000 : 0x2000000);
        }
        if((v2 & 0x200) != 0) {
            v3 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v3 |= (((s)o1).changed(f1) ? 0x20000000 : 0x10000000);
        }
        if((v2 & 0x400) == 0) {
            v4 = (v1 & 6) == 0 ? v1 | (((s)o1).changedInstance(l0) ? 4 : 2) : v1;
        }
        else {
            v4 = v1 | 6;
        }
        if((v3 & 306783379) != 306783378 || (v4 & 3) != 2 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v2 & 8) == 0 ? w0 : w.Companion;
                O0 o03 = (v2 & 16) == 0 ? o00 : PaddingKt.PaddingValues-0680j_4(0.0f);
                if((v2 & 0x40) == 0) {
                    e3 = e0;
                }
                else {
                    e3 = M.INSTANCE.flingBehavior(((s)o1), 6);
                    v3 &= 0xFFC7FFFF;
                }
                f5 = (v2 & 0x200) == 0 ? f1 : 0.0f;
                o02 = o03;
                e2 = e3;
                z5 = (v2 & 0x80) == 0 ? z1 : true;
                f4 = (v2 & 0x100) == 0 ? f : 0.0f;
                w2 = w3;
                z4 = (v2 & 0x20) == 0 ? z : false;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 0x40) != 0) {
                    v3 &= 0xFFC7FFFF;
                }
                w2 = w0;
                o02 = o00;
                z4 = z;
                e2 = e0;
                z5 = z1;
                f4 = f;
                f5 = f1;
            }
            ((s)o1).endDefaults();
            U7.a a1 = LazyStaggeredGridItemProviderKt.rememberStaggeredGridItemProviderLambda(lazyStaggeredGridState0, l0, ((s)o1), v4 << 3 & 0x70 | v3 & 14);
            Object object0 = ((s)o1).rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((s)o1)), ((s)o1));
            }
            int v5 = v3 >> 6 & 0x1C00;
            p p0 = LazyStaggeredGridMeasurePolicyKt.rememberStaggeredGridMeasurePolicy-qKj4JfE(lazyStaggeredGridState0, a1, o02, z4, orientation0, f4, f5, ((I)object0).getCoroutineScope(), a0, ((u0)((s)o1).consume(CompositionLocalsKt.getLocalGraphicsContext())), ((s)o1), v3 >> 6 & 0x380 | v3 & 14 | v5 | v3 << 9 & 0xE000 | v3 >> 9 & 0x70000 | v3 >> 9 & 0x380000 | v3 << 18 & 0xE000000);
            e0 e00 = androidx.compose.foundation.lazy.staggeredgrid.w.rememberLazyStaggeredGridSemanticState(lazyStaggeredGridState0, z4, ((s)o1), v3 >> 12 & 0x70 | v3 & 14);
            LazyLayoutKt.LazyLayout(a1, w0.scrollingContainer(androidx.compose.foundation.lazy.layout.s.lazyLayoutBeyondBoundsModifier(f0.lazyLayoutSemantics(w2.then(lazyStaggeredGridState0.getRemeasurementModifier$foundation_release()).then(lazyStaggeredGridState0.getAwaitLayoutModifier$foundation_release()), a1, e00, orientation0, z5, z4, ((s)o1), v3 << 6 & 0x1C00 | v3 >> 9 & 0xE000 | v3 & 0x70000), c.rememberLazyStaggeredGridBeyondBoundsState(lazyStaggeredGridState0, ((s)o1), v3 & 14), lazyStaggeredGridState0.getBeyondBoundsInfo$foundation_release(), z4, ((LayoutDirection)((s)o1).consume(CompositionLocalsKt.getLocalLayoutDirection())), orientation0, z5, ((s)o1), androidx.compose.runtime.collection.e.$stable << 6 | v5 | v3 << 12 & 0x70000 | 0x380000 & v3 >> 3).then(lazyStaggeredGridState0.getItemAnimator$foundation_release().getModifier()), lazyStaggeredGridState0, orientation0, z5, z4, e2, lazyStaggeredGridState0.getMutableInteractionSource$foundation_release(), null, ((s)o1), v3 >> 12 & 0x1C00 | v3 << 3 & 0x3F0 | v3 >> 3 & 0xE000 | v3 >> 3 & 0x70000, 0x40), lazyStaggeredGridState0.getPrefetchState$foundation_release(), p0, ((s)o1), 0, 0);
            w1 = w2;
            z2 = z4;
            o01 = o02;
            e1 = e2;
            z3 = z5;
            f2 = f4;
            f3 = f5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            o01 = o00;
            z2 = z;
            e1 = e0;
            z3 = z1;
            f2 = f;
            f3 = f1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(lazyStaggeredGridState0, orientation0, a0, w1, o01, z2, e1, z3, f2, f3, l0, v, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final l $content;
                final O0 $contentPadding;
                final float $crossAxisSpacing;
                final E $flingBehavior;
                final float $mainAxisSpacing;
                final w $modifier;
                final Orientation $orientation;
                final boolean $reverseLayout;
                final a $slots;
                final LazyStaggeredGridState $state;
                final boolean $userScrollEnabled;

                {
                    this.$state = lazyStaggeredGridState0;
                    this.$orientation = orientation0;
                    this.$slots = a0;
                    this.$modifier = w0;
                    this.$contentPadding = o00;
                    this.$reverseLayout = z;
                    this.$flingBehavior = e0;
                    this.$userScrollEnabled = z1;
                    this.$mainAxisSpacing = f;
                    this.$crossAxisSpacing = f1;
                    this.$content = l0;
                    this.$$changed = v;
                    this.$$changed1 = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    LazyStaggeredGridKt.LazyStaggeredGrid-LJWHXA8(this.$state, this.$orientation, this.$slots, this.$modifier, this.$contentPadding, this.$reverseLayout, this.$flingBehavior, this.$userScrollEnabled, this.$mainAxisSpacing, this.$crossAxisSpacing, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }
}

