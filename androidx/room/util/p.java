package androidx.room.util;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.s0;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.text.T;

public abstract class p {
    public static final String[] EMPTY_STRING_ARRAY;

    static {
        p.EMPTY_STRING_ARRAY = new String[0];
    }

    public static final void appendPlaceholders(StringBuilder stringBuilder0, int v) {
        A.checkNotNullParameter(stringBuilder0, "builder");
        for(int v1 = 0; v1 < v; ++v1) {
            stringBuilder0.append("?");
            if(v1 < v - 1) {
                stringBuilder0.append(",");
            }
        }
    }

    @f
    public static void getEMPTY_STRING_ARRAY$annotations() {
    }

    public static final String joinIntoString(List list0) {
        return list0 == null ? null : s0.joinToString$default(list0, ",", null, null, 0, null, null, 62, null);
    }

    @f
    public static final StringBuilder newStringBuilder() {
        return new StringBuilder();
    }

    public static final List splitToIntList(String s) {
        Integer integer0;
        if(s != null) {
            List list0 = T.split$default(s, new char[]{','}, false, 0, 6, null);
            if(list0 != null) {
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: list0) {
                    String s1 = (String)object0;
                    try {
                        integer0 = null;
                        integer0 = Integer.parseInt(s1);
                    }
                    catch(NumberFormatException unused_ex) {
                    }
                    if(integer0 != null) {
                        arrayList0.add(integer0);
                    }
                }
                return arrayList0;
            }
        }
        return null;
    }
}

