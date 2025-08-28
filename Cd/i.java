package cd;

import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.errorlayout.d;

public final class i implements l {
    public static final int $stable = 8;
    public final List a;

    public i(List list0) {
        A.checkNotNullParameter(list0, "recommendTables");
        super();
        this.a = list0;
    }

    public final List component1() {
        return this.a;
    }

    public final i copy(List list0) {
        A.checkNotNullParameter(list0, "recommendTables");
        return new i(list0);
    }

    public static i copy$default(i i0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = i0.a;
        }
        return i0.copy(list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof i ? A.areEqual(this.a, ((i)object0).a) : false;
    }

    @Override  // cd.l
    public String getContentType() {
        return l.super.getContentType();
    }

    public final List getRecommendTables() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return d.d(new StringBuilder("RecommendTableGroup(recommendTables="), this.a, ")");
    }
}

