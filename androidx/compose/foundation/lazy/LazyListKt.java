package androidx.compose.foundation.lazy;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.gestures.E;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.A;
import androidx.compose.foundation.layout.O0;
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
import androidx.compose.ui.e;
import androidx.compose.ui.f;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.V;

public abstract class LazyListKt {
    public static final void LazyList(w w0, LazyListState lazyListState0, O0 o00, boolean z, boolean z1, E e0, boolean z2, int v, e e1, A a0, f f0, s s0, l l0, o o0, int v1, int v2, int v3) {
        int v8;
        s s1;
        f f1;
        A a1;
        e e2;
        int v24;
        int v23;
        s s4;
        e e4;
        androidx.compose.runtime.s s3;
        A a4;
        f f3;
        int v22;
        int v21;
        int v6;
        int v4;
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(0x25001C13);
        if((v3 & 1) == 0) {
            v4 = (v1 & 6) == 0 ? (((androidx.compose.runtime.s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v4 = v1 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v4 |= (((androidx.compose.runtime.s)o1).changed(lazyListState0) ? 0x20 : 16);
        }
        int v5 = 0x80;
        if((v3 & 4) != 0) {
            v4 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v4 |= (((androidx.compose.runtime.s)o1).changed(o00) ? 0x100 : 0x80);
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v4 |= (((androidx.compose.runtime.s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            v4 |= (((androidx.compose.runtime.s)o1).changed(z1) ? 0x4000 : 0x2000);
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
        }
        else if((0x30000 & v1) == 0) {
            v4 |= (((androidx.compose.runtime.s)o1).changed(e0) ? 0x20000 : 0x10000);
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v1 & 0x180000) == 0) {
            v4 |= (((androidx.compose.runtime.s)o1).changed(z2) ? 0x100000 : 0x80000);
        }
        if((v3 & 0x80) != 0) {
            v4 |= 0xC00000;
        }
        else if((v1 & 0xC00000) == 0) {
            v4 |= (((androidx.compose.runtime.s)o1).changed(v) ? 0x800000 : 0x400000);
        }
        if((v3 & 0x100) != 0) {
            v4 |= 0x6000000;
        }
        else if((v1 & 0x6000000) == 0) {
            v4 |= (((androidx.compose.runtime.s)o1).changed(e1) ? 0x4000000 : 0x2000000);
        }
        if((v3 & 0x200) != 0) {
            v4 |= 0x30000000;
        }
        else if((v1 & 0x30000000) == 0) {
            v4 |= (((androidx.compose.runtime.s)o1).changed(a0) ? 0x20000000 : 0x10000000);
        }
        if((v3 & 0x400) == 0) {
            v6 = (v2 & 6) == 0 ? v2 | (((androidx.compose.runtime.s)o1).changed(f0) ? 4 : 2) : v2;
        }
        else {
            v6 = v2 | 6;
        }
        if((v3 & 0x800) != 0) {
            v6 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v6 |= (((androidx.compose.runtime.s)o1).changed(s0) ? 0x20 : 16);
        }
        int v7 = v6;
        if((v3 & 0x1000) != 0) {
            v7 |= 0x180;
        }
        else if((v2 & 0x180) == 0) {
            if(((androidx.compose.runtime.s)o1).changedInstance(l0)) {
                v5 = 0x100;
            }
            v7 |= v5;
        }
        if((306783379 & v4) != 306783378 || (v7 & 0x93) != 0x92 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            int v9 = (v3 & 0x80) == 0 ? v : 0;
            e e3 = (v3 & 0x100) == 0 ? e1 : null;
            A a2 = (v3 & 0x200) == 0 ? a0 : null;
            f f2 = (v3 & 0x400) == 0 ? f0 : null;
            s s2 = (v3 & 0x800) == 0 ? s0 : null;
            int v10 = v4 >> 3 & 14;
            a a3 = LazyListItemProviderKt.rememberLazyListItemProviderLambda(lazyListState0, l0, o1, v7 >> 3 & 0x70 | v10);
            e0 e00 = v.rememberLazyListSemanticState(lazyListState0, z1, o1, v10 | v4 >> 9 & 0x70);
            Object object0 = ((androidx.compose.runtime.s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = B.e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((androidx.compose.runtime.s)o1)), ((androidx.compose.runtime.s)o1));
            }
            V v11 = ((I)object0).getCoroutineScope();
            Object object1 = ((androidx.compose.runtime.s)o1).consume(CompositionLocalsKt.getLocalGraphicsContext());
            boolean z3 = ((Boolean)((androidx.compose.runtime.s)o1).consume(CompositionLocalsKt.getLocalScrollCaptureInProgress())).booleanValue();
            int v12 = 1;
            int v13 = v4 & 0xFFF0 | v4 >> 6 & 0x70000 | v4 >> 6 & 0x380000 | v7 << 21 & 0x1C00000 | v7 << 21 & 0xE000000 | v4 & 0x70000000;
            int v14 = ((v13 & 0x70 ^ 0x30) <= 0x20 || !((androidx.compose.runtime.s)o1).changed(lazyListState0)) && (v13 & 0x30) != 0x20 ? 0 : 1;
            int v15 = ((v13 & 0x380 ^ 0x180) <= 0x100 || !((androidx.compose.runtime.s)o1).changed(o00)) && (v13 & 0x180) != 0x100 ? 0 : 1;
            int v16 = ((v13 & 0x1C00 ^ 0xC00) <= 0x800 || !((androidx.compose.runtime.s)o1).changed(z)) && (v13 & 0xC00) != 0x800 ? 0 : 1;
            int v17 = ((0xE000 & v13 ^ 0x6000) <= 0x4000 || !((androidx.compose.runtime.s)o1).changed(z1)) && (v13 & 0x6000) != 0x4000 ? 0 : 1;
            int v18 = ((0x380000 & v13 ^ 0x180000) <= 0x100000 || !((androidx.compose.runtime.s)o1).changed(e3)) && (v13 & 0x180000) != 0x100000 ? 0 : 1;
            int v19 = ((0x1C00000 & v13 ^ 0xC00000) <= 0x800000 || !((androidx.compose.runtime.s)o1).changed(f2)) && (v13 & 0xC00000) != 0x800000 ? 0 : 1;
            int v20 = ((0xE000000 & v13 ^ 0x6000000) <= 0x4000000 || !((androidx.compose.runtime.s)o1).changed(s2)) && (v13 & 0x6000000) != 0x4000000 ? 0 : 1;
            if(((0x70000000 & v13 ^ 0x30000000) <= 0x20000000 || !((androidx.compose.runtime.s)o1).changed(a2)) && (v13 & 0x30000000) != 0x20000000) {
                v12 = 0;
            }
            boolean z4 = ((androidx.compose.runtime.s)o1).changed(((u0)object1));
            boolean z5 = ((androidx.compose.runtime.s)o1).changed(!z3);
            Object object2 = ((androidx.compose.runtime.s)o1).rememberedValue();
            if((v14 | v15 | v16 | v17 | v18 | v19 | v20 | v12 | z4 | z5) != 0 || object2 == n0.getEmpty()) {
                f3 = f2;
                a4 = a2;
                v24 = v4;
                e4 = e3;
                s4 = s2;
                v23 = v9;
                v22 = v4 & 0x1C00;
                s3 = (androidx.compose.runtime.s)o1;
                v21 = v4 >> 9;
                LazyListKt.rememberLazyListMeasurePolicy.1.1 lazyListKt$rememberLazyListMeasurePolicy$1$10 = new LazyListKt.rememberLazyListMeasurePolicy.1.1(lazyListState0, z1, o00, z, a3, a4, s4, !z3, v23, v11, ((u0)object1), e4, f3);
                s3.updateRememberedValue(lazyListKt$rememberLazyListMeasurePolicy$1$10);
                object2 = lazyListKt$rememberLazyListMeasurePolicy$1$10;
            }
            else {
                v21 = v4 >> 9;
                v22 = v4 & 0x1C00;
                f3 = f2;
                a4 = a2;
                s3 = (androidx.compose.runtime.s)o1;
                e4 = e3;
                s4 = s2;
                v23 = v9;
                v24 = v4;
            }
            Orientation orientation0 = z1 ? Orientation.Vertical : Orientation.Horizontal;
            LazyLayoutKt.LazyLayout(a3, w0.scrollingContainer(androidx.compose.foundation.lazy.layout.s.lazyLayoutBeyondBoundsModifier(f0.lazyLayoutSemantics(w0.then(lazyListState0.getRemeasurementModifier$foundation_release()).then(lazyListState0.getAwaitLayoutModifier$foundation_release()), a3, e00, orientation0, z2, z, s3, v4 >> 6 & 0xE000 | v24 << 6 & 0x70000), g.rememberLazyListBeyondBoundsState(lazyListState0, v23, s3, v10 | v24 >> 18 & 0x70), lazyListState0.getBeyondBoundsInfo$foundation_release(), z, ((LayoutDirection)s3.consume(CompositionLocalsKt.getLocalLayoutDirection())), orientation0, z2, s3, androidx.compose.runtime.collection.e.$stable << 6 | v22 | v24 & 0x380000).then(lazyListState0.getItemAnimator$foundation_release().getModifier()), lazyListState0, orientation0, z2, z, e0, lazyListState0.getInternalInteractionSource$foundation_release(), null, s3, v4 & 0x70 | v21 & 0x1C00 | 0xE000 & v24 << 3 | v24 & 0x70000, 0x40), lazyListState0.getPrefetchState$foundation_release(), ((p)object2), s3, 0, 0);
            v8 = v23;
            f1 = f3;
            a1 = a4;
            e2 = e4;
            s1 = s4;
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
            e2 = e1;
            a1 = a0;
            f1 = f0;
            s1 = s0;
            v8 = v;
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, lazyListState0, o00, z, z1, e0, z2, v8, e2, a1, f1, s1, l0, v1, v2, v3) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final int $beyondBoundsItemCount;
                final l $content;
                final O0 $contentPadding;
                final E $flingBehavior;
                final e $horizontalAlignment;
                final s $horizontalArrangement;
                final boolean $isVertical;
                final w $modifier;
                final boolean $reverseLayout;
                final LazyListState $state;
                final boolean $userScrollEnabled;
                final f $verticalAlignment;
                final A $verticalArrangement;

                {
                    this.$modifier = w0;
                    this.$state = lazyListState0;
                    this.$contentPadding = o00;
                    this.$reverseLayout = z;
                    this.$isVertical = z1;
                    this.$flingBehavior = e0;
                    this.$userScrollEnabled = z2;
                    this.$beyondBoundsItemCount = v;
                    this.$horizontalAlignment = e1;
                    this.$verticalArrangement = a0;
                    this.$verticalAlignment = f0;
                    this.$horizontalArrangement = s0;
                    this.$content = l0;
                    this.$$changed = v1;
                    this.$$changed1 = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    LazyListKt.LazyList(this.$modifier, this.$state, this.$contentPadding, this.$reverseLayout, this.$isVertical, this.$flingBehavior, this.$userScrollEnabled, this.$beyondBoundsItemCount, this.$horizontalAlignment, this.$verticalArrangement, this.$verticalAlignment, this.$horizontalArrangement, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }
}

