package androidx.room.util;

import B1.d;
import kotlin.jvm.internal.A;

public abstract class l {
    public static final int columnIndexOf(d d0, String s) {
        A.checkNotNullParameter(d0, "<this>");
        A.checkNotNullParameter(s, "name");
        int v = j.columnIndexOfCommon(d0, s);
        if(v >= 0) {
            return v;
        }
        int v1 = j.columnIndexOfCommon(d0, "`" + s + '`');
        return v1 >= 0 ? v1 : -1;
    }
}

