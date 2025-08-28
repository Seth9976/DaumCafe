package androidx.compose.foundation.lazy.grid;

import B.e;
import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.gestures.M;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.A;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.s;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.foundation.lazy.layout.e0;
import androidx.compose.foundation.lazy.layout.f0;
import androidx.compose.foundation.w0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.I;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.V;

public abstract class LazyGridKt {
    public static final void LazyGrid(w w0, LazyGridState lazyGridState0, E e0, O0 o00, boolean z, boolean z1, androidx.compose.foundation.gestures.E e1, boolean z2, A a0, s s0, l l0, o o0, int v, int v1, int v2) {
        androidx.compose.foundation.gestures.E e2;
        boolean z3;
        O0 o01;
        w w1;
        int v18;
        androidx.compose.runtime.s s2;
        O0 o04;
        boolean z6;
        int v17;
        w w4;
        int v16;
        O0 o02;
        int v5;
        androidx.compose.foundation.gestures.E e3;
        boolean z4;
        w w2;
        int v4;
        int v3;
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(-649686062);
        if((v2 & 1) == 0) {
            v3 = (v & 6) == 0 ? (((androidx.compose.runtime.s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v3 = v | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v3 |= (((androidx.compose.runtime.s)o1).changed(lazyGridState0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v3 |= (((v & 0x200) == 0 ? ((androidx.compose.runtime.s)o1).changed(e0) : ((androidx.compose.runtime.s)o1).changedInstance(e0)) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v3 |= (((androidx.compose.runtime.s)o1).changed(o00) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v3 |= (((androidx.compose.runtime.s)o1).changed(z) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v3 |= (((androidx.compose.runtime.s)o1).changed(z1) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v3 |= ((v2 & 0x40) != 0 || !((androidx.compose.runtime.s)o1).changed(e1) ? 0x80000 : 0x100000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v3 |= (((androidx.compose.runtime.s)o1).changed(z2) ? 0x800000 : 0x400000);
        }
        if((v2 & 0x100) != 0) {
            v3 |= 0x6000000;
        }
        else if((0x6000000 & v) == 0) {
            v3 |= (((androidx.compose.runtime.s)o1).changed(a0) ? 0x4000000 : 0x2000000);
        }
        if((v2 & 0x200) != 0) {
            v3 |= 0x30000000;
        }
        else if((0x30000000 & v) == 0) {
            v3 |= (((androidx.compose.runtime.s)o1).changed(s0) ? 0x20000000 : 0x10000000);
        }
        if((v2 & 0x400) == 0) {
            v4 = (v1 & 6) == 0 ? v1 | (((androidx.compose.runtime.s)o1).changedInstance(l0) ? 4 : 2) : v1;
        }
        else {
            v4 = v1 | 6;
        }
        if((v3 & 306783379) != 306783378 || (v4 & 3) != 2 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            androidx.compose.runtime.s s1 = (androidx.compose.runtime.s)o1;
            s1.startDefaults();
            if((v & 1) == 0 || s1.getDefaultsInvalid()) {
                w w3 = (v2 & 1) == 0 ? w0 : w.Companion;
                O0 o03 = (v2 & 8) == 0 ? o00 : PaddingKt.PaddingValues-0680j_4(0.0f);
                if((v2 & 0x40) == 0) {
                    e3 = e1;
                }
                else {
                    v3 &= 0xFFC7FFFF;
                    e3 = M.INSTANCE.flingBehavior(s1, 6);
                }
                z4 = (v2 & 16) == 0 ? z : false;
                v5 = v3;
                o02 = o03;
                w2 = w3;
            }
            else {
                s1.skipToGroupEnd();
                if((v2 & 0x40) != 0) {
                    v3 &= 0xFFC7FFFF;
                }
                w2 = w0;
                z4 = z;
                e3 = e1;
                v5 = v3;
                o02 = o00;
            }
            s1.endDefaults();
            int v6 = v5 >> 3 & 14;
            a a1 = LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState0, l0, s1, v4 << 3 & 0x70 | v6);
            e0 e00 = N.rememberLazyGridSemanticState(lazyGridState0, z4, s1, v5 >> 9 & 0x70 | v6);
            Object object0 = s1.rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, s1), s1);
            }
            V v7 = ((I)object0).getCoroutineScope();
            Object object1 = s1.consume(CompositionLocalsKt.getLocalGraphicsContext());
            int v8 = 0x7FFF0 & v5 | v5 >> 9 & 0x380000 | v5 >> 3 & 0x1C00000;
            int v9 = ((v8 & 0x70 ^ 0x30) <= 0x20 || !s1.changed(lazyGridState0)) && (v8 & 0x30) != 0x20 ? 0 : 1;
            int v10 = ((v8 & 0x380 ^ 0x180) <= 0x100 || !s1.changed(e0)) && (v8 & 0x180) != 0x100 ? 0 : 1;
            int v11 = ((v8 & 0x1C00 ^ 0xC00) <= 0x800 || !s1.changed(o02)) && (v8 & 0xC00) != 0x800 ? 0 : 1;
            int v12 = ((v8 & 0xE000 ^ 0x6000) <= 0x4000 || !s1.changed(z4)) && (v8 & 0x6000) != 0x4000 ? 0 : 1;
            int v13 = ((v8 & 0x70000 ^ 0x30000) <= 0x20000 || !s1.changed(z1)) && (v8 & 0x30000) != 0x20000 ? 0 : 1;
            int v14 = ((v8 & 0x380000 ^ 0x180000) <= 0x100000 || !s1.changed(s0)) && (0x180000 & v8) != 0x100000 ? 0 : 1;
            int v15 = ((0x1C00000 & v8 ^ 0xC00000) <= 0x800000 || !s1.changed(a0)) && (v8 & 0xC00000) != 0x800000 ? 0 : 1;
            boolean z5 = s1.changed(((u0)object1));
            Object object2 = s1.rememberedValue();
            if((v9 | v10 | v11 | v12 | v13 | v14 | v15 | z5) != 0 || object2 == n0.getEmpty()) {
                v18 = v5;
                z6 = z4;
                o04 = o02;
                s2 = s1;
                w4 = w2;
                v16 = v6;
                v17 = v5 >> 3;
                LazyGridKt.rememberLazyGridMeasurePolicy.1.1 lazyGridKt$rememberLazyGridMeasurePolicy$1$10 = new LazyGridKt.rememberLazyGridMeasurePolicy.1.1(lazyGridState0, z1, o02, z6, a1, e0, a0, s0, v7, ((u0)object1));
                s2.updateRememberedValue(lazyGridKt$rememberLazyGridMeasurePolicy$1$10);
                object2 = lazyGridKt$rememberLazyGridMeasurePolicy$1$10;
            }
            else {
                v16 = v6;
                w4 = w2;
                v17 = v5 >> 3;
                z6 = z4;
                o04 = o02;
                s2 = s1;
                v18 = v5;
            }
            Orientation orientation0 = z1 ? Orientation.Vertical : Orientation.Horizontal;
            LazyLayoutKt.LazyLayout(a1, w0.scrollingContainer(androidx.compose.foundation.lazy.layout.s.lazyLayoutBeyondBoundsModifier(f0.lazyLayoutSemantics(w4.then(lazyGridState0.getRemeasurementModifier$foundation_release()).then(lazyGridState0.getAwaitLayoutModifier$foundation_release()), a1, e00, orientation0, z2, z6, s2, v5 >> 9 & 0xE000 | v18 << 3 & 0x70000), h.rememberLazyGridBeyondBoundsState(lazyGridState0, s2, v16), lazyGridState0.getBeyondBoundsInfo$foundation_release(), z6, ((LayoutDirection)s2.consume(CompositionLocalsKt.getLocalLayoutDirection())), orientation0, z2, s2, androidx.compose.runtime.collection.e.$stable << 6 | v17 & 0x1C00 | v17 & 0x380000).then(lazyGridState0.getItemAnimator$foundation_release().getModifier()), lazyGridState0, orientation0, z2, z6, e3, lazyGridState0.getInternalInteractionSource$foundation_release(), null, s2, v5 & 0x70 | v18 >> 12 & 0x1C00 | v5 & 0xE000 | v17 & 0x70000, 0x40), lazyGridState0.getPrefetchState$foundation_release(), ((p)object2), s2, 0, 0);
            w1 = w4;
            e2 = e3;
            z3 = z6;
            o01 = o04;
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
            w1 = w0;
            o01 = o00;
            z3 = z;
            e2 = e1;
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, lazyGridState0, e0, o01, z3, z1, e2, z2, a0, s0, l0, v, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final l $content;
                final O0 $contentPadding;
                final androidx.compose.foundation.gestures.E $flingBehavior;
                final s $horizontalArrangement;
                final boolean $isVertical;
                final w $modifier;
                final boolean $reverseLayout;
                final E $slots;
                final LazyGridState $state;
                final boolean $userScrollEnabled;
                final A $verticalArrangement;

                {
                    this.$modifier = w0;
                    this.$state = lazyGridState0;
                    this.$slots = e0;
                    this.$contentPadding = o00;
                    this.$reverseLayout = z;
                    this.$isVertical = z1;
                    this.$flingBehavior = e1;
                    this.$userScrollEnabled = z2;
                    this.$verticalArrangement = a0;
                    this.$horizontalArrangement = s0;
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
                    LazyGridKt.LazyGrid(this.$modifier, this.$state, this.$slots, this.$contentPadding, this.$reverseLayout, this.$isVertical, this.$flingBehavior, this.$userScrollEnabled, this.$verticalArrangement, this.$horizontalArrangement, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }
}

