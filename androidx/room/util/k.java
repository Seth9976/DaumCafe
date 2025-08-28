package androidx.room.util;

import B1.d;
import java.util.ArrayList;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public abstract class k {
    public static final int columnIndexOfCommon(d d0, String s) {
        A.checkNotNullParameter(d0, "<this>");
        A.checkNotNullParameter(s, "name");
        if(d0 instanceof g) {
            return ((g)d0).getColumnIndex(s);
        }
        int v = d0.getColumnCount();
        for(int v1 = 0; v1 < v; ++v1) {
            if(A.areEqual(s, d0.getColumnName(v1))) {
                return v1;
            }
        }
        return -1;
    }

    public static final int getColumnIndex(d d0, String s) {
        A.checkNotNullParameter(d0, "stmt");
        A.checkNotNullParameter(s, "name");
        return j.columnIndexOf(d0, s);
    }

    public static final int getColumnIndexOrThrow(d d0, String s) {
        A.checkNotNullParameter(d0, "stmt");
        A.checkNotNullParameter(s, "name");
        int v = j.columnIndexOf(d0, s);
        if(v >= 0) {
            return v;
        }
        int v1 = d0.getColumnCount();
        ArrayList arrayList0 = new ArrayList(v1);
        for(int v2 = 0; v2 < v1; ++v2) {
            arrayList0.add(d0.getColumnName(v2));
        }
        throw new IllegalArgumentException("Column \'" + s + "\' does not exist. Available columns: [" + s0.joinToString$default(arrayList0, null, null, null, 0, null, null, 0x3F, null) + ']');
    }

    public static final d wrapMappedColumns(d d0, String[] arr_s, int[] arr_v) {
        A.checkNotNullParameter(d0, "statement");
        A.checkNotNullParameter(arr_s, "columnNames");
        A.checkNotNullParameter(arr_v, "mapping");
        return new g(d0, arr_s, arr_v);
    }
}

