package androidx.compose.foundation.lazy.staggeredgrid;

import U7.a;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.layout.P;
import androidx.compose.foundation.lazy.layout.Q;
import androidx.compose.foundation.lazy.layout.k0;
import androidx.compose.foundation.lazy.layout.u;
import androidx.compose.foundation.t;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.c;
import g0.d;
import g0.j;
import g0.v;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.V;

public abstract class LazyStaggeredGridMeasurePolicyKt {
    public static final float access$afterPadding(O0 o00, Orientation orientation0, boolean z, LayoutDirection layoutDirection0) {
        switch(p.$EnumSwitchMapping$0[orientation0.ordinal()]) {
            case 1: {
                return z ? o00.calculateTopPadding-D9Ej5fM() : o00.calculateBottomPadding-D9Ej5fM();
            }
            case 2: {
                return z ? PaddingKt.calculateStartPadding(o00, layoutDirection0) : PaddingKt.calculateEndPadding(o00, layoutDirection0);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final float access$beforePadding(O0 o00, Orientation orientation0, boolean z, LayoutDirection layoutDirection0) {
        switch(p.$EnumSwitchMapping$0[orientation0.ordinal()]) {
            case 1: {
                return z ? o00.calculateBottomPadding-D9Ej5fM() : o00.calculateTopPadding-D9Ej5fM();
            }
            case 2: {
                return z ? PaddingKt.calculateEndPadding(o00, layoutDirection0) : PaddingKt.calculateStartPadding(o00, layoutDirection0);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final float access$startPadding(O0 o00, Orientation orientation0, LayoutDirection layoutDirection0) {
        switch(p.$EnumSwitchMapping$0[orientation0.ordinal()]) {
            case 1: {
                return PaddingKt.calculateStartPadding(o00, layoutDirection0);
            }
            case 2: {
                return o00.calculateTopPadding-D9Ej5fM();
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final U7.p rememberStaggeredGridMeasurePolicy-qKj4JfE(LazyStaggeredGridState lazyStaggeredGridState0, a a0, O0 o00, boolean z, Orientation orientation0, float f, float f1, V v0, androidx.compose.foundation.lazy.staggeredgrid.a a1, u0 u00, o o0, int v1) {
        boolean z1 = ((s)o0).changed(lazyStaggeredGridState0);
        int v2 = 0;
        boolean z2 = (v1 & 0x70 ^ 0x30) > 0x20 && ((s)o0).changed(a0) || (v1 & 0x30) == 0x20;
        int v3 = ((v1 & 0x380 ^ 0x180) <= 0x100 || !((s)o0).changed(o00)) && (v1 & 0x180) != 0x100 ? 0 : 1;
        int v4 = ((v1 & 0x1C00 ^ 0xC00) <= 0x800 || !((s)o0).changed(z)) && (v1 & 0xC00) != 0x800 ? 0 : 1;
        int v5 = ((0xE000 & v1 ^ 0x6000) <= 0x4000 || !((s)o0).changed(orientation0)) && (v1 & 0x6000) != 0x4000 ? 0 : 1;
        int v6 = ((0x70000 & v1 ^ 0x30000) <= 0x20000 || !((s)o0).changed(f)) && (v1 & 0x30000) != 0x20000 ? 0 : 1;
        int v7 = ((0x380000 & v1 ^ 0x180000) <= 0x100000 || !((s)o0).changed(f1)) && (v1 & 0x180000) != 0x100000 ? 0 : 1;
        if((0xE000000 & v1 ^ 0x6000000) > 0x4000000 && ((s)o0).changed(a1) || (v1 & 0x6000000) == 0x4000000) {
            v2 = 1;
        }
        boolean z3 = ((s)o0).changed(u00);
        Object object0 = ((s)o0).rememberedValue();
        if((z1 | z2 | v3 | v4 | v5 | v6 | v7 | v2 | z3) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new U7.p(lazyStaggeredGridState0, orientation0, a1, a0, o00, z, f, v0, u00) {
                final O0 $contentPadding;
                final V $coroutineScope;
                final u0 $graphicsContext;
                final a $itemProviderLambda;
                final float $mainAxisSpacing;
                final Orientation $orientation;
                final boolean $reverseLayout;
                final androidx.compose.foundation.lazy.staggeredgrid.a $slots;
                final LazyStaggeredGridState $state;

                {
                    this.$state = lazyStaggeredGridState0;
                    this.$orientation = orientation0;
                    this.$slots = a0;
                    this.$itemProviderLambda = a1;
                    this.$contentPadding = o00;
                    this.$reverseLayout = z;
                    this.$mainAxisSpacing = f;
                    this.$coroutineScope = v0;
                    this.$graphicsContext = u00;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke-0kLqBqw(((P)object0), ((c)object1).unbox-impl());
                }

                public final r invoke-0kLqBqw(P p0, long v) {
                    k0.attachToScope-impl(this.$state.getMeasurementScopeInvalidator-zYiylxw$foundation_release());
                    t.checkScrollableContainerConstraints-K40F9xA(v, this.$orientation);
                    y y0 = ((x)this.$slots).invoke-0kLqBqw(p0, v);
                    Object object0 = this.$itemProviderLambda.invoke();
                    LayoutDirection layoutDirection0 = ((Q)p0).getLayoutDirection();
                    int v1 = ((Q)p0).roundToPx-0680j_4(LazyStaggeredGridMeasurePolicyKt.access$beforePadding(this.$contentPadding, this.$orientation, this.$reverseLayout, layoutDirection0));
                    LayoutDirection layoutDirection1 = ((Q)p0).getLayoutDirection();
                    int v2 = ((Q)p0).roundToPx-0680j_4(LazyStaggeredGridMeasurePolicyKt.access$afterPadding(this.$contentPadding, this.$orientation, this.$reverseLayout, layoutDirection1));
                    LayoutDirection layoutDirection2 = ((Q)p0).getLayoutDirection();
                    int v3 = ((Q)p0).roundToPx-0680j_4(LazyStaggeredGridMeasurePolicyKt.access$startPadding(this.$contentPadding, this.$orientation, layoutDirection2));
                    LayoutDirection layoutDirection3 = ((Q)p0).getLayoutDirection();
                    float f = PaddingKt.calculateStartPadding(this.$contentPadding, layoutDirection3);
                    LayoutDirection layoutDirection4 = ((Q)p0).getLayoutDirection();
                    int v4 = ((Q)p0).roundToPx-0680j_4(j.constructor-impl(PaddingKt.calculateEndPadding(this.$contentPadding, layoutDirection4) + f));
                    float f1 = this.$contentPadding.calculateTopPadding-D9Ej5fM();
                    int v5 = ((Q)p0).roundToPx-0680j_4(j.constructor-impl(this.$contentPadding.calculateBottomPadding-D9Ej5fM() + f1));
                    List list0 = u.calculateLazyLayoutPinnedIndices(((g)object0), this.$state.getPinnedItems$foundation_release(), this.$state.getBeyondBoundsInfo$foundation_release());
                    long v6 = c.copy-Zbe2FdA$default(v, d.constrainWidth-K40F9xA(v, v4), 0, d.constrainHeight-K40F9xA(v, v5), 0, 10, null);
                    int v7 = ((Q)p0).roundToPx-0680j_4(this.$mainAxisSpacing);
                    r r0 = androidx.compose.foundation.lazy.staggeredgrid.o.measureStaggeredGrid-XtK8cYQ(((Q)p0), this.$state, list0, ((g)object0), y0, v6, this.$orientation == Orientation.Vertical, this.$reverseLayout, (this.$orientation == Orientation.Vertical ? v.IntOffset(v1, v3) : v.IntOffset(v3, v1)), (this.$orientation == Orientation.Vertical ? c.getMaxHeight-impl(v) : c.getMaxWidth-impl(v)) - v1 - v2, v7, v1, v2, this.$coroutineScope, this.$graphicsContext);
                    LazyStaggeredGridState.applyMeasureResult$foundation_release$default(this.$state, r0, false, 2, null);
                    return r0;
                }
            };
            ((s)o0).updateRememberedValue(object0);
        }
        return (U7.p)object0;
    }
}

