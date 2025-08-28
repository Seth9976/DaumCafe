package androidx.compose.material3;

import U7.l;
import Z7.B;
import androidx.compose.animation.core.Animatable;
import androidx.compose.material3.internal.K;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.z0;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.P;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.c;
import g0.d;
import i0.b;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class SearchBar_androidKt.SearchBarLayout.2.1 implements n0 {
    public final Animatable a;
    public final K b;
    public final D0 c;
    public final z0 d;
    public final D0 e;

    public SearchBar_androidKt.SearchBarLayout.2.1(Animatable animatable0, K k0, D0 d00, z0 z00, D0 d01) {
        super();
        this.a = animatable0;
        this.b = k0;
        this.c = d00;
        this.d = z00;
        this.e = d01;
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicHeight(androidx.compose.ui.layout.K k0, List list0, int v) {
        return n0.super.maxIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicWidth(androidx.compose.ui.layout.K k0, List list0, int v) {
        return n0.super.maxIntrinsicWidth(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public final o0 measure-3p2s80s(q0 q00, List list0, long v) {
        Object object0;
        float f = ((Number)this.a.getValue()).floatValue();
        int v1 = list0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            m0 m00 = (m0)list0.get(v2);
            if(A.areEqual(P.getLayoutId(m00), "InputField")) {
                int v3 = list0.size();
                for(int v4 = 0; v4 < v3; ++v4) {
                    m0 m01 = (m0)list0.get(v4);
                    if(A.areEqual(P.getLayoutId(m01), "Surface")) {
                        int v5 = list0.size();
                        for(int v6 = 0; true; ++v6) {
                            object0 = null;
                            if(v6 >= v5) {
                                break;
                            }
                            Object object1 = list0.get(v6);
                            if(A.areEqual(P.getLayoutId(((m0)object1)), "Content")) {
                                object0 = object1;
                                break;
                            }
                        }
                        int v7 = this.b.getTop(q00);
                        int v8 = q00.roundToPx-0680j_4(SearchBar_androidKt.getSearchBarVerticalPadding()) + v7;
                        int v9 = q00.roundToPx-0680j_4(SearchBar_androidKt.getSearchBarVerticalPadding());
                        int v10 = d.constrainWidth-K40F9xA(v, m00.maxIntrinsicWidth(c.getMaxHeight-impl(v)));
                        int v11 = d.constrainHeight-K40F9xA(v, m00.minIntrinsicHeight(c.getMaxWidth-impl(v)));
                        int v12 = W7.d.roundToInt(((float)c.getMaxWidth-impl(v)) * 0.9f);
                        int v13 = W7.d.roundToInt(((float)c.getMaxHeight-impl(v)) * 0.9f);
                        float f1 = SearchBar_androidKt.access$calculatePredictiveBackMultiplier(((androidx.activity.d)this.c.getValue()), f, this.d.getFloatValue());
                        int v14 = v8 + v11;
                        int v15 = c.getMaxWidth-impl(v);
                        int v16 = b.lerp(b.lerp(v14, v13, f1), c.getMaxHeight-impl(v), f);
                        int v17 = b.lerp(v8, 0, f);
                        int v18 = b.lerp(0, v9, f);
                        N0 n00 = m00.measure-BRTryo0(d.Constraints(b.lerp(b.lerp(v10, v12, f1), v15, f), v15, v11, v11));
                        int v19 = n00.getWidth();
                        N0 n01 = m01.measure-BRTryo0(c.Companion.fixed-JhjzzOo(v19, v16 - v17));
                        if(((m0)object0) != null) {
                            N0 n02 = ((m0)object0).measure-BRTryo0(d.Constraints(v19, v19, 0, (c.getHasBoundedHeight-impl(v) ? B.coerceAtLeast(c.getMaxHeight-impl(v) - (v14 + v9), 0) : c.getMaxHeight-impl(v))));
                            return q0.layout$default(q00, v19, v16, null, new l(v, this.c, f, f1, this.e, v16, n01, v17, n00, v8, n02, v18) {
                                final int $animatedBottomPadding;
                                final int $animatedTopPadding;
                                final float $animationProgress;
                                final long $constraints;
                                final N0 $contentPlaceable;
                                final D0 $currentBackEvent;
                                final D0 $firstBackEvent;
                                final int $height;
                                final N0 $inputFieldPlaceable;
                                final float $predictiveBackMultiplier;
                                final N0 $surfacePlaceable;
                                final q0 $this_Layout;
                                final int $topPadding;

                                {
                                    this.$this_Layout = q00;
                                    this.$constraints = v;
                                    this.$currentBackEvent = d00;
                                    this.$animationProgress = f;
                                    this.$predictiveBackMultiplier = f1;
                                    this.$firstBackEvent = d01;
                                    this.$height = v1;
                                    this.$surfacePlaceable = n00;
                                    this.$animatedTopPadding = v2;
                                    this.$inputFieldPlaceable = n01;
                                    this.$topPadding = v3;
                                    this.$contentPlaceable = n02;
                                    this.$animatedBottomPadding = v4;
                                    super(1);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    this.invoke(((M0)object0));
                                    return L.INSTANCE;
                                }

                                public final void invoke(M0 m00) {
                                    float f = SearchBar_androidKt.access$getSearchBarPredictiveBackMinMargin$p();
                                    int v = this.$this_Layout.roundToPx-0680j_4(f);
                                    Object object0 = this.$currentBackEvent.getValue();
                                    LayoutDirection layoutDirection0 = this.$this_Layout.getLayoutDirection();
                                    int v1 = SearchBar_androidKt.access$calculatePredictiveBackOffsetX-rOvwMX4(this.$constraints, v, ((androidx.activity.d)object0), layoutDirection0, this.$animationProgress, this.$predictiveBackMultiplier);
                                    Object object1 = this.$currentBackEvent.getValue();
                                    Object object2 = this.$firstBackEvent.getValue();
                                    float f1 = SearchBar_androidKt.access$getSearchBarPredictiveBackMaxOffsetY$p();
                                    int v2 = this.$this_Layout.roundToPx-0680j_4(f1);
                                    int v3 = SearchBar_androidKt.access$calculatePredictiveBackOffsetY-dzo92Q0(this.$constraints, v, ((androidx.activity.d)object1), ((androidx.activity.d)object2), this.$height, v2, this.$predictiveBackMultiplier);
                                    M0.placeRelative$default(m00, this.$surfacePlaceable, v1, v3 + this.$animatedTopPadding, 0.0f, 4, null);
                                    M0.placeRelative$default(m00, this.$inputFieldPlaceable, v1, v3 + this.$topPadding, 0.0f, 4, null);
                                    N0 n00 = this.$contentPlaceable;
                                    if(n00 != null) {
                                        M0.placeRelative$default(m00, n00, v1, this.$inputFieldPlaceable.getHeight() + (v3 + this.$topPadding) + this.$animatedBottomPadding, 0.0f, 4, null);
                                    }
                                }
                            }, 4, null);
                        }
                        return q0.layout$default(q00, v19, v16, null, new l(v, this.c, f, f1, this.e, v16, n01, v17, n00, v8, null, v18) {
                            final int $animatedBottomPadding;
                            final int $animatedTopPadding;
                            final float $animationProgress;
                            final long $constraints;
                            final N0 $contentPlaceable;
                            final D0 $currentBackEvent;
                            final D0 $firstBackEvent;
                            final int $height;
                            final N0 $inputFieldPlaceable;
                            final float $predictiveBackMultiplier;
                            final N0 $surfacePlaceable;
                            final q0 $this_Layout;
                            final int $topPadding;

                            {
                                this.$this_Layout = q00;
                                this.$constraints = v;
                                this.$currentBackEvent = d00;
                                this.$animationProgress = f;
                                this.$predictiveBackMultiplier = f1;
                                this.$firstBackEvent = d01;
                                this.$height = v1;
                                this.$surfacePlaceable = n00;
                                this.$animatedTopPadding = v2;
                                this.$inputFieldPlaceable = n01;
                                this.$topPadding = v3;
                                this.$contentPlaceable = n02;
                                this.$animatedBottomPadding = v4;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((M0)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(M0 m00) {
                                float f = SearchBar_androidKt.access$getSearchBarPredictiveBackMinMargin$p();
                                int v = this.$this_Layout.roundToPx-0680j_4(f);
                                Object object0 = this.$currentBackEvent.getValue();
                                LayoutDirection layoutDirection0 = this.$this_Layout.getLayoutDirection();
                                int v1 = SearchBar_androidKt.access$calculatePredictiveBackOffsetX-rOvwMX4(this.$constraints, v, ((androidx.activity.d)object0), layoutDirection0, this.$animationProgress, this.$predictiveBackMultiplier);
                                Object object1 = this.$currentBackEvent.getValue();
                                Object object2 = this.$firstBackEvent.getValue();
                                float f1 = SearchBar_androidKt.access$getSearchBarPredictiveBackMaxOffsetY$p();
                                int v2 = this.$this_Layout.roundToPx-0680j_4(f1);
                                int v3 = SearchBar_androidKt.access$calculatePredictiveBackOffsetY-dzo92Q0(this.$constraints, v, ((androidx.activity.d)object1), ((androidx.activity.d)object2), this.$height, v2, this.$predictiveBackMultiplier);
                                M0.placeRelative$default(m00, this.$surfacePlaceable, v1, v3 + this.$animatedTopPadding, 0.0f, 4, null);
                                M0.placeRelative$default(m00, this.$inputFieldPlaceable, v1, v3 + this.$topPadding, 0.0f, 4, null);
                                N0 n00 = this.$contentPlaceable;
                                if(n00 != null) {
                                    M0.placeRelative$default(m00, n00, v1, this.$inputFieldPlaceable.getHeight() + (v3 + this.$topPadding) + this.$animatedBottomPadding, 0.0f, 4, null);
                                }
                            }
                        }, 4, null);
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicHeight(androidx.compose.ui.layout.K k0, List list0, int v) {
        return n0.super.minIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicWidth(androidx.compose.ui.layout.K k0, List list0, int v) {
        return n0.super.minIntrinsicWidth(k0, list0, v);
    }
}

