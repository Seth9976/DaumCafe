package net.daum.android.cafe.v5.presentation.screen.ocafe;

import Tc.n;
import androidx.compose.animation.j0;
import cd.g;
import cd.v;
import java.util.ArrayList;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.s;
import net.daum.android.cafe.v5.presentation.screen.view.q;

public final class t implements s {
    public static final int $stable;
    public final n a;
    public final String b;
    public final boolean c;
    public final String d;
    public final String e;
    public final boolean f;
    public final net.daum.android.cafe.v5.presentation.screen.view.t g;
    public final boolean h;
    public final String i;
    public final int j;
    public final v k;

    public t() {
        this(null, null, false, null, null, false, null, false, null, 0, null, 0x7FF, null);
    }

    public t(n n0, String s, boolean z, String s1, String s2, boolean z1, net.daum.android.cafe.v5.presentation.screen.view.t t0, boolean z2, String s3, int v, v v1) {
        A.checkNotNullParameter(n0, "items");
        A.checkNotNullParameter(s, "itemsKey");
        A.checkNotNullParameter(t0, "profile");
        A.checkNotNullParameter(v1, "recommendFeedback");
        super();
        this.a = n0;
        this.b = s;
        this.c = z;
        this.d = s1;
        this.e = s2;
        this.f = z1;
        this.g = t0;
        this.h = z2;
        this.i = s3;
        this.j = v;
        this.k = v1;
    }

    public t(n n0, String s, boolean z, String s1, String s2, boolean z1, net.daum.android.cafe.v5.presentation.screen.view.t t0, boolean z2, String s3, int v, v v1, int v2, kotlin.jvm.internal.s s4) {
        n n1 = (v2 & 1) == 0 ? n0 : new n(null, null, 3, null);
        net.daum.android.cafe.v5.presentation.screen.view.t t1 = (v2 & 0x40) == 0 ? t0 : q.INSTANCE;
        this(n1, ((v2 & 2) == 0 ? s : ""), ((v2 & 4) == 0 ? z : false), ((v2 & 8) == 0 ? s1 : null), ((v2 & 16) == 0 ? s2 : null), ((v2 & 0x20) == 0 ? z1 : false), t1, ((v2 & 0x80) == 0 ? z2 : false), ((v2 & 0x100) == 0 ? s3 : null), ((v2 & 0x200) == 0 ? v : 0), ((v2 & 0x400) == 0 ? v1 : new v(0, false, 3, null)));
    }

    public final void assignIndexToPost() {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: this.a.getItems()) {
            if(object0 instanceof g) {
                arrayList0.add(object0);
            }
        }
        int v = 0;
        for(Object object1: arrayList0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            ((g)object1).getPost().setIndex(v);
            ++v;
        }
    }

    public final n component1() {
        return this.a;
    }

    public final int component10() {
        return this.j;
    }

    public final v component11() {
        return this.k;
    }

    public final String component2() {
        return this.b;
    }

    public final boolean component3() {
        return this.c;
    }

    public final String component4() {
        return this.d;
    }

    public final String component5() {
        return this.e;
    }

    public final boolean component6() {
        return this.f;
    }

    public final net.daum.android.cafe.v5.presentation.screen.view.t component7() {
        return this.g;
    }

    public final boolean component8() {
        return this.h;
    }

    public final String component9() {
        return this.i;
    }

    public final t copy(n n0, String s, boolean z, String s1, String s2, boolean z1, net.daum.android.cafe.v5.presentation.screen.view.t t0, boolean z2, String s3, int v, v v1) {
        A.checkNotNullParameter(n0, "items");
        A.checkNotNullParameter(s, "itemsKey");
        A.checkNotNullParameter(t0, "profile");
        A.checkNotNullParameter(v1, "recommendFeedback");
        return new t(n0, s, z, s1, s2, z1, t0, z2, s3, v, v1);
    }

    public static t copy$default(t t0, n n0, String s, boolean z, String s1, String s2, boolean z1, net.daum.android.cafe.v5.presentation.screen.view.t t1, boolean z2, String s3, int v, v v1, int v2, Object object0) {
        n n1 = (v2 & 1) == 0 ? n0 : t0.a;
        String s4 = (v2 & 2) == 0 ? s : t0.b;
        boolean z3 = (v2 & 4) == 0 ? z : t0.c;
        String s5 = (v2 & 8) == 0 ? s1 : t0.d;
        String s6 = (v2 & 16) == 0 ? s2 : t0.e;
        boolean z4 = (v2 & 0x20) == 0 ? z1 : t0.f;
        net.daum.android.cafe.v5.presentation.screen.view.t t2 = (v2 & 0x40) == 0 ? t1 : t0.g;
        boolean z5 = (v2 & 0x80) == 0 ? z2 : t0.h;
        String s7 = (v2 & 0x100) == 0 ? s3 : t0.i;
        int v3 = (v2 & 0x200) == 0 ? v : t0.j;
        return (v2 & 0x400) == 0 ? t0.copy(n1, s4, z3, s5, s6, z4, t2, z5, s7, v3, v1) : t0.copy(n1, s4, z3, s5, s6, z4, t2, z5, s7, v3, t0.k);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof t)) {
            return false;
        }
        if(!A.areEqual(this.a, ((t)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((t)object0).b)) {
            return false;
        }
        if(this.c != ((t)object0).c) {
            return false;
        }
        if(!A.areEqual(this.d, ((t)object0).d)) {
            return false;
        }
        if(!A.areEqual(this.e, ((t)object0).e)) {
            return false;
        }
        if(this.f != ((t)object0).f) {
            return false;
        }
        if(!A.areEqual(this.g, ((t)object0).g)) {
            return false;
        }
        if(this.h != ((t)object0).h) {
            return false;
        }
        if(!A.areEqual(this.i, ((t)object0).i)) {
            return false;
        }
        return this.j == ((t)object0).j ? A.areEqual(this.k, ((t)object0).k) : false;
    }

    public final boolean getHasMore() {
        return this.c;
    }

    public final n getItems() {
        return this.a;
    }

    public final String getItemsKey() {
        return this.b;
    }

    public final String getLastToken() {
        return this.d;
    }

    public final int getPoolDepth() {
        return this.j;
    }

    public final net.daum.android.cafe.v5.presentation.screen.view.t getProfile() {
        return this.g;
    }

    public final v getRecommendFeedback() {
        return this.k;
    }

    public final String getSecondLastToken() {
        return this.i;
    }

    public final String getTopImageUrl() {
        return this.e;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.f((this.g.hashCode() + j0.f(((j0.f(j0.e(this.a.hashCode() * 0x1F, 0x1F, this.b), 0x1F, this.c) + (this.d == null ? 0 : this.d.hashCode())) * 0x1F + (this.e == null ? 0 : this.e.hashCode())) * 0x1F, 0x1F, this.f)) * 0x1F, 0x1F, this.h);
        String s = this.i;
        if(s != null) {
            v = s.hashCode();
        }
        return this.k.hashCode() + j0.c(this.j, (v1 + v) * 0x1F, 0x1F);
    }

    public final boolean isVisibleBadge() {
        return this.f;
    }

    public final boolean isVisibleWriteFirstTooltip() {
        return this.h;
    }

    @Override
    public String toString() {
        return "OcafeMainUiState(items=" + this.a + ", itemsKey=" + this.b + ", hasMore=" + this.c + ", lastToken=" + this.d + ", topImageUrl=" + this.e + ", isVisibleBadge=" + this.f + ", profile=" + this.g + ", isVisibleWriteFirstTooltip=" + this.h + ", secondLastToken=" + this.i + ", poolDepth=" + this.j + ", recommendFeedback=" + this.k + ")";
    }
}

