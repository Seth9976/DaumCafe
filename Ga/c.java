package Ga;

import java.util.List;
import kotlin.jvm.internal.A;

public final class c implements d {
    public static final int $stable = 8;
    public final List a;

    public c(List list0) {
        A.checkNotNullParameter(list0, "categories");
        super();
        this.a = list0;
    }

    public final List component1() {
        return this.a;
    }

    public final c copy(List list0) {
        A.checkNotNullParameter(list0, "categories");
        return new c(list0);
    }

    public static c copy$default(c c0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = c0.a;
        }
        return c0.copy(list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof c ? A.areEqual(this.a, ((c)object0).a) : false;
    }

    public final List getCategories() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return net.daum.android.cafe.widget.errorlayout.d.d(new StringBuilder("ShowDailyCategoriesDialog(categories="), this.a, ")");
    }
}

