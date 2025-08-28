package androidx.compose.foundation.pager;

import U7.l;
import U7.r;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.V;
import androidx.compose.foundation.gestures.g;
import androidx.compose.foundation.gestures.i;
import androidx.compose.foundation.gestures.snapping.p;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.foundation.lazy.layout.e0;
import androidx.compose.foundation.lazy.layout.f0;
import androidx.compose.foundation.w0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.I;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.e;
import androidx.compose.ui.f;
import androidx.compose.ui.input.nestedscroll.a;
import androidx.compose.ui.input.nestedscroll.b;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.reflect.u;

public abstract class LazyLayoutPagerKt {
    public static final void Pager-uYRUAWA(w w0, PagerState pagerState0, O0 o00, boolean z, Orientation orientation0, V v0, boolean z1, int v1, float f, j j0, a a0, l l0, e e0, f f1, p p0, r r0, o o0, int v2, int v3, int v4) {
        boolean z7;
        kotlinx.coroutines.V v15;
        float f2;
        int v10;
        int v9;
        int v5;
        o o1 = ((s)o0).startRestartGroup(0x2016E66E);
        if((v4 & 1) == 0) {
            v5 = (v2 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        }
        else {
            v5 = v2 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v5 |= (((s)o1).changed(pagerState0) ? 0x20 : 16);
        }
        int v6 = 0x80;
        if((v4 & 4) != 0) {
            v5 |= 0x180;
        }
        else if((v2 & 0x180) == 0) {
            v5 |= (((s)o1).changed(o00) ? 0x100 : 0x80);
        }
        int v7 = 0x400;
        if((v4 & 8) != 0) {
            v5 |= 0xC00;
        }
        else if((v2 & 0xC00) == 0) {
            v5 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        int v8 = 0x2000;
        if((v4 & 16) != 0) {
            v5 |= 0x6000;
        }
        else if((v2 & 0x6000) == 0) {
            v5 |= (((s)o1).changed(orientation0) ? 0x4000 : 0x2000);
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((v2 & 0x30000) == 0) {
            v5 |= (((s)o1).changed(v0) ? 0x20000 : 0x10000);
        }
        if((v4 & 0x40) != 0) {
            v5 |= 0x180000;
        }
        else if((0x180000 & v2) == 0) {
            v5 |= (((s)o1).changed(z1) ? 0x100000 : 0x80000);
        }
        if((v4 & 0x80) != 0) {
            v5 |= 0xC00000;
        }
        else if((v2 & 0xC00000) == 0) {
            v5 |= (((s)o1).changed(v1) ? 0x800000 : 0x400000);
        }
        if((v4 & 0x100) != 0) {
            v5 |= 0x6000000;
        }
        else if((v2 & 0x6000000) == 0) {
            v5 |= (((s)o1).changed(f) ? 0x4000000 : 0x2000000);
        }
        if((v4 & 0x200) != 0) {
            v5 |= 0x30000000;
        }
        else if((0x30000000 & v2) == 0) {
            v5 |= (((s)o1).changed(j0) ? 0x20000000 : 0x10000000);
        }
        if((v4 & 0x400) == 0) {
            v9 = (v3 & 6) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v3 : v3;
        }
        else {
            v9 = v3 | 6;
        }
        if((v4 & 0x800) != 0) {
            v9 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v9 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v4 & 0x1000) != 0) {
            v9 |= 0x180;
        }
        else if((v3 & 0x180) == 0) {
            if(((s)o1).changed(e0)) {
                v6 = 0x100;
            }
            v9 |= v6;
        }
        if((v4 & 0x2000) != 0) {
            v9 |= 0xC00;
        }
        else if((v3 & 0xC00) == 0) {
            if(((s)o1).changed(f1)) {
                v7 = 0x800;
            }
            v9 |= v7;
        }
        if((v4 & 0x4000) != 0) {
            v9 |= 0x6000;
        }
        else if((v3 & 0x6000) == 0) {
            if(((s)o1).changed(p0)) {
                v8 = 0x4000;
            }
            v9 |= v8;
        }
        if((0x8000 & v4) != 0) {
            v9 |= 0x30000;
        }
        else if((v3 & 0x30000) == 0) {
            v9 |= (((s)o1).changedInstance(r0) ? 0x20000 : 0x10000);
        }
        if((306783379 & v5) == 306783378 && (74899 & v9) == 74898 && ((s)o1).getSkipping()) {
            ((s)o1).skipToGroupEnd();
            v10 = v1;
            f2 = f;
        }
        else {
            int v11 = (v4 & 0x80) == 0 ? v1 : 0;
            float f3 = (v4 & 0x100) == 0 ? f : 0.0f;
            if(v11 < 0) {
                throw new IllegalArgumentException(("beyondViewportPageCount should be greater than or equal to 0, you selected " + v11).toString());
            }
            s s0 = (s)o1;
            Object object0 = s0.rememberedValue();
            if((v5 & 0x70) == 0x20 || object0 == o.Companion.getEmpty()) {
                object0 = new U7.a(pagerState0) {
                    final PagerState $state;

                    {
                        this.$state = pagerState0;
                        super(0);
                    }

                    public final Integer invoke() {
                        return this.$state.getPageCount();
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                };
                s0.updateRememberedValue(object0);
            }
            int v12 = v5 >> 3 & 14;
            int v13 = v12 | v9 >> 12 & 0x70 | v9 << 3 & 0x380;
            a2 a20 = N1.rememberUpdatedState(r0, s0, v13 >> 3 & 14);
            a2 a21 = N1.rememberUpdatedState(l0, s0, v13 >> 6 & 14);
            boolean z2 = (v13 & 14 ^ 6) > 4 && s0.changed(pagerState0) || (v13 & 6) == 4;
            boolean z3 = s0.changed(a20);
            boolean z4 = s0.changed(a21);
            boolean z5 = s0.changed(((U7.a)object0));
            Object object1 = s0.rememberedValue();
            if((z2 | z3 | z4 | z5) != 0 || object1 == o.Companion.getEmpty()) {
                a2 a22 = N1.derivedStateOf(N1.referentialEqualityPolicy(), new LazyLayoutPagerKt.rememberPagerItemProviderLambda.1.intervalContentState.1(a20, a21, ((U7.a)object0)));
                object1 = new LazyLayoutPagerKt.rememberPagerItemProviderLambda.1.1(N1.derivedStateOf(N1.referentialEqualityPolicy(), new LazyLayoutPagerKt.rememberPagerItemProviderLambda.1.itemProviderState.1(a22, pagerState0)));
                s0.updateRememberedValue(object1);
            }
            Object object2 = s0.rememberedValue();
            n n0 = o.Companion;
            if(object2 == n0.getEmpty()) {
                object2 = B.e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, s0), s0);
            }
            kotlinx.coroutines.V v14 = ((I)object2).getCoroutineScope();
            Object object3 = s0.rememberedValue();
            if((v5 & 0x70) == 0x20 || object3 == n0.getEmpty()) {
                object3 = new U7.a(pagerState0) {
                    final PagerState $state;

                    {
                        this.$state = pagerState0;
                        super(0);
                    }

                    public final Integer invoke() {
                        return this.$state.getPageCount();
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                };
                s0.updateRememberedValue(object3);
            }
            U7.p p1 = PagerMeasurePolicyKt.rememberPagerMeasurePolicy-8u0NR3k(((u)object1), pagerState0, o00, z, orientation0, v11, f3, j0, e0, f1, p0, v14, ((U7.a)object3), s0, 0xFFF0 & v5 | v5 >> 6 & 0x70000 | 0x380000 & v5 >> 6 | 0x1C00000 & v5 >> 6 | 0xE000000 & v9 << 18 | v9 << 18 & 0x70000000, v9 >> 12 & 14);
            Orientation orientation1 = Orientation.Vertical;
            e0 e00 = y.rememberPagerSemanticState(pagerState0, orientation0 == orientation1, s0, v12);
            Object object4 = s0.rememberedValue();
            if((((v5 & 0x70000) == 0x20000 ? 1 : 0) | ((v5 & 0x70) == 0x20 ? 1 : 0)) != 0 || object4 == n0.getEmpty()) {
                object4 = new PagerWrapperFlingBehavior(v0, pagerState0);
                s0.updateRememberedValue(object4);
            }
            g g0 = (g)s0.consume(i.getLocalBringIntoViewSpec());
            boolean z6 = s0.changed(g0);
            Object object5 = s0.rememberedValue();
            if((z6 | (v5 & 0x70) == 0x20) != 0 || object5 == n0.getEmpty()) {
                object5 = new m(pagerState0, g0);
                s0.updateRememberedValue(object5);
            }
            w w1 = f0.lazyLayoutSemantics(w0.then(pagerState0.getRemeasurementModifier$foundation_release()).then(pagerState0.getAwaitLayoutModifier$foundation_release()), ((u)object1), e00, orientation0, z1, z, s0, v5 >> 3 & 0x1C00 | 0xE000 & v5 >> 6 | v5 << 6 & 0x70000);
            if(orientation0 == orientation1) {
                v15 = v14;
                z7 = true;
            }
            else {
                v15 = v14;
                z7 = false;
            }
            w w2 = w0.scrollingContainer(androidx.compose.foundation.lazy.layout.s.lazyLayoutBeyondBoundsModifier(PagerKt.pagerSemantics(w1, pagerState0, z7, v15, z1), k.rememberPagerBeyondBoundsState(pagerState0, v11, s0, v12 | v5 >> 18 & 0x70), pagerState0.getBeyondBoundsInfo$foundation_release(), z, ((LayoutDirection)s0.consume(CompositionLocalsKt.getLocalLayoutDirection())), orientation0, z1, s0, androidx.compose.runtime.collection.e.$stable << 6 | v5 & 0x1C00 | v5 << 3 & 0x70000 | v5 & 0x380000), pagerState0, orientation0, z1, z, ((PagerWrapperFlingBehavior)object4), pagerState0.getInternalInteractionSource$foundation_release(), ((m)object5), s0, v5 >> 6 & 0x380 | v5 & 0x70 | v5 >> 9 & 0x1C00 | v5 << 3 & 0xE000, 0);
            LazyLayoutPagerKt.dragDirectionDetector.1 lazyLayoutPagerKt$dragDirectionDetector$10 = new LazyLayoutPagerKt.dragDirectionDetector.1(pagerState0, null);
            LazyLayoutKt.LazyLayout(((u)object1), b.nestedScroll$default(w2.then(Q.pointerInput(w.Companion, pagerState0, lazyLayoutPagerKt$dragDirectionDetector$10)), a0, null, 2, null), pagerState0.getPrefetchState$foundation_release(), p1, s0, 0, 0);
            v10 = v11;
            f2 = f3;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U7.p(w0, pagerState0, o00, z, orientation0, v0, z1, v10, f2, j0, a0, l0, e0, f1, p0, r0, v2, v3, v4) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final int $beyondViewportPageCount;
                final O0 $contentPadding;
                final V $flingBehavior;
                final e $horizontalAlignment;
                final l $key;
                final w $modifier;
                final Orientation $orientation;
                final r $pageContent;
                final a $pageNestedScrollConnection;
                final j $pageSize;
                final float $pageSpacing;
                final boolean $reverseLayout;
                final p $snapPosition;
                final PagerState $state;
                final boolean $userScrollEnabled;
                final f $verticalAlignment;

                {
                    this.$modifier = w0;
                    this.$state = pagerState0;
                    this.$contentPadding = o00;
                    this.$reverseLayout = z;
                    this.$orientation = orientation0;
                    this.$flingBehavior = v0;
                    this.$userScrollEnabled = z1;
                    this.$beyondViewportPageCount = v1;
                    this.$pageSpacing = f;
                    this.$pageSize = j0;
                    this.$pageNestedScrollConnection = a0;
                    this.$key = l0;
                    this.$horizontalAlignment = e0;
                    this.$verticalAlignment = f1;
                    this.$snapPosition = p0;
                    this.$pageContent = r0;
                    this.$$changed = v2;
                    this.$$changed1 = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    LazyLayoutPagerKt.Pager-uYRUAWA(this.$modifier, this.$state, this.$contentPadding, this.$reverseLayout, this.$orientation, this.$flingBehavior, this.$userScrollEnabled, this.$beyondViewportPageCount, this.$pageSpacing, this.$pageSize, this.$pageNestedScrollConnection, this.$key, this.$horizontalAlignment, this.$verticalAlignment, this.$snapPosition, this.$pageContent, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }
}

