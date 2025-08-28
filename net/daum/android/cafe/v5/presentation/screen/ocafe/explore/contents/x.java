package net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents;

import B.e;
import Tc.n;
import java.util.Map;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.s;

public final class x implements s {
    public static final int $stable = 8;
    public final Map a;
    public final n b;
    public final int c;

    public x() {
        this(null, null, 0, 7, null);
    }

    public x(Map map0, n n0, int v) {
        A.checkNotNullParameter(map0, "allTableRankings");
        A.checkNotNullParameter(n0, "pagingItems");
        super();
        this.a = map0;
        this.b = n0;
        this.c = v;
    }

    public x(Map map0, n n0, int v, int v1, kotlin.jvm.internal.s s0) {
        if((v1 & 1) != 0) {
            map0 = G0.emptyMap();
        }
        if((v1 & 2) != 0) {
            n0 = new n(null, null, 3, null);
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(map0, n0, v);
    }

    public final Map component1() {
        return this.a;
    }

    public final n component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final x copy(Map map0, n n0, int v) {
        A.checkNotNullParameter(map0, "allTableRankings");
        A.checkNotNullParameter(n0, "pagingItems");
        return new x(map0, n0, v);
    }

    public static x copy$default(x x0, Map map0, n n0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            map0 = x0.a;
        }
        if((v1 & 2) != 0) {
            n0 = x0.b;
        }
        if((v1 & 4) != 0) {
            v = x0.c;
        }
        return x0.copy(map0, n0, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof x)) {
            return false;
        }
        if(!A.areEqual(this.a, ((x)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((x)object0).b) ? this.c == ((x)object0).c : false;
    }

    public final Map getAllTableRankings() {
        return this.a;
    }

    public final n getPagingItems() {
        return this.b;
    }

    public final int getPagingStartIndex() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.c + (this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("TableRankingUiState(allTableRankings=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", pagingItems=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", pagingStartIndex=");
        return e.l(this.c, ")", stringBuilder0);
    }
}

