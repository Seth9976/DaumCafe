package cd;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.PopularTable;

public final class j implements l {
    public static final int $stable = 8;
    public final PopularTable a;

    public j(PopularTable popularTable0) {
        A.checkNotNullParameter(popularTable0, "table");
        super();
        this.a = popularTable0;
    }

    public final PopularTable component1() {
        return this.a;
    }

    public final j copy(PopularTable popularTable0) {
        A.checkNotNullParameter(popularTable0, "table");
        return new j(popularTable0);
    }

    public static j copy$default(j j0, PopularTable popularTable0, int v, Object object0) {
        if((v & 1) != 0) {
            popularTable0 = j0.a;
        }
        return j0.copy(popularTable0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof j ? A.areEqual(this.a, ((j)object0).a) : false;
    }

    @Override  // cd.l
    public String getContentType() {
        return l.super.getContentType();
    }

    public final PopularTable getTable() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "Table(table=" + this.a + ")";
    }
}

