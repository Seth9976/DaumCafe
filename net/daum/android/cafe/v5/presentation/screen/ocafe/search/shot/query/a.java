package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query;

import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.feature.r;
import net.daum.android.cafe.v5.presentation.base.s;

public final class a implements s {
    public static final int $stable = 8;
    public final r a;
    public final List b;

    public a() {
        this(null, null, 3, null);
    }

    public a(r r0, List list0) {
        A.checkNotNullParameter(r0, "suggestShotQueriesState");
        A.checkNotNullParameter(list0, "recentShotQueries");
        super();
        this.a = r0;
        this.b = list0;
    }

    public a(r r0, List list0, int v, kotlin.jvm.internal.s s0) {
        if((v & 1) != 0) {
            r0 = new r(null, null, 3, null);
        }
        if((v & 2) != 0) {
            list0 = h0.emptyList();
        }
        this(r0, list0);
    }

    public final r component1() {
        return this.a;
    }

    public final List component2() {
        return this.b;
    }

    public final a copy(r r0, List list0) {
        A.checkNotNullParameter(r0, "suggestShotQueriesState");
        A.checkNotNullParameter(list0, "recentShotQueries");
        return new a(r0, list0);
    }

    public static a copy$default(a a0, r r0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            r0 = a0.a;
        }
        if((v & 2) != 0) {
            list0 = a0.b;
        }
        return a0.copy(r0, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof a)) {
            return false;
        }
        return A.areEqual(this.a, ((a)object0).a) ? A.areEqual(this.b, ((a)object0).b) : false;
    }

    public final List getRecentShotQueries() {
        return this.b;
    }

    public final r getSuggestShotQueriesState() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "OcafeSearchShotQueryUiState(suggestShotQueriesState=" + this.a + ", recentShotQueries=" + this.b + ")";
    }
}

