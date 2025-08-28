package cd;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.RankingPopularTable;

public final class h implements l {
    public static final int $stable = 8;
    public final RankingPopularTable a;

    public h(RankingPopularTable rankingPopularTable0) {
        A.checkNotNullParameter(rankingPopularTable0, "table");
        super();
        this.a = rankingPopularTable0;
    }

    public final RankingPopularTable component1() {
        return this.a;
    }

    public final h copy(RankingPopularTable rankingPopularTable0) {
        A.checkNotNullParameter(rankingPopularTable0, "table");
        return new h(rankingPopularTable0);
    }

    public static h copy$default(h h0, RankingPopularTable rankingPopularTable0, int v, Object object0) {
        if((v & 1) != 0) {
            rankingPopularTable0 = h0.a;
        }
        return h0.copy(rankingPopularTable0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof h ? A.areEqual(this.a, ((h)object0).a) : false;
    }

    @Override  // cd.l
    public String getContentType() {
        return l.super.getContentType();
    }

    public final RankingPopularTable getTable() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "RankingPopularTableItem(table=" + this.a + ")";
    }
}

