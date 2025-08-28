package androidx.compose.material3;

import U7.l;
import W7.d;
import Z7.B;
import androidx.compose.animation.j0;
import androidx.compose.foundation.layout.A;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.s;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.P;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import g0.c;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.L;

public final class AppBarKt.TopAppBarLayout.2.1 implements n0 {
    public final R1 a;
    public final s b;
    public final A c;
    public final int d;

    public AppBarKt.TopAppBarLayout.2.1(R1 r10, s s0, A a0, int v) {
        super();
        this.a = r10;
        this.b = s0;
        this.c = a0;
        this.d = v;
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicHeight(K k0, List list0, int v) {
        return n0.super.maxIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicWidth(K k0, List list0, int v) {
        return n0.super.maxIntrinsicWidth(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public final o0 measure-3p2s80s(q0 q00, List list0, long v) {
        int v10;
        int v1 = list0.size();
        int v2 = 0;
        for(int v3 = 0; v3 < v1; ++v3) {
            m0 m00 = (m0)list0.get(v3);
            if(kotlin.jvm.internal.A.areEqual(P.getLayoutId(m00), "navigationIcon")) {
                N0 n00 = m00.measure-BRTryo0(c.copy-Zbe2FdA$default(v, 0, 0, 0, 0, 14, null));
                int v4 = list0.size();
                for(int v5 = 0; v5 < v4; ++v5) {
                    m0 m01 = (m0)list0.get(v5);
                    if(kotlin.jvm.internal.A.areEqual(P.getLayoutId(m01), "actionIcons")) {
                        N0 n01 = m01.measure-BRTryo0(c.copy-Zbe2FdA$default(v, 0, 0, 0, 0, 14, null));
                        int v6 = c.getMaxWidth-impl(v) == 0x7FFFFFFF ? c.getMaxWidth-impl(v) : B.coerceAtLeast(c.getMaxWidth-impl(v) - n00.getWidth() - n01.getWidth(), 0);
                        int v7 = list0.size();
                        for(int v8 = 0; v8 < v7; ++v8) {
                            m0 m02 = (m0)list0.get(v8);
                            if(kotlin.jvm.internal.A.areEqual(P.getLayoutId(m02), "title")) {
                                N0 n02 = m02.measure-BRTryo0(c.copy-Zbe2FdA$default(v, 0, v6, 0, 0, 12, null));
                                int v9 = n02.get(androidx.compose.ui.layout.c.getLastBaseline()) == 0x80000000 ? 0 : n02.get(androidx.compose.ui.layout.c.getLastBaseline());
                                float f = this.a.offset();
                                if(!Float.isNaN(f)) {
                                    v2 = d.roundToInt(f);
                                }
                                if(c.getMaxHeight-impl(v) == 0x7FFFFFFF) {
                                    v10 = c.getMaxHeight-impl(v);
                                    return q0.layout$default(q00, c.getMaxWidth-impl(v), v10, null, new l(v10, n02, this.b, v, n01, q00, this.c, this.d, v9) {
                                        final N0 $actionIconsPlaceable;
                                        final long $constraints;
                                        final int $layoutHeight;
                                        final N0 $navigationIconPlaceable;
                                        final q0 $this_Layout;
                                        final int $titleBaseline;
                                        final int $titleBottomPadding;
                                        final s $titleHorizontalArrangement;
                                        final N0 $titlePlaceable;
                                        final A $titleVerticalArrangement;

                                        {
                                            this.$navigationIconPlaceable = n00;
                                            this.$layoutHeight = v;
                                            this.$titlePlaceable = n01;
                                            this.$titleHorizontalArrangement = s0;
                                            this.$constraints = v1;
                                            this.$actionIconsPlaceable = n02;
                                            this.$this_Layout = q00;
                                            this.$titleVerticalArrangement = a0;
                                            this.$titleBottomPadding = v2;
                                            this.$titleBaseline = v3;
                                            super(1);
                                        }

                                        @Override  // U7.l
                                        public Object invoke(Object object0) {
                                            this.invoke(((M0)object0));
                                            return L.INSTANCE;
                                        }

                                        public final void invoke(M0 m00) {
                                            int v2;
                                            int v1;
                                            int v = j0.g(this.$navigationIconPlaceable, this.$layoutHeight, 2);
                                            M0.placeRelative$default(m00, this.$navigationIconPlaceable, 0, v, 0.0f, 4, null);
                                            N0 n00 = this.$titlePlaceable;
                                            s s0 = this.$titleHorizontalArrangement;
                                            Arrangement arrangement0 = Arrangement.INSTANCE;
                                            if(kotlin.jvm.internal.A.areEqual(s0, arrangement0.getCenter())) {
                                                v1 = j0.C(this.$titlePlaceable, c.getMaxWidth-impl(this.$constraints), 2);
                                                if(v1 < this.$navigationIconPlaceable.getWidth()) {
                                                    v1 = this.$navigationIconPlaceable.getWidth();
                                                }
                                                else if(this.$titlePlaceable.getWidth() + v1 > c.getMaxWidth-impl(this.$constraints) - this.$actionIconsPlaceable.getWidth()) {
                                                    v1 += c.getMaxWidth-impl(this.$constraints) - this.$actionIconsPlaceable.getWidth() - (this.$titlePlaceable.getWidth() + v1);
                                                }
                                            }
                                            else {
                                                v1 = kotlin.jvm.internal.A.areEqual(s0, arrangement0.getEnd()) ? c.getMaxWidth-impl(this.$constraints) - this.$titlePlaceable.getWidth() - this.$actionIconsPlaceable.getWidth() : Math.max(this.$this_Layout.roundToPx-0680j_4(AppBarKt.access$getTopAppBarTitleInset$p()), this.$navigationIconPlaceable.getWidth());
                                            }
                                            A a0 = this.$titleVerticalArrangement;
                                            if(kotlin.jvm.internal.A.areEqual(a0, arrangement0.getCenter())) {
                                                v2 = j0.g(this.$titlePlaceable, this.$layoutHeight, 2);
                                            }
                                            else if(kotlin.jvm.internal.A.areEqual(a0, arrangement0.getBottom())) {
                                                int v3 = this.$titleBottomPadding;
                                                if(v3 == 0) {
                                                    v2 = this.$layoutHeight - this.$titlePlaceable.getHeight();
                                                }
                                                else {
                                                    int v4 = v3 - (this.$titlePlaceable.getHeight() - this.$titleBaseline);
                                                    int v5 = this.$titlePlaceable.getHeight() + v4;
                                                    if(v5 > c.getMaxHeight-impl(this.$constraints)) {
                                                        v4 -= v5 - c.getMaxHeight-impl(this.$constraints);
                                                    }
                                                    v2 = this.$layoutHeight - this.$titlePlaceable.getHeight() - Math.max(0, v4);
                                                }
                                            }
                                            else {
                                                v2 = 0;
                                            }
                                            M0.placeRelative$default(m00, n00, v1, v2, 0.0f, 4, null);
                                            int v6 = j0.g(this.$actionIconsPlaceable, this.$layoutHeight, 2);
                                            M0.placeRelative$default(m00, this.$actionIconsPlaceable, c.getMaxWidth-impl(this.$constraints) - this.$actionIconsPlaceable.getWidth(), v6, 0.0f, 4, null);
                                        }
                                    }, 4, null);
                                }
                                v10 = c.getMaxHeight-impl(v) + v2;
                                return q0.layout$default(q00, c.getMaxWidth-impl(v), v10, null, new l(v10, n02, this.b, v, n01, q00, this.c, this.d, v9) {
                                    final N0 $actionIconsPlaceable;
                                    final long $constraints;
                                    final int $layoutHeight;
                                    final N0 $navigationIconPlaceable;
                                    final q0 $this_Layout;
                                    final int $titleBaseline;
                                    final int $titleBottomPadding;
                                    final s $titleHorizontalArrangement;
                                    final N0 $titlePlaceable;
                                    final A $titleVerticalArrangement;

                                    {
                                        this.$navigationIconPlaceable = n00;
                                        this.$layoutHeight = v;
                                        this.$titlePlaceable = n01;
                                        this.$titleHorizontalArrangement = s0;
                                        this.$constraints = v1;
                                        this.$actionIconsPlaceable = n02;
                                        this.$this_Layout = q00;
                                        this.$titleVerticalArrangement = a0;
                                        this.$titleBottomPadding = v2;
                                        this.$titleBaseline = v3;
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke(((M0)object0));
                                        return L.INSTANCE;
                                    }

                                    public final void invoke(M0 m00) {
                                        int v2;
                                        int v1;
                                        int v = j0.g(this.$navigationIconPlaceable, this.$layoutHeight, 2);
                                        M0.placeRelative$default(m00, this.$navigationIconPlaceable, 0, v, 0.0f, 4, null);
                                        N0 n00 = this.$titlePlaceable;
                                        s s0 = this.$titleHorizontalArrangement;
                                        Arrangement arrangement0 = Arrangement.INSTANCE;
                                        if(kotlin.jvm.internal.A.areEqual(s0, arrangement0.getCenter())) {
                                            v1 = j0.C(this.$titlePlaceable, c.getMaxWidth-impl(this.$constraints), 2);
                                            if(v1 < this.$navigationIconPlaceable.getWidth()) {
                                                v1 = this.$navigationIconPlaceable.getWidth();
                                            }
                                            else if(this.$titlePlaceable.getWidth() + v1 > c.getMaxWidth-impl(this.$constraints) - this.$actionIconsPlaceable.getWidth()) {
                                                v1 += c.getMaxWidth-impl(this.$constraints) - this.$actionIconsPlaceable.getWidth() - (this.$titlePlaceable.getWidth() + v1);
                                            }
                                        }
                                        else {
                                            v1 = kotlin.jvm.internal.A.areEqual(s0, arrangement0.getEnd()) ? c.getMaxWidth-impl(this.$constraints) - this.$titlePlaceable.getWidth() - this.$actionIconsPlaceable.getWidth() : Math.max(this.$this_Layout.roundToPx-0680j_4(AppBarKt.access$getTopAppBarTitleInset$p()), this.$navigationIconPlaceable.getWidth());
                                        }
                                        A a0 = this.$titleVerticalArrangement;
                                        if(kotlin.jvm.internal.A.areEqual(a0, arrangement0.getCenter())) {
                                            v2 = j0.g(this.$titlePlaceable, this.$layoutHeight, 2);
                                        }
                                        else if(kotlin.jvm.internal.A.areEqual(a0, arrangement0.getBottom())) {
                                            int v3 = this.$titleBottomPadding;
                                            if(v3 == 0) {
                                                v2 = this.$layoutHeight - this.$titlePlaceable.getHeight();
                                            }
                                            else {
                                                int v4 = v3 - (this.$titlePlaceable.getHeight() - this.$titleBaseline);
                                                int v5 = this.$titlePlaceable.getHeight() + v4;
                                                if(v5 > c.getMaxHeight-impl(this.$constraints)) {
                                                    v4 -= v5 - c.getMaxHeight-impl(this.$constraints);
                                                }
                                                v2 = this.$layoutHeight - this.$titlePlaceable.getHeight() - Math.max(0, v4);
                                            }
                                        }
                                        else {
                                            v2 = 0;
                                        }
                                        M0.placeRelative$default(m00, n00, v1, v2, 0.0f, 4, null);
                                        int v6 = j0.g(this.$actionIconsPlaceable, this.$layoutHeight, 2);
                                        M0.placeRelative$default(m00, this.$actionIconsPlaceable, c.getMaxWidth-impl(this.$constraints) - this.$actionIconsPlaceable.getWidth(), v6, 0.0f, 4, null);
                                    }
                                }, 4, null);
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicHeight(K k0, List list0, int v) {
        return n0.super.minIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicWidth(K k0, List list0, int v) {
        return n0.super.minIntrinsicWidth(k0, list0, v);
    }
}

