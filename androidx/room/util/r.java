package androidx.room.util;

import kotlin.f;
import kotlin.jvm.internal.A;

public final class r {
    public static final q Companion;
    public final int affinity;
    public final int createdFrom;
    public final String defaultValue;
    public final String name;
    public final boolean notNull;
    public final int primaryKeyPosition;
    public final String type;

    static {
        r.Companion = new q(null);
    }

    @f
    public r(String s, String s1, boolean z, int v) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "type");
        this(s, s1, z, v, null, 0);
    }

    public r(String s, String s1, boolean z, int v, String s2, int v1) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "type");
        super();
        this.name = s;
        this.type = s1;
        this.notNull = z;
        this.primaryKeyPosition = v;
        this.defaultValue = s2;
        this.createdFrom = v1;
        this.affinity = o.findAffinity(s1);
    }

    public static final boolean defaultValueEquals(String s, String s1) {
        return r.Companion.defaultValueEquals(s, s1);
    }

    @Override
    public boolean equals(Object object0) {
        return z.equalsCommon(this, object0);
    }

    public static void getAffinity$annotations() {
    }

    @Override
    public int hashCode() {
        return z.hashCodeCommon(this);
    }

    public final boolean isPrimaryKey() {
        return this.primaryKeyPosition > 0;
    }

    @Override
    public String toString() {
        return z.toStringCommon(this);
    }
}

