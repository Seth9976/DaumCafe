package androidx.room.util;

import B1.b;
import C1.d;
import java.util.Map;
import java.util.Set;
import kotlin.collections.T0;
import kotlin.f;
import kotlin.jvm.internal.A;

public final class w {
    public static final int CREATED_FROM_DATABASE = 2;
    public static final int CREATED_FROM_ENTITY = 1;
    public static final int CREATED_FROM_UNKNOWN;
    public static final s Companion;
    public final Map columns;
    public final Set foreignKeys;
    public final Set indices;
    public final String name;

    static {
        w.Companion = new s(null);
    }

    @f
    public w(String s, Map map0, Set set0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(map0, "columns");
        A.checkNotNullParameter(set0, "foreignKeys");
        this(s, map0, set0, T0.emptySet());
    }

    public w(String s, Map map0, Set set0, Set set1) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(map0, "columns");
        A.checkNotNullParameter(set0, "foreignKeys");
        super();
        this.name = s;
        this.columns = map0;
        this.foreignKeys = set0;
        this.indices = set1;
    }

    public w(String s, Map map0, Set set0, Set set1, int v, kotlin.jvm.internal.s s1) {
        if((v & 8) != 0) {
            set1 = null;
        }
        this(s, map0, set0, set1);
    }

    @Override
    public boolean equals(Object object0) {
        return z.equalsCommon(this, object0);
    }

    @Override
    public int hashCode() {
        return z.hashCodeCommon(this);
    }

    public static final w read(b b0, String s) {
        return w.Companion.read(b0, s);
    }

    @f
    public static final w read(d d0, String s) {
        return w.Companion.read(d0, s);
    }

    @Override
    public String toString() {
        return z.toStringCommon(this);
    }
}

