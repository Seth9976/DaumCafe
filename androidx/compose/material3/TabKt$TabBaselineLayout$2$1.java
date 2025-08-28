package androidx.compose.material3;

import U7.l;
import U7.p;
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
import kotlin.jvm.internal.A;

public final class TabKt.TabBaselineLayout.2.1 implements n0 {
    public final p a;
    public final p b;

    public TabKt.TabBaselineLayout.2.1(p p0, p p1) {
        super();
        this.a = p0;
        this.b = p1;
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
        N0 n01;
        N0 n00;
        int v1 = 0;
        if(this.a == null) {
            n00 = null;
        }
        else {
            int v2 = list0.size();
            int v3 = 0;
            while(v3 < v2) {
                m0 m00 = (m0)list0.get(v3);
                if(A.areEqual(P.getLayoutId(m00), "text")) {
                    n00 = m00.measure-BRTryo0(c.copy-Zbe2FdA$default(v, 0, 0, 0, 0, 11, null));
                    goto label_13;
                }
                ++v3;
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
    label_13:
        if(this.b == null) {
            n01 = null;
        }
        else {
            int v4 = list0.size();
            int v5 = 0;
            while(v5 < v4) {
                m0 m01 = (m0)list0.get(v5);
                if(A.areEqual(P.getLayoutId(m01), "icon")) {
                    n01 = m01.measure-BRTryo0(v);
                    goto label_25;
                }
                ++v5;
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
    label_25:
        int v6 = Math.max((n00 == null ? 0 : n00.getWidth()), (n01 == null ? 0 : n01.getWidth()));
        int v7 = q00.roundToPx-0680j_4((n00 == null || n01 == null ? TabKt.access$getSmallTabHeight$p() : TabKt.access$getLargeTabHeight$p()));
        int v8 = n01 == null ? 0 : n01.getHeight();
        if(n00 != null) {
            v1 = n00.getHeight();
        }
        int v9 = Math.max(v7, q00.roundToPx--R2X_6o(TabKt.access$getIconDistanceFromBaseline$p()) + (v8 + v1));
        Integer integer0 = n00 == null ? null : n00.get(androidx.compose.ui.layout.c.getFirstBaseline());
        return n00 == null ? q0.layout$default(q00, v6, v9, null, new l(n01, q00, v6, v9, integer0, null) {
            final Integer $firstBaseline;
            final N0 $iconPlaceable;
            final Integer $lastBaseline;
            final int $tabHeight;
            final int $tabWidth;
            final N0 $textPlaceable;
            final q0 $this_Layout;

            {
                this.$textPlaceable = n00;
                this.$iconPlaceable = n01;
                this.$this_Layout = q00;
                this.$tabWidth = v;
                this.$tabHeight = v1;
                this.$firstBaseline = integer0;
                this.$lastBaseline = integer1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                N0 n00 = this.$textPlaceable;
                if(n00 != null) {
                    N0 n01 = this.$iconPlaceable;
                    if(n01 != null) {
                        A.checkNotNull(this.$firstBaseline);
                        A.checkNotNull(this.$lastBaseline);
                        TabKt.access$placeTextAndIcon(m00, this.$this_Layout, n00, n01, this.$tabWidth, this.$tabHeight, ((int)this.$firstBaseline), ((int)this.$lastBaseline));
                        return;
                    }
                }
                if(n00 != null) {
                    TabKt.access$placeTextOrIcon(m00, n00, this.$tabHeight);
                    return;
                }
                N0 n02 = this.$iconPlaceable;
                if(n02 != null) {
                    TabKt.access$placeTextOrIcon(m00, n02, this.$tabHeight);
                }
            }
        }, 4, null) : q0.layout$default(q00, v6, v9, null, new l(n01, q00, v6, v9, integer0, n00.get(androidx.compose.ui.layout.c.getLastBaseline())) {
            final Integer $firstBaseline;
            final N0 $iconPlaceable;
            final Integer $lastBaseline;
            final int $tabHeight;
            final int $tabWidth;
            final N0 $textPlaceable;
            final q0 $this_Layout;

            {
                this.$textPlaceable = n00;
                this.$iconPlaceable = n01;
                this.$this_Layout = q00;
                this.$tabWidth = v;
                this.$tabHeight = v1;
                this.$firstBaseline = integer0;
                this.$lastBaseline = integer1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                N0 n00 = this.$textPlaceable;
                if(n00 != null) {
                    N0 n01 = this.$iconPlaceable;
                    if(n01 != null) {
                        A.checkNotNull(this.$firstBaseline);
                        A.checkNotNull(this.$lastBaseline);
                        TabKt.access$placeTextAndIcon(m00, this.$this_Layout, n00, n01, this.$tabWidth, this.$tabHeight, ((int)this.$firstBaseline), ((int)this.$lastBaseline));
                        return;
                    }
                }
                if(n00 != null) {
                    TabKt.access$placeTextOrIcon(m00, n00, this.$tabHeight);
                    return;
                }
                N0 n02 = this.$iconPlaceable;
                if(n02 != null) {
                    TabKt.access$placeTextOrIcon(m00, n02, this.$tabHeight);
                }
            }
        }, 4, null);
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

