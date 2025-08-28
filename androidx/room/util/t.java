package androidx.room.util;

import java.util.List;
import kotlin.jvm.internal.A;

public final class t {
    public final List columnNames;
    public final String onDelete;
    public final String onUpdate;
    public final List referenceColumnNames;
    public final String referenceTable;

    public t(String s, String s1, String s2, List list0, List list1) {
        A.checkNotNullParameter(s, "referenceTable");
        A.checkNotNullParameter(s1, "onDelete");
        A.checkNotNullParameter(s2, "onUpdate");
        A.checkNotNullParameter(list0, "columnNames");
        A.checkNotNullParameter(list1, "referenceColumnNames");
        super();
        this.referenceTable = s;
        this.onDelete = s1;
        this.onUpdate = s2;
        this.columnNames = list0;
        this.referenceColumnNames = list1;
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

