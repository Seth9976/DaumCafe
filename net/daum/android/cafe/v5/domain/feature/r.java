package net.daum.android.cafe.v5.domain.feature;

import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class r {
    public static final int $stable = 8;
    public final String a;
    public final List b;

    public r() {
        this(null, null, 3, null);
    }

    public r(String s, List list0) {
        A.checkNotNullParameter(s, "query");
        A.checkNotNullParameter(list0, "suggestQueries");
        super();
        this.a = s;
        this.b = list0;
    }

    public r(String s, List list0, int v, s s1) {
        if((v & 1) != 0) {
            s = "";
        }
        if((v & 2) != 0) {
            list0 = h0.emptyList();
        }
        this(s, list0);
    }

    public final String component1() {
        return this.a;
    }

    public final List component2() {
        return this.b;
    }

    public final r copy(String s, List list0) {
        A.checkNotNullParameter(s, "query");
        A.checkNotNullParameter(list0, "suggestQueries");
        return new r(s, list0);
    }

    public static r copy$default(r r0, String s, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            s = r0.a;
        }
        if((v & 2) != 0) {
            list0 = r0.b;
        }
        return r0.copy(s, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof r)) {
            return false;
        }
        return A.areEqual(this.a, ((r)object0).a) ? A.areEqual(this.b, ((r)object0).b) : false;
    }

    public final String getQuery() {
        return this.a;
    }

    public final List getSuggestQueries() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "SuggestShotQueriesState(query=" + this.a + ", suggestQueries=" + this.b + ")";
    }
}

