package androidx.compose.material3;

import G.b;
import U7.l;
import W7.d;
import androidx.compose.runtime.z0;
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
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.t;

public final class BadgeKt.BadgedBox.3.1 implements n0 {
    public final z0 a;
    public final z0 b;
    public final z0 c;
    public final z0 d;

    public BadgeKt.BadgedBox.3.1(z0 z00, z0 z01, z0 z02, z0 z03) {
        super();
        this.a = z00;
        this.b = z01;
        this.c = z02;
        this.d = z03;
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
        int v1 = list0.size();
        for(int v3 = 0; v3 < v1; ++v3) {
            m0 m00 = (m0)list0.get(v3);
            if(A.areEqual(P.getLayoutId(m00), "badge")) {
                N0 n00 = m00.measure-BRTryo0(c.copy-Zbe2FdA$default(v, 0, 0, 0, 0, 11, null));
                int v4 = list0.size();
                for(int v2 = 0; v2 < v4; ++v2) {
                    m0 m01 = (m0)list0.get(v2);
                    if(A.areEqual(P.getLayoutId(m01), "anchor")) {
                        N0 n01 = m01.measure-BRTryo0(v);
                        int v5 = n01.get(androidx.compose.ui.layout.c.getFirstBaseline());
                        int v6 = n01.get(androidx.compose.ui.layout.c.getLastBaseline());
                        return q00.layout(n01.getWidth(), n01.getHeight(), G0.mapOf(new Pair[]{t.to(androidx.compose.ui.layout.c.getFirstBaseline(), v5), t.to(androidx.compose.ui.layout.c.getLastBaseline(), v6)}), new l(q00, n01, this.a, this.b, this.c, this.d) {
                            final N0 $anchorPlaceable;
                            final N0 $badgePlaceable;
                            final z0 $greatGrandParentAbsoluteRight$delegate;
                            final z0 $greatGrandParentAbsoluteTop$delegate;
                            final z0 $layoutAbsoluteLeft$delegate;
                            final z0 $layoutAbsoluteTop$delegate;
                            final q0 $this_Layout;

                            {
                                this.$badgePlaceable = n00;
                                this.$this_Layout = q00;
                                this.$anchorPlaceable = n01;
                                this.$layoutAbsoluteTop$delegate = z00;
                                this.$layoutAbsoluteLeft$delegate = z01;
                                this.$greatGrandParentAbsoluteRight$delegate = z02;
                                this.$greatGrandParentAbsoluteTop$delegate = z03;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((M0)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(M0 m00) {
                                int v = this.$this_Layout.roundToPx-0680j_4(b.INSTANCE.getSize-D9Ej5fM());
                                boolean z = this.$badgePlaceable.getWidth() > v;
                                M0.placeRelative$default(m00, this.$anchorPlaceable, 0, 0, 0.0f, 4, null);
                                int v1 = this.$this_Layout.roundToPx-0680j_4((z ? BadgeKt.getBadgeWithContentHorizontalOffset() : BadgeKt.getBadgeOffset()));
                                int v2 = this.$anchorPlaceable.getWidth() - v1;
                                int v3 = this.$this_Layout.roundToPx-0680j_4((z ? BadgeKt.getBadgeWithContentVerticalOffset() : BadgeKt.getBadgeOffset())) - this.$badgePlaceable.getHeight();
                                float f = BadgeKt.access$BadgedBox$lambda$4(this.$layoutAbsoluteTop$delegate);
                                float f1 = BadgeKt.access$BadgedBox$lambda$1(this.$layoutAbsoluteLeft$delegate);
                                float f2 = BadgeKt.access$BadgedBox$lambda$7(this.$greatGrandParentAbsoluteRight$delegate) - (f1 + ((float)v2) + ((float)this.$badgePlaceable.getWidth()));
                                float f3 = f + ((float)v3) - BadgeKt.access$BadgedBox$lambda$10(this.$greatGrandParentAbsoluteTop$delegate);
                                if(f2 < 0.0f) {
                                    v2 += d.roundToInt(f2);
                                }
                                if(f3 < 0.0f) {
                                    v3 -= d.roundToInt(f3);
                                }
                                M0.placeRelative$default(m00, this.$badgePlaceable, v2, v3, 0.0f, 4, null);
                            }
                        });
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

