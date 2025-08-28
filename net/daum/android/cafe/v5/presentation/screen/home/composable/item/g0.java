package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import androidx.compose.ui.contentcapture.a;
import androidx.compose.ui.graphics.b0;
import kotlin.jvm.internal.s;

public final class g0 {
    public final long a;
    public final long b;

    public g0(long v, long v1, s s0) {
        super();
        this.a = v;
        this.b = v1;
    }

    public final long component1-0d7_KjU() {
        return this.a;
    }

    public final long component2-0d7_KjU() {
        return this.b;
    }

    public final g0 copy--OWjLjI(long v, long v1) {
        return new g0(v, v1, null);
    }

    public static g0 copy--OWjLjI$default(g0 g00, long v, long v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = g00.a;
        }
        if((v2 & 2) != 0) {
            v1 = g00.b;
        }
        return g00.copy--OWjLjI(v, v1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof g0)) {
            return false;
        }
        return b0.equals-impl0(this.a, ((g0)object0).a) ? b0.equals-impl0(this.b, ((g0)object0).b) : false;
    }

    public final long getBgColor-0d7_KjU() {
        return this.b;
    }

    public final long getTitleBgColor-0d7_KjU() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return b0.hashCode-impl(this.b) + b0.hashCode-impl(this.a) * 0x1F;
    }

    @Override
    public String toString() {
        return a.r("HomeRecommendTableColor(titleBgColor=", b0.toString-impl(this.a), ", bgColor=", b0.toString-impl(this.b), ")");
    }
}

