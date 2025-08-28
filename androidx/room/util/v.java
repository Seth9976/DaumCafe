package androidx.room.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.f;
import kotlin.jvm.internal.A;

public final class v {
    public static final u Companion = null;
    public static final String DEFAULT_PREFIX = "index_";
    public final List columns;
    public final String name;
    public List orders;
    public final boolean unique;

    static {
        v.Companion = new u(null);
    }

    @f
    public v(String s, boolean z, List list0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(list0, "columns");
        int v = list0.size();
        ArrayList arrayList0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            arrayList0.add("ASC");
        }
        this(s, z, list0, arrayList0);
    }

    public v(String s, boolean z, List list0, List list1) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(list0, "columns");
        A.checkNotNullParameter(list1, "orders");
        super();
        this.name = s;
        this.unique = z;
        this.columns = list0;
        this.orders = list1;
        Collection collection0 = list1;
        if(collection0.isEmpty()) {
            int v = list0.size();
            collection0 = new ArrayList(v);
            for(int v1 = 0; v1 < v; ++v1) {
                ((ArrayList)collection0).add("ASC");
            }
        }
        this.orders = (List)collection0;
    }

    @Override
    public boolean equals(Object object0) {
        return z.equalsCommon(this, object0);
    }

    @Override
    public int hashCode() {
        return z.hashCodeCommon(this);
    }

    @Override
    public String toString() {
        return z.toStringCommon(this);
    }
}

