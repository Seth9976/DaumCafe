package qa;

import java.util.List;
import kotlin.jvm.internal.A;

public final class j {
    public static final int $stable = 8;
    public final String a;
    public final List b;

    public j(String s, List list0) {
        A.checkNotNullParameter(s, "category");
        A.checkNotNullParameter(list0, "itemList");
        super();
        this.a = s;
        this.b = list0;
    }

    public final String component1() {
        return this.a;
    }

    public final List component2() {
        return this.b;
    }

    public final j copy(String s, List list0) {
        A.checkNotNullParameter(s, "category");
        A.checkNotNullParameter(list0, "itemList");
        return new j(s, list0);
    }

    public static j copy$default(j j0, String s, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            s = j0.a;
        }
        if((v & 2) != 0) {
            list0 = j0.b;
        }
        return j0.copy(s, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof j)) {
            return false;
        }
        return A.areEqual(this.a, ((j)object0).a) ? A.areEqual(this.b, ((j)object0).b) : false;
    }

    public final String getCategory() {
        return this.a;
    }

    public final List getItemList() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "Page(category=" + this.a + ", itemList=" + this.b + ")";
    }
}

